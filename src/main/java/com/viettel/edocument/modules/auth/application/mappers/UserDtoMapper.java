package com.viettel.edocument.modules.auth.application.mappers;

import com.viettel.edocument.modules.auth.application.dtos.UserDto;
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
public interface UserDtoMapper {
    // ====================== Entity <-> DTO ======================
    @Mapping(target = "roles", source = "roles")
    UserDto toDto(User user);

    @Mapping(target = "roles", source = "roles")
    List<UserDto> toDtoList(List<User> users);

    @Mapping(target = "roles", ignore = true)
    User toEntity(UserDto dto);

    // ====================== Cập nhật partial (update) ======================
    @Mapping(target = "userID", ignore = true)
    @Mapping(target = "passwordSalt", ignore = true)
    void updateEntityFromDto(UserDto dto, @MappingTarget User entity);
}
