package com.viettel.edocument.modules.auth.api.models.accounts;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtResult {
    private String accessToken;
    private String expiresInMinute;
}
