package com.viettel.edocument.modules.auth.infrastructure.repositories;

import com.viettel.edocument.modules.auth.domain.entities.Role;
import com.viettel.edocument.modules.auth.domain.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RoleRepository extends JpaRepository<User, Long> {

    @Query("SELECT r FROM Role r WHERE r.name IN :names")
    List<Role> findRolesByNames(@Param("names") List<String> names);
}
