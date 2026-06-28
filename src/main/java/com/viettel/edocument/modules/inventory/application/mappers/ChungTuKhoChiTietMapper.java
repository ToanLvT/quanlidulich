//package com.viettel.edocument.modules.inventory.application.mappers;
//
//import com.viettel.edocument.modules.inventory.api.models.basemodel.ChungTuKhoChiTietModel;
//import com.viettel.edocument.modules.inventory.application.dtos.ChungTuKhoChiTietDto;
//import com.viettel.edocument.modules.inventory.domain.entities.ChungTuKhoChiTiet;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import org.mapstruct.MappingTarget;
//import org.mapstruct.ReportingPolicy;
//
//import java.util.List;
//
//@Mapper(
//        componentModel = "spring",
//        unmappedTargetPolicy = ReportingPolicy.IGNORE,
//        unmappedSourcePolicy = ReportingPolicy.IGNORE
//)
//public interface ChungTuKhoChiTietMapper {
//
//    // =================================================================
//    //                  PHẦN 1: MODEL (Controller) ↔ DTO
//    // =================================================================
//
//    /**
//     * Map từ Model (Controller) sang DTO
//     */
//    ChungTuKhoChiTietDto ModelToDTO(ChungTuKhoChiTietModel model);
//
//    /**
//     * Map từ DTO sang Model (Controller)
//     */
//    ChungTuKhoChiTietModel DTOToModel(ChungTuKhoChiTietDto dto);
//
//    /**
//     * Map List DTO sang List Model
//     */
//    List<ChungTuKhoChiTietModel> DTOToModelList(List<ChungTuKhoChiTietDto> dtos);
//
//    /**
//     * Map List Model sang List DTO
//     */
//    List<ChungTuKhoChiTietDto> ModelToDTOList(List<ChungTuKhoChiTietModel> models);
//
//    // =================================================================
//    //                  PHẦN 2: DTO ↔ ENTITY
//    // =================================================================
//
//    /**
//     * Map từ DTO sang Entity (dùng khi tạo mới)
//     */
//    ChungTuKhoChiTiet DTOToEntity(ChungTuKhoChiTietDto dto);
//
//    /**
//     * Map từ Entity sang DTO (dùng khi trả về client)
//     */
//    ChungTuKhoChiTietDto EntityToDTO(ChungTuKhoChiTiet entity);
//
//    /**
//     * Map List Entity sang List DTO
//     */
//    List<ChungTuKhoChiTietDto> EntityToDTOList(List<ChungTuKhoChiTiet> entities);
//
//    /**
//     * Map List DTO sang List Entity
//     */
//    List<ChungTuKhoChiTiet> DTOToEntityList(List<ChungTuKhoChiTietDto> dtos);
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
//    void updateEntityFromDTO(@MappingTarget ChungTuKhoChiTiet entity, ChungTuKhoChiTietDto dto);
//
//}