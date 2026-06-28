package com.viettel.edocument.modules.auth.domain.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "company")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyAuthen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String maSoThue;
    private String ten;
    private String tenVietTat;
    private String diaChi;
    private String email;
}
