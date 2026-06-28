//package com.viettel.edocument.modules.inventory.application.mappers;
//
//import com.viettel.edocument.modules.inventory.api.models.basemodel.ChungTuKhoModel;
//import com.viettel.edocument.modules.inventory.application.dtos.ChungTuKhoDto;
//import com.viettel.edocument.modules.inventory.domain.entities.ChungTuKho;
//import org.mapstruct.*;
//import java.util.List;
//
//@Mapper(
//        componentModel = "spring",
//        unmappedTargetPolicy = ReportingPolicy.IGNORE,
//        unmappedSourcePolicy = ReportingPolicy.IGNORE
//)
//public interface ChungTuKhoMapper {
//
//    // =================================================================
//    //                  PHẦN 1: MODEL (Controller) ↔ DTO
//    // =================================================================
//
//    /**
//     * Map từ Model (Controller) sang DTO
//     */
//    ChungTuKhoDto ModelToDTO(ChungTuKhoModel model);
//
//    /**
//     * Map từ DTO sang Model (Controller)
//     */
//    ChungTuKhoModel DTOToModel(ChungTuKhoDto dto);
//
//    /**
//     * Map List DTO sang List Model
//     */
//    List<ChungTuKhoModel> DTOToModelList(List<ChungTuKhoDto> dtos);
//
//    /**
//     * Map List Model sang List DTO
//     */
//    List<ChungTuKhoDto> ModelToDTOList(List<ChungTuKhoModel> models);
//
//    // =================================================================
//    //                  PHẦN 2: DTO ↔ ENTITY
//    // =================================================================
//
//    /**
//     * Map từ DTO sang Entity (dùng khi tạo mới)
//     */
//    ChungTuKho DTOToEntity(ChungTuKhoDto dto);
//
//    /**
//     * Map từ Entity sang DTO (dùng khi trả về client)
//     */
//    ChungTuKhoDto EntityToDTO(ChungTuKho entity);
//
//    /**
//     * Map List Entity sang List DTO
//     */
//    List<ChungTuKhoDto> EntityToDTOList(List<ChungTuKho> entities);
//
//    /**
//     * Map List DTO sang List Entity
//     */
//    List<ChungTuKho> DTOToEntityList(List<ChungTuKhoDto> dtos);
//
//
//    // =================================================================
//    //                  UPDATE ENTITY
//    // =================================================================
//
//    /**
//     * Update Entity từ DTO (dùng khi cập nhật)
//     */
//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "createdBy", ignore = true)
//    @Mapping(target = "updatedAt", ignore = true)   // Service sẽ tự cập nhật
//    void updateEntityFromDTO(@MappingTarget ChungTuKho entity, ChungTuKhoDto dto);
//
//}