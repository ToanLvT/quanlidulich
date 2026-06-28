//package com.viettel.edocument.modules.inventory.domain.entities;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
////@Entity
////@Table(name = "chungtuchitiet")
////@Getter
////@Setter
////@NoArgsConstructor          // Constructor không tham số (rất quan trọng cho JSON, MapStruct...)
////@AllArgsConstructor         // Constructor có tất cả tham số
////@Builder                    // Hỗ trợ Builder pattern
//public class ChungTuKhoChiTiet {
//
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    @Column(name = "id")
////    private Long id;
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
////    @Column(name = "chungtuid")
////    private Long chungTuId;
////
////    @Column(name = "loaichungtu", length = 50)
////    private String loaiChungTu;
////
////    @Column(name = "ngayphatsinh")
////    private LocalDateTime ngayPhatSinh;
////
////    @Column(name = "manghiepvu", length = 50)
////    private String maNghiepVu;
////
////    @Column(name = "taikhoanidno", length = 38)
////    private String taiKhoanIdNo;
////
////    @Column(name = "taikhoanidco", length = 38)
////    private String taiKhoanIdCo;
////
////    @Column(name = "noidungchitiet", length = 1000)
////    private String noiDungChiTiet;
////
////    @Column(name = "tiennguyente", precision = 18, scale = 6)
////    private BigDecimal tienNguyenTe;
////
////    @Column(name = "loaitien", length = 50)
////    private String loaiTien;
////
////    @Column(name = "tygia", precision = 18, scale = 6)
////    private BigDecimal tyGia;
////
////    @Column(name = "tienchungtu", precision = 18, scale = 6)
////    private BigDecimal tienChungTu;
////
////    @Column(name = "thuesuat", precision = 18, scale = 6)
////    private BigDecimal thueSuat;
////
////    @Column(name = "tienthue", precision = 18, scale = 6)
////    private BigDecimal tienThue;
////
////    @Column(name = "tienchuathue", precision = 18, scale = 6)
////    private BigDecimal tienChuaThue;
////
////    @Column(name = "tiencothue", precision = 18, scale = 6)
////    private BigDecimal tienCoThue;
////
////    @Column(name = "khoidno", length = 38)
////    private String khoIdNo;
////
////    @Column(name = "khoidco", length = 38)
////    private String khoIdCo;
////
////    @Column(name = "sanphamid")
////    private Long sanPhamId;
////
////    @Column(name = "phanxuongidno", length = 38)
////    private String phanXuongIdNo;
////
////    @Column(name = "phanxuongidco", length = 38)
////    private String phanXuongIdCo;
////
////    @Column(name = "losanphamidno")
////    private Long loSanPhamIdNo;
////
////    @Column(name = "losanphamidco")
////    private Long loSanPhamIdCo;
////
////    @Column(name = "ghichu", length = 200)
////    private String ghiChu;
////
////    @Column(name = "sohoadon", length = 50)
////    private String soHoaDon;
////
////    @Column(name = "ngayhoadon")
////    private LocalDateTime ngayHoaDon;
////
////    @Column(name = "doituongidno", length = 50)
////    private String doiTuongIdNo;
////
////    @Column(name = "doituongid", length = 50)
////    private String doiTuongId;
////
////    @Column(name = "doituongidco", length = 50)
////    private String doiTuongIdCo;
////
////    @Column(name = "stt")
////    private Integer stt;
////
////    @Column(name = "dotroak", precision = 18, scale = 6)
////    private BigDecimal doTroAk;
////
////    @Column(name = "nhiettri", precision = 18, scale = 6)
////    private BigDecimal nhietTri;
////
////    @Column(name = "doam", precision = 18, scale = 6)
////    private BigDecimal doAm;
////
////    @Column(name = "doamtb", precision = 18, scale = 6)
////    private BigDecimal doAmTb;
////
////    @Column(name = "sluongcan", precision = 18, scale = 6)
////    private BigDecimal sLuongCan;
////
////    @Column(name = "chenhlech", precision = 18, scale = 6)
////    private BigDecimal chenhLech;
////
////    @Column(name = "trangthai")
////    private Integer trangThai;
////
////    @Column(name = "masanpham", length = 50)
////    private String maSanPham;
////
////    @Column(name = "tensanpham", length = 150)
////    private String tenSanPham;
////
////    @Column(name = "quycachgoi", length = 50)
////    private String quyCachGoi;
////
////    @Column(name = "wtp", precision = 18, scale = 6)
////    private BigDecimal wtp;
////
////    @Column(name = "wtptb", precision = 18, scale = 6)
////    private BigDecimal wtpTb;
////
////    @Column(name = "ak", precision = 18, scale = 6)
////    private BigDecimal ak;
////
////    @Column(name = "vk", precision = 18, scale = 6)
////    private BigDecimal vk;
////
////    @Column(name = "skch", precision = 18, scale = 6)
////    private BigDecimal skch;
////
////    @Column(name = "qkgr", precision = 18, scale = 6)
////    private BigDecimal qkgr;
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
////    @Column(name = "comid")
////    private Integer comId;
////
////    @Column(name = "itemgroupid")
////    private Integer itemGroupId;
////
////    @Column(name = "itemcategoryid")
////    private Integer itemCategoryId;
////
////    @Column(name = "soluong", precision = 20, scale = 6)
////    private BigDecimal soLuong;
////
////    @Column(name = "dongia", precision = 20, scale = 6)
////    private BigDecimal donGia;
////
////    @Column(name = "ngaynhapdc")
////    private LocalDate ngayNhapDC;               // Dùng LocalDate vì cột là DATE
////
////    @Column(name = "chitieuid")
////    private Integer chiTieuId;
////
////    @Column(name = "nghiepvunhap", length = 50)
////    private String nghiepVuNhap;
////
////    @Column(name = "trongnuoc", columnDefinition = "BIT")
////    private Boolean trongNuoc;
////
////    @Column(name = "nhomdoitacid")
////    private Integer nhomDoiTacId;
////
////    @Column(name = "phuongan", columnDefinition = "BIT")
////    private Boolean phuongAn = false;
////
////    @Column(name = "manguongoc", length = 50)
////    private String maNguonGoc;
////
////    @Column(name = "haohut", precision = 20, scale = 6)
////    private BigDecimal haoHut = BigDecimal.valueOf(0);
////
////    @Column(name = "tonghopgiaonoibo", columnDefinition = "BIT")
////    private Boolean tongHopGiaoNoiBo;
////
////    @Column(name = "donvithuchienid", length = 64)
////    private String donViThucHienId;
////
////    @Column(name = "dongiatieuthu", precision = 20, scale = 6)
////    private BigDecimal donGiaTieuThu;
////
////    @Column(name = "chebiensau", columnDefinition = "BIT")
////    private Boolean cheBienSau;
//}