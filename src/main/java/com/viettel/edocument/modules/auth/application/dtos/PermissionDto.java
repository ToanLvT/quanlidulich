package com.viettel.edocument.modules.auth.application.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "group")
@EqualsAndHashCode(exclude = "group")
public class PermissionDto {
    private Integer permissionID;
    private String name;
    private String code;
    private Integer groupID;
    private PermissionGroupDto group;
}
