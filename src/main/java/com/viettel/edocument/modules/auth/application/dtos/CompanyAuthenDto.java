package com.viettel.edocument.modules.auth.application.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyAuthenDto {
    private Integer id;
    private String maSoThue;
    private String ten;
    private String tenVietTat;
    private String diaChi;
    private String email;
}