package com.viettel.edocument.modules.auth.application.mappers;

import com.viettel.edocument.modules.auth.application.dtos.PermissionGroupDto;
import com.viettel.edocument.modules.auth.domain.entities.PermissionGroup;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface PermissionGroupDtoMapper {

    // ====================== Entity <-> DTO ======================
    PermissionGroupDto toDto(PermissionGroup permissionGroup);

    List<PermissionGroupDto> toDtoList(List<PermissionGroup> permissionGroups);

    // ====================== DTO -> Entity ======================
    PermissionGroup toEntity(PermissionGroupDto dto);

    // ====================== Partial Update ======================
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(PermissionGroupDto dto, @MappingTarget PermissionGroup entity);
}