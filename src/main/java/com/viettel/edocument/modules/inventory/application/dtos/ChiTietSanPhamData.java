//package com.viettel.edocument.modules.inventory.application.dtos;
//
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class ChiTietSanPhamData {
//
//    private Long id;
//    private Long chungTuID;
//    private String soChungTu;
//    private String loaiChungTu;
//    private LocalDateTime ngayPhatSinh = LocalDateTime.now();
//
//    private String khoGiaoDichID;
//    private String khoNhapDieuChuyenID;
//    private String soHieuNhap;
//    private String soHieuXuat;
//    private String noiDung;
//
//    private BigDecimal soLuong;
//    private BigDecimal donGia;
//    private BigDecimal tienChuaThue;
//
//    private BigDecimal soLuongNhap;
//    private BigDecimal giaTriNhap;
//    private BigDecimal soLuongXuat;
//    private BigDecimal giaTriXuat;
//    private BigDecimal soLuongTon;
//    private BigDecimal giaTriTon;
//    private BigDecimal soLuongHaoHut;
//    private BigDecimal giaTriHaoHut;
//
//    private BigDecimal donGiaNhap;
//    private BigDecimal donGiaXuat;
//
//    private String maNghiepVu;
//    private String maDoiTac;
//    private String tenDoiTac;
//    private UUID doiTuongID;           // Đổi từ string sang UUID cho đúng kiểu
//    private String tenDoiTuong;
//
//    private boolean isDieuChuyen = false;
//    private boolean isKiemKe = false;
//
//    private LocalDateTime sapXepNgayPS;
//
//    // Computed property: Ngày phát sinh dạng "dd/MM"
//    public String getNgayPS() {
//        if (ngayPhatSinh == null) return "";
//        return ngayPhatSinh.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM"));
//    }
//
//    // Computed property: Tháng
//    public int getMonth() {
//        if (ngayPhatSinh == null) return 0;
//        return ngayPhatSinh.getMonthValue();
//    }
//
//    private Long sanPhamID;
//    private String maSanPham;
//    private String tenSanPham;
//    private String quyCachGoi;
//    private String maNguonGoc;
//
//    private BigDecimal wtp;      // Độ ẩm
//    private BigDecimal wtpTB;    // Độ ẩm trung bình
//    private BigDecimal ak;
//    private BigDecimal qkgr;     // Trị số tỏa nhiệt toàn phần
//    private BigDecimal vk;       // Hàm lượng chất bốc khô
//    private BigDecimal skch;     // Hàm lượng lưu huỳnh
//}