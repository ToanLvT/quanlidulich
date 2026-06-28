package com.viettel.edocument.modules.auth.application.dtos;

import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"Roles"})
@EqualsAndHashCode(exclude = {"Roles"})
public class UserDto {

    private Long userID;
    private Integer comID;

    private String userName;
    private String email;
    private String fullName;

    private String password;
    private String passwordSalt;
    private String hashAlgorithm;
    private Integer failedPasswordCount;

    private Boolean isActived;
    private Boolean isDeleted;
    private LocalDateTime createDate = LocalDateTime.now();
    private List<RoleDto> roles = new ArrayList<>();
}