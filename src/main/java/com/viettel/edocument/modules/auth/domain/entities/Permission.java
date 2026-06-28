package com.viettel.edocument.modules.auth.domain.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "permission")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer permissionID;
    private String name;
    private String code;
    @Column(name = "groupID", insertable = false, updatable = false)
    private Integer groupID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "groupID", referencedColumnName = "id")
    private PermissionGroup group;
}