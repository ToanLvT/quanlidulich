package com.viettel.edocument.modules.auth.application.mappers;

import com.viettel.edocument.modules.auth.application.dtos.CompanyAuthenDto;
import com.viettel.edocument.modules.auth.application.dtos.UserDto;
import com.viettel.edocument.modules.auth.domain.entities.CompanyAuthen;
import com.viettel.edocument.modules.auth.domain.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface CompanyAuthenDtoMapper {
    // ====================== Entity <-> DTO ======================
    CompanyAuthenDto toDto(CompanyAuthen companyAuthen);
    List<CompanyAuthenDto> toDtoList(List<CompanyAuthen> companyAuthens);
    CompanyAuthen toEntity(CompanyAuthenDto dto);

    // ====================== Cập nhật partial (update) ======================
    void updateEntityFromDto(CompanyAuthenDto dto, @MappingTarget CompanyAuthen entity);
}
