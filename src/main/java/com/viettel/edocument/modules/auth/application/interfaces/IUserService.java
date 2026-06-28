package com.viettel.edocument.modules.auth.application.interfaces;

import com.viettel.edocument.modules.auth.application.dtos.UserDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface IUserService {

    Page<UserDto> getByFilter(String keyword,
                              Pageable pageable);

    UserDto authenticate(Integer comId, String username, String password);

    Optional<UserDto> getByName(String username);

    Optional<UserDto> getUser(Integer comId, String username);

    Optional<UserDto> getByKey(Long id);

    boolean saveRoles(Long userId, String[] roles);

    boolean createNew(UserDto userDto);

    boolean update(Long id, UserDto userDto, boolean reset);

    boolean delete(Long id);

    boolean changePassword(Long id, String oldPassword, String newPassword);
}
