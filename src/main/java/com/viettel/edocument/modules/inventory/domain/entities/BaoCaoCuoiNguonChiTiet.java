//package com.viettel.edocument.modules.inventory.domain.entities;
//
//import jakarta.persistence.*;
//import lombok.*;
//
////@Entity
////@Table(name = "baocaocuoinguonchitiet")
////@Getter
////@Setter
////@NoArgsConstructor          // Constructor không tham số (rất quan trọng cho JSON, MapStruct...)
////@AllArgsConstructor         // Constructor có tất cả tham số
////@Builder                    // Hỗ trợ Builder pattern
//public class BaoCaoCuoiNguonChiTiet {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id")
//    private Integer id;
//
//    @Column(name = "comid")
//    private Integer comId = 0;
//
//    @Column(name = "baocaoid")
//    private Integer baoCaoId;
//
//    @Column(name = "thanmua", length = 2048)
//    private String thanMua;
//
//    @Column(name = "thanban", length = 2048)
//    private String thanBan;
//
//    @Column(name = "tonkho", length = 2048)
//    private String tonKho;
//
//    @Column(name = "doanhthu", length = 2048)
//    private String doanhThu;
//}