package com.viettel.edocument.modules.auth.domain.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "permissiongroup")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermissionGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String code;
    private String name;
}
