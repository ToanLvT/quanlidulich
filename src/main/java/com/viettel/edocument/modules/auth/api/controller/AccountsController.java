package com.viettel.edocument.modules.auth.api.controller;

import com.viettel.edocument.modules.auth.api.models.accounts.JwtResult;
import com.viettel.edocument.modules.auth.api.models.accounts.LoginRequest;
import com.viettel.edocument.modules.auth.api.models.accounts.UserData;
import com.viettel.edocument.modules.auth.application.dtos.CompanyAuthenDto;
import com.viettel.edocument.modules.auth.application.dtos.PermissionDto;
import com.viettel.edocument.modules.auth.application.dtos.RoleDto;
import com.viettel.edocument.modules.auth.application.dtos.UserDto;
import com.viettel.edocument.modules.auth.application.interfaces.ICompanyAuthenService;
import com.viettel.edocument.modules.auth.application.interfaces.IUserService;
import com.viettel.edocument.common.models.ResponseResult;
import com.viettel.edocument.modules.auth.exceptions.AuthErrorCode;
import com.viettel.edocument.modules.auth.exceptions.AuthException;
import com.viettel.edocument.security.util.JwtTokenUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AccountsController {

    @Autowired
    IUserService userService;

    @Autowired
    ICompanyAuthenService companyService;
    private final JwtTokenUtils jwtTokenUtils;
    private static final Logger logger = LoggerFactory.getLogger(AccountsController.class);

    @PostMapping("/login")
    public ResponseEntity<ResponseResult> login(@RequestBody LoginRequest request) {
        ResponseResult result = new ResponseResult();

        CompanyAuthenDto company = companyService.findByMaSoThue(request.getTaxcode())
                .orElseThrow(() -> new RuntimeException("Company not found with tax code: " + request.getTaxcode()));

        UserDto userDto = null;
        try {
            userDto = userService.authenticate(company.getId(), request.getUsername(), request.getPassword());
        } catch (AuthException e) {
            // Xử lý failed password count
            UserDto user = userService.getUser(company.getId(), request.getUsername()).orElse(null);
            if (user != null) {
                if (!user.getIsActived()) {
                    throw new AuthException(AuthErrorCode.ACCOUNT_LOCKED);
                }
                user.setFailedPasswordCount(user.getFailedPasswordCount() + 1);
                if (user.getFailedPasswordCount() >= 5) {
                    user.setIsActived(false);
                }
                userService.update(user.getUserID(), user, false);
            }
            throw new AuthException(AuthErrorCode.INVALID_CREDENTIALS);
        }

        String[] roles = userDto.getRoles().stream()
                .map(RoleDto::getCode)
                .distinct()
                .toArray(String[]::new);

        String[] permissions = userDto.getRoles().stream()
                .flatMap(r -> r.getPermissions().stream())
                .map(PermissionDto::getCode)
                .toArray(String[]::new);

        boolean isSysAdmin = userDto.getRoles().stream()
                .anyMatch(RoleDto::getIsSysAdmin);

// Generate token
        UserData userData = UserData.builder()
                .userID(userDto.getUserID())
                .userName(userDto.getUserName())
                .fullName(userDto.getFullName())
                .email(userDto.getEmail())
                .isSysAdmin(isSysAdmin)
                .roles(List.of(roles))
                .permissions(List.of(permissions))
                .build();

        String accessToken = jwtTokenUtils.generateToken(userData, roles, permissions);
        String refreshToken = jwtTokenUtils.generateRefreshToken(userData);
        if (accessToken == null) {
            throw new AuthException(AuthErrorCode.INVALID_CREDENTIALS);
        }

        JwtResult jwtResult = new JwtResult();
        jwtResult.setAccessToken(accessToken);
        jwtResult.setExpiresInMinute(jwtTokenUtils.getExpiration());

        result.setData(jwtResult);
        return ResponseEntity.ok(result);
    }

}
