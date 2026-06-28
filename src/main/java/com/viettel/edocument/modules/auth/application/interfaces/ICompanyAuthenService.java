package com.viettel.edocument.modules.auth.application.interfaces;

import com.viettel.edocument.modules.auth.application.dtos.CompanyAuthenDto;

import java.util.Optional;

public interface ICompanyAuthenService {
    Optional<CompanyAuthenDto> findByMaSoThue(String masothue);
}
