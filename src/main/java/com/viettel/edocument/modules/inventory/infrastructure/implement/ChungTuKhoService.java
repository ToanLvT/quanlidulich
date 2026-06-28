//package com.viettel.edocument.modules.inventory.infrastructure.implement;
//
//import com.viettel.edocument.common.exception.base.BaseException;
//import com.viettel.edocument.common.exception.base.ErrorCode;
//import com.viettel.edocument.modules.inventory.application.dtos.ChungTuKhoChiTietDto;
//import com.viettel.edocument.modules.inventory.application.dtos.ChungTuKhoDto;
//import com.viettel.edocument.modules.inventory.application.interfaces.IChungTuKhoService;
//import com.viettel.edocument.modules.inventory.application.mappers.ChungTuKhoChiTietMapper;
//import com.viettel.edocument.modules.inventory.application.mappers.ChungTuKhoMapper;
//import com.viettel.edocument.modules.inventory.domain.entities.ChungTuKho;
//import com.viettel.edocument.modules.inventory.domain.entities.ChungTuKhoChiTiet;
//import com.viettel.edocument.modules.inventory.domain.enums.DocumentStatus;
//import com.viettel.edocument.modules.inventory.infrastructure.repositories.ChungTuKhoChiTietRepository;
//import com.viettel.edocument.modules.inventory.infrastructure.repositories.ChungTuKhoRepository;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.*;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class ChungTuKhoService implements IChungTuKhoService {
//
//    private final ChungTuKhoRepository chungTuKhoRepository;
//    private final ChungTuKhoChiTietRepository chungTuKhoChiTietRepository;
//    private final ChungTuKhoMapper chungTuKhoMapper;
//    private final ChungTuKhoChiTietMapper chungTuKhoChiTietMapper;
//
//    @Override
//    public List<ChungTuKhoChiTietDto> listByDoiTac(Integer comId, List<String> docTypes, String maDoiTac, LocalDateTime timeFrom, LocalDateTime timeTo) {
//
//        List<ChungTuKhoChiTiet> items = chungTuKhoChiTietRepository.findByDoiTac(comId, docTypes, maDoiTac, timeFrom, timeTo.plusDays(1), DocumentStatus.CHUA_CHOT_SO.getValue());
//        return chungTuKhoChiTietMapper.EntityToDTOList(items);
//    }
//
//    @Override
//    public Page<ChungTuKhoDto> getByFilter(Integer comId, UUID donViId, String loaiChungTu, Integer trangThai, String doiTac, LocalDateTime timeFrom, LocalDateTime timeTo, String khoID, String khoNhapID, Long sanPhamID, String keyword, Integer pageIndex, Integer pageSize, Boolean isDeleted, Boolean noiBo) {
//        // Xử lý timeTo + 1 ngày (tương đương AddDays(1))
//        LocalDateTime effectiveTo = timeTo != null ? timeTo.plusDays(1) : null;
//        Pageable pageable = PageRequest.of(pageIndex, pageSize, Sort.by("ngayPhatSinh").descending());
//        Page<ChungTuKho> pageResult = chungTuKhoRepository.findByFilter(comId, donViId, loaiChungTu, trangThai, doiTac, timeFrom, effectiveTo, khoID, khoNhapID, sanPhamID, keyword, isDeleted, noiBo, pageable);
//
//        return pageResult.map(chungTuKhoMapper::EntityToDTO);
//    }
//
//    @Override
//    public Page<ChungTuKhoDto> listNhapXuatLuon(Integer comId, UUID donViId, UUID donViThucHienID, String loaiChungTu, Integer trangThai, String doitac, LocalDateTime timeFrom, LocalDateTime timeTo, Integer pageIndex, Integer pageSize) {
//        // Xử lý timeTo + 1 ngày (tương đương AddDays(1))
//        LocalDateTime effectiveTo = timeTo != null ? timeTo.plusDays(1) : null;
//        Pageable pageable = PageRequest.of(pageIndex, pageSize, Sort.by("ngayPhatSinh").descending());
//        Page<ChungTuKho> pageResult = chungTuKhoRepository.listNhapXuatLuon(comId, donViId, donViThucHienID, loaiChungTu, trangThai, doitac, timeFrom, effectiveTo, pageable);
//
//        return pageResult.map(chungTuKhoMapper::EntityToDTO);
//    }
//
//    @Override
//    public List<ChungTuKhoDto> tongHopNhapXuat(Integer comId, UUID donViID, String khoGiaoDichID, String keyword, LocalDateTime fromDate, LocalDateTime toDate, Integer status) {
//        List<ChungTuKho> result = chungTuKhoRepository.tongHopNhapXuat(comId, donViID, khoGiaoDichID, keyword, fromDate, toDate, status);
//
//        return result.stream()
//                .map(chungTuKhoMapper::EntityToDTO)
//                .toList();
//    }
//
//    @Override
//    public List<ChungTuKhoChiTietDto> listTongHopGiaoNoiBo(Integer comId, UUID donViId, String khoId, String loaiChungTu, LocalDateTime fromDate, LocalDateTime toDate, String maNguonGoc, Boolean nhapKhau) {
//        List<ChungTuKhoChiTiet> result = chungTuKhoChiTietRepository.listTongHopGiaoNoiBo(comId, donViId, khoId, loaiChungTu, fromDate, toDate, DocumentStatus.CHUA_CHOT_SO.getValue(), maNguonGoc, nhapKhau);
//
//        return result.stream()
//                .map(chungTuKhoChiTietMapper::EntityToDTO)
//                .toList();
//    }
//
//    @Override
//    @Transactional
//    public Boolean luuChungTu(ChungTuKhoDto chungTu, List<ChungTuKhoChiTietDto> chungTuChiTiets) {
//
//        ChungTuKho entity = chungTu.getId() != null && chungTu.getId() > 0
//                ? chungTuKhoRepository.findById(chungTu.getId())
//                .orElseThrow(() -> new BaseException(ErrorCode.NOT_FOUND.getCode(),
//                        ErrorCode.NOT_FOUND.getMessage() + chungTu.getId(),
//                        ErrorCode.NOT_FOUND.getStatus()))
//                : new ChungTuKho();
//
//        // Map dữ liệu từ DTO sang Entity
//        entity = chungTuKhoMapper.DTOToEntity(chungTu);
//
//
//        // === Xử lý số chứng từ (nếu chưa có) ===
////        if (StringUtils.isBlank(entity.getSoChungTu())) {
////            Kho kho = khoService.getById(entity.getKhoGiaoDichID());
////            int quarter = CommonUtils.getQuarter(entity.getNgayPhatSinh());
////
////            WhNoTransaction noTran = new WhNoTransaction(
////                    entity.getDonViID(),
////                    entity.getLoaiChungTu(),
////                    entity.getKhoGiaoDichID(),
////                    entity.getNgayPhatSinh().getYear(),
////                    quarter
////            );
////
////            synchronized (noTran) {
////                long currentNo = noTran.currentNo();
////                if (kho != null) {
////                    entity.setSoChungTu(noTran.getCode(kho.getMaSo(), currentNo));
////                } else {
////                    entity.setSoChungTu(String.valueOf(currentNo));
////                }
////                noTran.commitTran();
////            }
////        }
//
//        // === Lưu chứng từ chính ===
//        entity = chungTuKhoRepository.save(entity);
//
//
//        // Xóa các chi tiết bị xóa bởi user
//        List<ChungTuKhoChiTiet> details = chungTuKhoChiTietMapper.DTOToEntityList(chungTuChiTiets);
//        if (entity.getId() != null) {
//            Set<Long> keptIds = chungTuChiTiets.stream()
//                    .map(ChungTuKhoChiTietDto::getId)
//                    .filter(Objects::nonNull)
//                    .collect(Collectors.toSet());
//
//            List<ChungTuKhoChiTiet> toDelete = chungTuKhoChiTietRepository
//                    .findByChungTuIdAndIdNotIn(entity.getId(), keptIds);
//
//            if (!toDelete.isEmpty()) {
//                chungTuKhoChiTietRepository.deleteAll(toDelete);
//            }
//        }
//
//
//        // Lưu / cập nhật chi tiết
////        for (ChungTuKhoChiTiet detail : details) {
////            SanPham sanPham = sanPhamService.getById(detail.getSanPhamID());
////            ItemCategory itemCate = itemCategoryService.getByKey(sanPham.getCategoryID());
////
////            detail.setChungTuID(entity.getId());
////            detail.setComID(entity.getComID());
////            detail.setDonViID(entity.getDonViID());
////            detail.setLoaiChungTu(entity.getLoaiChungTu());
////            detail.setNhomDoiTacID(entity.getNhomDoiTacID());
////            detail.setMaDoiTac(entity.getMaDoiTac());
////            detail.setTenDoiTac(entity.getTenDoiTac());
////            detail.setDiaChiDoiTac(entity.getDiaChiDoiTac());
////            detail.setDienThoaiDoiTac(entity.getDienThoaiDoiTac());
////            detail.setSoHoaDon(entity.getSoHoaDon());
////            detail.setMaNghiepVu(StringUtils.defaultIfBlank(detail.getMaNghiepVu(), entity.getMaNghiepVu()));
////            detail.setDoiTuongID(detail.getDoiTuongID() != null ? detail.getDoiTuongID() : entity.getDoiTuongID());
////
////            detail.setCreatedAt(entity.getCreatedAt());
////            detail.setCreatedBy(entity.getCreatedBy());
////            detail.setUpdatedAt(entity.getUpdatedAt());
////            detail.setUpdatedBy(entity.getUpdatedBy());
////            detail.setTrangThai(entity.getTrangThai());
////            detail.setNgayPhatSinh(entity.getNgayPhatSinh());
////            detail.setNgayNhapDC(entity.getNgayNhapDC());
////            detail.setNoiBo(entity.getNoiBo());
////            detail.setMaKhoNhan(entity.getMaKhoNhan());
////            detail.setChiTieuID(entity.getChiTieuID());
////            detail.setDonViThucHienID(entity.getDonViThucHienID());
////
////            // Thông tin từ sản phẩm
////            detail.setItemGroupID(sanPham.getGroupID());
////            detail.setItemCategoryID(sanPham.getCategoryID());
////            detail.setTrongNuoc(itemCate.getTinhChat() != 2);
////
////            chungTuKhoChiTietRepository.save(detail);
////        }
//
//
//        return true;
//    }
//
//    @Override
//    public Boolean delete(Long id) {
//        return null;
//    }
//
//    @Override
//    public List<ChungTuKhoDto> getByIds(Integer comId, String docType, List<Long> ids) {
//        return List.of();
//    }
//
//    @Override
//    public Optional<ChungTuKhoDto> getByKey(Long id) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<ChungTuKhoDto> getByRefId(Long refId) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Boolean updateStatus(Long id, DocumentStatus status, Boolean isLocked) {
//        return null;
//    }
//
//    @Override
//    public Boolean usedCustomer(Integer comId, Integer customerGroupId, String customerCode) {
//        return null;
//    }
//
//    @Override
//    public Boolean executeNonQuery(String query) {
//        return null;
//    }
//}
