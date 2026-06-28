//package com.viettel.edocument.modules.inventory.domain.entities;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
////@Entity
////@Table(name = "chungtu")
////@Getter
////@Setter
////@NoArgsConstructor          // Constructor không tham số (rất quan trọng cho JSON, MapStruct...)
////@AllArgsConstructor         // Constructor có tất cả tham số
////@Builder                    // Hỗ trợ Builder pattern
//public class ChungTuKho {
//
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    @Column(name = "id")
////    private Long id;
////
////    @Column(name = "loaichungtu", length = 50)
////    private String loaiChungTu;
////
////    @Column(name = "sochungtu", length = 50)
////    private String soChungTu;
////
////    @Column(name = "ngayphatsinh")
////    private LocalDateTime ngayPhatSinh;
////
////    @Column(name = "ngayhachtoan")
////    private LocalDateTime ngayHachToan;
////
////    @Column(name = "kemtheochungtu", length = 50)
////    private String kemTheoChungTu;
////
////    @Column(name = "khogiaodichid", length = 38)
////    private String khoGiaoDichId;
////
////    @Column(name = "khonhapdieuchuyenid", length = 38)
////    private String khoNhapDieuChuyenId;
////
////    @Column(name = "doituongid", length = 38)
////    private String doiTuongId;
////
////    @Column(name = "loaitien", length = 50)
////    private String loaiTien;
////
////    @Column(name = "tygia", precision = 18, scale = 6)
////    private BigDecimal tyGia;
////
////    @Column(name = "tiennguyente", precision = 18, scale = 6)
////    private BigDecimal tienNguyenTe;
////
////    @Column(name = "tienchuathue", precision = 18, scale = 6)
////    private BigDecimal tienChuaThue;
////
////    @Column(name = "tienthue", precision = 18, scale = 6)
////    private BigDecimal tienThue;
////
////    @Column(name = "tiencothue", precision = 18, scale = 6)
////    private BigDecimal tienCoThue;
////
////    @Column(name = "tongsoluong", precision = 18, scale = 6)
////    private BigDecimal tongSoLuong;
////
////    @Column(name = "ghichu", length = 150)
////    private String ghiChu;
////
////    @Column(name = "tienbangchu", length = 150)
////    private String tienBangChu;
////
////    @Column(name = "sohoadon", length = 50)
////    private String soHoaDon;
////
////    @Column(name = "ngayhoadon")
////    private LocalDateTime ngayHoaDon;
////
////    @Column(name = "phanxuongid", length = 38)
////    private String phanXuongId;
////
////    @Column(name = "calamviecid", length = 38)
////    private String caLamViecId;
////
////    @Column(name = "noidungphatsinh", length = 150)
////    private String noiDungPhatSinh;
////
////    @Column(name = "diachibophan", length = 150)
////    private String diaChiBoPhan;
////
////    @Column(name = "islocked", columnDefinition = "BIT")
////    private Boolean isLocked;
////
////    @Column(name = "isdeleted", columnDefinition = "BIT")
////    private Boolean isDeleted;
////
////    @Column(name = "donviid", length = 38)
////    private String donViId;
////
////    @Column(name = "createdby", length = 50)
////    private String createdBy;
////
////    @Column(name = "createdat")
////    private LocalDateTime createdAt;
////
////    @Column(name = "updatedby", length = 50)
////    private String updatedBy;
////
////    @Column(name = "updatedat")
////    private LocalDateTime updatedAt;
////
////    @Column(name = "trangthai")
////    private Integer trangThai;
////
////    @Column(name = "noibo", columnDefinition = "BIT")
////    private Boolean noiBo;
////
////    @Column(name = "makhonhan", length = 50)
////    private String maKhoNhan;
////
////    @Column(name = "madoitac", length = 50)
////    private String maDoiTac;
////
////    @Column(name = "tendoitac", length = 150)
////    private String tenDoiTac;
////
////    @Column(name = "dienthoaidoitac", length = 50)
////    private String dienThoaiDoiTac;
////
////    @Column(name = "diachidoitac", length = 150)
////    private String diaChiDoiTac;
////
////    @Column(name = "manghiepvu", length = 50)
////    private String maNghiepVu;
////
////    @Column(name = "comid")
////    private Integer comId;
////
////    @Column(name = "sochuyen")
////    private Integer soChuyen;
////
////    @Column(name = "ngaynhapdc")
////    private LocalDateTime ngayNhapDC;
////
////    @Column(name = "chitieuid")
////    private Integer chiTieuId;
////
////    @Column(name = "makhuvuc", length = 50)
////    private String maKhuVuc;
////
////    @Column(name = "trongnuoc", columnDefinition = "BIT")
////    private Boolean trongNuoc;
////
////    @Column(name = "refid")
////    private Long refId;
////
////    @Column(name = "nhomdoitacid")
////    private Integer nhomDoiTacId;
////
////    @Column(name = "phuongan", columnDefinition = "BIT")
////    private Boolean phuongAn = false;
////
////    @Column(name = "tonghopgiaonoibo", columnDefinition = "BIT")
////    private Boolean tongHopGiaoNoiBo = false;
////
////    @Column(name = "nghiepvugiaonoibo", length = 50)
////    private String nghiepVuGiaoNoiBo;
////
////    @Column(name = "manguongoc", length = 50)
////    private String maNguonGoc;
////
////    @Column(name = "donvithuchienid", length = 64)
////    private String donViThucHienId;
////
////    // ==================== RELATIONSHIP ====================
////    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
////    @JoinColumn(name = "chungtuid")           // Tên cột khóa ngoại trong bảng chungtuchitiet
////    private List<ChungTuKhoChiTiet> chiTietList = new ArrayList<>();
////
////    // Helper methods
////    public void addChiTiet(ChungTuKhoChiTiet chiTiet) {
////        if (chiTietList == null) {
////            chiTietList = new ArrayList<>();
////        }
////        chiTietList.add(chiTiet);
////    }
////
////    public void removeChiTiet(ChungTuKhoChiTiet chiTiet) {
////        chiTietList.remove(chiTiet);
////    }
//}
