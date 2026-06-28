//package com.viettel.edocument.modules.inventory.application.interfaces;
//
//import com.viettel.edocument.modules.inventory.application.dtos.ChungTuKhoChiTietDto;
//import com.viettel.edocument.modules.inventory.application.dtos.ChungTuKhoDto;
//import com.viettel.edocument.modules.inventory.domain.enums.DocumentStatus;
//import org.springframework.data.domain.Page;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
///**
// * Interface Service cho ChungTuKho
// */
//public interface IChungTuKhoService {
//
//    /**
//     * Lấy danh sách chi tiết chứng từ kho theo đối tác
//     */
//    List<ChungTuKhoChiTietDto> listByDoiTac(Integer comId,
//                                            List<String> docTypes,
//                                            String maDoiTac,
//                                            LocalDateTime timeFrom,
//                                            LocalDateTime timeTo);
//
//    /**
//     * Lấy danh sách chứng từ kho theo filter (có phân trang)
//     */
//    Page<ChungTuKhoDto> getByFilter(Integer comId,
//                                    UUID donViId,
//                                    String loaiChungTu,
//                                    Integer trangThai,
//                                    String doiTac,
//                                    LocalDateTime timeFrom,
//                                    LocalDateTime timeTo,
//                                    String khoID,
//                                    String khoNhapID,
//                                    Long sanPhamID,
//                                    String keyword,
//                                    Integer page,
//                                    Integer limit,
//                                    Boolean isDeleted,
//                                    Boolean noiBo);
//
//    /**
//     * Danh sách nhập xuất luôn
//     */
//    Page<ChungTuKhoDto> listNhapXuatLuon(Integer comId,
//                                         UUID donViId,
//                                         UUID donViThucHienID,
//                                         String loaiChungTu,
//                                         Integer trangThai,
//                                         String doitac,
//                                         LocalDateTime timeFrom,
//                                         LocalDateTime timeTo,
//                                         Integer pageIndex,
//                                         Integer pageSize);
//
//    /**
//     * Tổng hợp nhập xuất
//     */
//    List<ChungTuKhoDto> tongHopNhapXuat(Integer comId,
//                                        UUID donViID,
//                                        String khoGiaoDichID,
//                                        String keyword,
//                                        LocalDateTime fromDate,
//                                        LocalDateTime toDate,
//                                        Integer status);
//
//    /**
//     * Tổng hợp giao nội bộ
//     */
//    List<ChungTuKhoChiTietDto> listTongHopGiaoNoiBo(Integer comId,
//                                                    UUID donViId,
//                                                    String khoId,
//                                                    String loaiChungTu,
//                                                    LocalDateTime fromDate,
//                                                    LocalDateTime toDate,
//                                                    String maNguonGoc,
//                                                    Boolean nhapKhau);
//
//    /**
//     * Lưu chứng từ kho (có chi tiết)
//     */
//    Boolean luuChungTu(ChungTuKhoDto chungTu,
//                       List<ChungTuKhoChiTietDto> chungTuChiTiets);
//
//    /**
//     * Xóa chứng từ kho
//     */
//    Boolean delete(Long id);
//
//    /**
//     * Lấy danh sách chứng từ theo danh sách ID
//     */
//    List<ChungTuKhoDto> getByIds(Integer comId, String docType, List<Long> ids);
//
//    /**
//     * Lấy chứng từ theo ID
//     */
//    Optional<ChungTuKhoDto> getByKey(Long id);
//
//    /**
//     * Lấy chứng từ theo RefID
//     */
//    Optional<ChungTuKhoDto> getByRefId(Long refId);
//
//    /**
//     * Cập nhật trạng thái chứng từ
//     */
//    Boolean updateStatus(Long id, DocumentStatus status, Boolean isLocked);
//
//    /**
//     * Kiểm tra đã sử dụng customer chưa
//     */
//    Boolean usedCustomer(Integer comId, Integer customerGroupId, String customerCode);
//
//    /**
//     * Thực thi câu lệnh SQL không trả về dữ liệu
//     */
//    Boolean executeNonQuery(String query);
//
//}