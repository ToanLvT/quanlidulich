package com.viettel.edocument.modules.auth.application.mappers;

import com.viettel.edocument.modules.auth.application.dtos.PermissionDto;
import com.viettel.edocument.modules.auth.domain.entities.Permission;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface PermissionDtoMapper {

    // ====================== Entity <-> DTO ======================
    @Mapping(target = "group", source = "group")
    PermissionDto toDto(Permission permission);

    List<PermissionDto> toDtoList(List<Permission> permissions);

    // ====================== DTO -> Entity ======================
    @Mapping(target = "group", ignore = true)
    Permission toEntity(PermissionDto dto);

    // ====================== Partial Update ======================
    @Mapping(target = "permissionID", ignore = true)
    // Không cho thay đổi ID
    void updateEntityFromDto(PermissionDto dto, @MappingTarget Permission entity);

}
