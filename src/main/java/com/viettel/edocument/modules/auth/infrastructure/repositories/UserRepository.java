package com.viettel.edocument.modules.auth.infrastructure.repositories;

import com.viettel.edocument.modules.auth.domain.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("""
            SELECT u FROM User u
            WHERE  (:keyword IS NULL OR
                   LOWER(u.userName) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')))
            """)
    Page<User> findByFilter(
            @Param("keyword") String keyword,
            Pageable pageable);

    @Query("""
            SELECT u FROM User u
                        WHERE u.comID = :comid
                        AND UPPER(u.userName) = UPPER(:username)
                        AND u.isActived = true
            """)
    Optional<User> findByUsername(@Param("comid") Integer comid,
                                  @Param("username") String username);

    @Query("""
            SELECT u FROM User u
            WHERE u.userName = :username
            """)
    Optional<User> findByName(@Param("username") String username);

}
