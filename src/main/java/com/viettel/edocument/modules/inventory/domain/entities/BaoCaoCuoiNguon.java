//package com.viettel.edocument.modules.inventory.domain.entities;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
////@Entity
////@Table(name = "baocaocuoinguon")
////@Getter
////@Setter
////@NoArgsConstructor          // Constructor không tham số (rất quan trọng cho JSON, MapStruct...)
////@AllArgsConstructor         // Constructor có tất cả tham số
////@Builder                    // Hỗ trợ Builder pattern
//public class BaoCaoCuoiNguon {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id")
//    private Integer id;
//
//    @Column(name = "comid", nullable = false)
//    private Integer comId = 0;
//
//    @Column(name = "donviid", length = 50)
//    private String donViId;
//
//    @Column(name = "madonvi", length = 50)
//    private String maDonVi;
//
//    @Column(name = "tendonvi", length = 150)
//    private String tenDonVi;
//
//    @Column(name = "loaidonvi")
//    private Integer loaiDonVi;
//
//    @Column(name = "baocaothantct", columnDefinition = "BIT")
//    private Boolean baoCaoThanTCT;
//
//    @Column(name = "baocaothanmuakd", columnDefinition = "BIT")
//    private Boolean baoCaoThanMuaKD;
//
//    @Column(name = "ngaybatdau")
//    private LocalDateTime ngayBatDau;
//
//    @Column(name = "ngayketthuc")
//    private LocalDateTime ngayKetThuc;
//
//    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    @JoinColumn(name = "baocaoid")                    // Tên cột khóa ngoại trong bảng chi tiết
//    private List<BaoCaoCuoiNguonChiTiet> chiTietBaoCao = new ArrayList<>();
//
//    // Helper methods
//    public void addChiTiet(BaoCaoCuoiNguonChiTiet chiTiet) {
//        if (chiTietBaoCao == null) {
//            chiTietBaoCao = new ArrayList<>();
//        }
//        chiTietBaoCao.add(chiTiet);
//    }
//
//    public void removeChiTiet(BaoCaoCuoiNguonChiTiet chiTiet) {
//        if (chiTietBaoCao != null) {
//            chiTietBaoCao.remove(chiTiet);
//        }
//    }
//}