package com.viettel.edocument.modules.auth.api.models.accounts;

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
public class UserData {
    private String taxCode;
    private String comName;
    private Long userID;
    private String userName;
    private String fullName;
    private String email;
    private Boolean isSysAdmin;
    private List<String> roles = new ArrayList<>();
    private List<String> permissions = new ArrayList<>();
}
