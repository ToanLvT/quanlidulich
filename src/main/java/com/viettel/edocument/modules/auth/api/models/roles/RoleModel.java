package com.viettel.edocument.modules.auth.api.models.roles;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleModel {
    private Integer roleID;
    private Integer comID;
    private String name;
    private String code;
    private Boolean isSysAdmin;
    private List<String> permissions = new ArrayList<>();
}
