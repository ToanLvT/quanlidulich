package com.viettel.edocument.modules.auth.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "userdata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue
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

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_role",
            joinColumns = @JoinColumn(name = "userID"),
            inverseJoinColumns = @JoinColumn(name = "roleID")
    )
    private List<Role> roles;
}