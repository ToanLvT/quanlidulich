package com.viettel.edocument.modules.auth.infrastructure.implement;

import com.viettel.edocument.common.exception.base.ErrorCode;
import com.viettel.edocument.modules.auth.application.dtos.UserDto;
import com.viettel.edocument.modules.auth.application.interfaces.IUserService;
import com.viettel.edocument.modules.auth.application.mappers.UserDtoMapper;
import com.viettel.edocument.modules.auth.domain.entities.Role;
import com.viettel.edocument.modules.auth.domain.entities.User;
import com.viettel.edocument.modules.auth.domain.enums.PasswordScore;
import com.viettel.edocument.modules.auth.domain.utils.GeneratorPassword;
import com.viettel.edocument.modules.auth.domain.utils.PasswordUtil;
import com.viettel.edocument.modules.auth.exceptions.AuthErrorCode;
import com.viettel.edocument.modules.auth.exceptions.AuthException;
import com.viettel.edocument.modules.auth.infrastructure.repositories.RoleRepository;
import com.viettel.edocument.modules.auth.infrastructure.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserDtoMapper userDtoMapper;

    @Override
    public Page<UserDto> getByFilter(String keyword, Pageable pageable) {
        Page<User> users = userRepository.findByFilter(keyword, pageable);
        return users.map(userDtoMapper::toDto);
    }

    @Override
    public UserDto authenticate(Integer comId, String username, String password) {
        User user = userRepository.findByUsername(comId, username)
                .orElseThrow(() -> new AuthException(AuthErrorCode.INVALID_CREDENTIALS));

        String passHash = GeneratorPassword.encodePassword(password, user.getPasswordSalt());
        if (!passHash.equals(user.getPassword())) {
            throw new AuthException(AuthErrorCode.INVALID_CREDENTIALS);
        }
        return userDtoMapper.toDto(user);
    }

    @Override
    public Optional<UserDto> getByName(String username) {
        return userRepository.findByName(username)
                .map(userDtoMapper::toDto);
    }

    @Override
    public Optional<UserDto> getUser(Integer comId, String username) {
        return userRepository.findByUsername(comId, username)
                .map(userDtoMapper::toDto);
    }

    @Override
    public Optional<UserDto> getByKey(Long id) {
        return userRepository.findById(id)
                .map(userDtoMapper::toDto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveRoles(Long userId, String[] roles) {
        try {
            User user = userRepository.findById(userId).orElse(null);
            if (user == null) return false;

            List<Role> listRole = roleRepository.findRolesByNames(Arrays.asList(roles));
            user.setRoles(listRole);
            userRepository.save(user);
            return true;
        } catch (Exception ex) {
            throw new AuthException(
                    ErrorCode.INTERNAL_SERVER_ERROR,
                    "Lỗi khi cập nhật quyền cho người dùng: " + ex.getMessage(),
                    ex
            );
        }
    }

    @Override
    public boolean createNew(UserDto userDto) {
        try {
            User entity = userDtoMapper.toEntity(userDto);
            userRepository.save(entity);
            return true;
        } catch (Exception ex) {
            throw new AuthException(
                    ErrorCode.INTERNAL_SERVER_ERROR,
                    "Không thể tạo người dùng: " + ex.getMessage(),
                    ex
            );
        }
    }

    @Override
    public boolean update(Long id, UserDto userDto, boolean reset) {
        User entity = userRepository.findById(id)
                .orElseThrow(() -> new AuthException(AuthErrorCode.USER_NOT_FOUND));

        if (!entity.getPassword().equals(userDto.getPassword())) {

            if (PasswordUtil.passwordStrength(userDto.getPassword()).getLevel() < PasswordScore.Medium.getLevel()) {
                throw new AuthException(AuthErrorCode.PASSWORD_TOO_WEAK);
            }

            String encoded = GeneratorPassword.encodePassword(
                    userDto.getPassword(),
                    entity.getPasswordSalt()
            );
            userDto.setPassword(encoded);
        }
        userDtoMapper.updateEntityFromDto(userDto, entity);

        if (reset) {
            entity.setFailedPasswordCount(0);
        }
        userRepository.save(entity);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Long id) {
        User entity = userRepository.findById(id)
                .orElseThrow(() -> new AuthException(AuthErrorCode.USER_NOT_FOUND));
        try {
            userRepository.delete(entity);
            return true;
        } catch (Exception ex) {
            throw new AuthException(
                    ErrorCode.INTERNAL_SERVER_ERROR,
                    "Lỗi khi xóa người dùng có ID: " + id,
                    ex
            );
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean changePassword(Long id, String oldPassword, String newPassword) {
        User entity = userRepository.findById(id)
                .orElseThrow(() -> new AuthException(AuthErrorCode.USER_NOT_FOUND));
        try {
            // 1. Kiểm tra mật khẩu cũ
            String oldPasswordEncoded = GeneratorPassword.encodePassword(oldPassword, entity.getPasswordSalt());
            if (!entity.getPassword().equals(oldPasswordEncoded)) {
                throw new AuthException(AuthErrorCode.WRONG_PASSWORD);
            }

            // 2. Kiểm tra độ mạnh mật khẩu mới
            if (PasswordUtil.passwordStrength(newPassword).getLevel() < PasswordScore.Medium.getLevel()) {
                throw new AuthException(AuthErrorCode.PASSWORD_TOO_WEAK);
            }

            // 3. Cập nhật mật khẩu mới và reset count
            entity.setPassword(GeneratorPassword.encodePassword(newPassword, entity.getPasswordSalt()));
            entity.setFailedPasswordCount(0);

            userRepository.save(entity);
            return true;
        } catch (Exception ex) {
            throw new AuthException(
                    ErrorCode.INTERNAL_SERVER_ERROR,
                    "Lỗi hệ thống khi đổi mật khẩu: " + ex.getMessage(),
                    ex
            );
        }
    }
}
