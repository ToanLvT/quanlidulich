package com.viettel.edocument.modules.auth.application.mappers;

import com.viettel.edocument.modules.auth.application.dtos.RoleDto;
import com.viettel.edocument.modules.auth.domain.entities.Role;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface RoleDtoMapper {

    // ====================== Entity <-> DTO ======================
    @Mapping(target = "permissions", source = "permissions")
    RoleDto toDto(Role role);

    List<RoleDto> toDtoList(List<Role> roles);

    // ====================== DTO -> Entity ======================
    @Mapping(target = "permissions", ignore = true)
    Role toEntity(RoleDto dto);

    // ====================== Partial Update ======================
    @Mapping(target = "roleID", ignore = true)
    void updateEntityFromDto(RoleDto dto, @MappingTarget Role entity);

}