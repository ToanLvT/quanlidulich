package com.viettel.edocument.modules.auth.infrastructure.implement;

import com.viettel.edocument.modules.auth.application.dtos.CompanyAuthenDto;
import com.viettel.edocument.modules.auth.application.interfaces.ICompanyAuthenService;
import com.viettel.edocument.modules.auth.application.interfaces.IUserService;
import com.viettel.edocument.modules.auth.application.mappers.CompanyAuthenDtoMapper;
import com.viettel.edocument.modules.auth.domain.entities.CompanyAuthen;
import com.viettel.edocument.modules.auth.infrastructure.repositories.CompanyAuthenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanyAuthenService  implements ICompanyAuthenService {
    private final CompanyAuthenRepository companyAuthenRepository;
    private final CompanyAuthenDtoMapper companyAuthenDtoMapper;

    public Optional<CompanyAuthenDto> findByMaSoThue(String masothue) {
        Optional<CompanyAuthen> Company = companyAuthenRepository.findByMaSoThue( masothue);
        return Company.map(companyAuthenDtoMapper::toDto);
    }

}
