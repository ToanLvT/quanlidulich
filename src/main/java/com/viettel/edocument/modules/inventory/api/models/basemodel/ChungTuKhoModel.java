//package com.viettel.edocument.modules.inventory.api.models.basemodel;
//
//import com.viettel.edocument.modules.inventory.domain.enums.DocumentStatus;
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.UUID;
//import lombok.*;
//
//@Getter
//@Setter
//@NoArgsConstructor          // Constructor không tham số (rất quan trọng cho JSON, MapStruct...)
//@AllArgsConstructor         // Constructor có tất cả tham số
//@Builder                    // Hỗ trợ Builder pattern
//public class ChungTuKhoModel {
//
//    private Boolean isLocked = false;
//    private Boolean isDeleted;
//    private Long id;
//    private Integer comId;
//    private UUID donViId = UUID.fromString("00000000-0000-0000-0000-000000000000");
//    private String createdBy;
//    private String createdAt ;
//    private String updatedBy;
//    private String updatedAt ;
//
//    private Integer chiTieuId;
//    private String maNghiepVu;
//    private String loaiChungTu;
//    private String soChungTu;
//
//    private String ngayPhatSinh ;
//    private String ngayHachToan ;
//    private String ngayNhapDC ;
//
//    private Integer nhomDoiTacId;
//    private String maDoiTac;
//    private String tenDoiTac;
//    private String dienThoaiDoiTac;
//    private String diaChiDoiTac;
//    private String maKhoNhan;
//    private String kemTheoChungTu;
//    private String khoGiaoDichId;
//    private String khoNhapDieuChuyenId;
//
//    private UUID doiTuongId = UUID.fromString("00000000-0000-0000-0000-000000000000");
//
//    private BigDecimal tyGia = BigDecimal.ZERO;
//    private BigDecimal tienNguyenTe = BigDecimal.ZERO;
//    private BigDecimal tienThue = BigDecimal.ZERO;
//    private BigDecimal tienChuaThue = BigDecimal.ZERO;
//    private BigDecimal tienCoThue = BigDecimal.ZERO;
//    private BigDecimal tongSoLuong = BigDecimal.ZERO;
//
//    private String ghiChu;
//    private String soHoaDon;
//    private LocalDate ngayHoaDon = LocalDate.now();
//
//    private UUID phanXuongId = UUID.fromString("00000000-0000-0000-0000-000000000000");
//    private UUID caLamViecId = UUID.fromString("00000000-0000-0000-0000-000000000000");
//
//    private String noiDungPhatSinh;
//    private String diaChiBoPhan;
//
//    private DocumentStatus trangThai;
//
//    private Boolean noiBo = false;
//    private Boolean trongNuoc = true;
//
//    private String maNguonGoc;
//    private Integer soChuyen;
//    private String maKhuVuc;
//    private Long refId;
//
//    private Boolean tongHopGiaoNoiBo = false;
//    private String nghiepVuGiaoNoiBo = "";
//
//    private UUID donViThucHienId = UUID.fromString("00000000-0000-0000-0000-000000000000");
//
//    // Danh sách chi tiết
//    private List<ChungTuKhoChiTietModel> listChungTuChiTiet = new ArrayList<>();
//
//    // Danh sách hao hụt (nếu có)
//    private List<ChungTuHaoHutModel> haoHuts = new ArrayList<>();
//}
