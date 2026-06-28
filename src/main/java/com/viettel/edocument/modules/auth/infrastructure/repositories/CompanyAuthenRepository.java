package com.viettel.edocument.modules.auth.infrastructure.repositories;

import com.viettel.edocument.modules.auth.domain.entities.CompanyAuthen;
import com.viettel.edocument.modules.auth.domain.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface CompanyAuthenRepository extends JpaRepository<CompanyAuthen, Integer> {
    Optional<CompanyAuthen> findByMaSoThue(String maSoThue);

     @Query("SELECT c FROM CompanyAuthen c WHERE " +
            "(:maSoThue IS NULL OR c.maSoThue LIKE %:maSoThue%) AND " +
            "(:ten IS NULL OR c.ten LIKE %:ten%) AND " +
            "(:tenVietTat IS NULL OR c.tenVietTat LIKE %:tenVietTat%)")
    Page<CompanyAuthen> search(
            @Param("maSoThue") String maSoThue,
            @Param("ten") String ten,
            @Param("tenVietTat") String tenVietTat,
            Pageable pageable
    );


}
