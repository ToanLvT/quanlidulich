//package com.viettel.edocument.modules.inventory.infrastructure.repositories;
//
//import com.viettel.edocument.modules.inventory.domain.entities.ChungTuKho;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.UUID;
//
//@Repository
//public interface ChungTuKhoRepository extends JpaRepository<ChungTuKho, Long>, JpaSpecificationExecutor<ChungTuKho> {
//    /**
//     * Lấy danh sách ChungTuKho theo filter với phân trang chuẩn Spring Data JPA
//     */
//    @Query("""
//            SELECT DISTINCT ct
//            FROM ChungTuKho ct
//            LEFT JOIN ct.chiTietList ctct
//            WHERE ct.comId = :comId
//              AND ct.loaiChungTu = :loaiChungTu
//              AND ct.isDeleted = :isDeleted
//              AND ct.noiBo = :noiBo
//
//              AND (:donViId IS NULL OR ct.donViId = :donViId)
//              AND (:trangThai = -1 OR ct.trangThai = :trangThai)
//              AND (:khoID IS NULL OR ct.khoGiaoDichId = :khoID)
//              AND (:khoNhapID IS NULL OR ct.khoNhapDieuChuyenId = :khoNhapID)
//              AND (:timeFrom IS NULL OR ct.ngayPhatSinh >= :timeFrom)
//              AND (:timeTo IS NULL OR ct.ngayPhatSinh < :timeTo)
//              AND (:keyword IS NULL OR
//                   LOWER(ct.noiDungPhatSinh) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
//                   LOWER(ct.soChungTu) LIKE LOWER(CONCAT('%', :keyword, '%')))
//              AND (:doiTac IS NULL OR
//                   LOWER(ct.maDoiTac) LIKE LOWER(CONCAT('%', :doiTac, '%')) OR
//                   LOWER(ct.tenDoiTac) LIKE LOWER(CONCAT('%', :doiTac, '%')))
//              AND (:sanPhamID <= 0 OR EXISTS (
//                   SELECT 1 FROM ct.chiTietList d WHERE d.sanPhamId = :sanPhamID))
//            """)
//    Page<ChungTuKho> findByFilter(
//            @Param("comId") Integer comId,
//            @Param("donViId") UUID donViId,
//            @Param("loaiChungTu") String loaiChungTu,
//            @Param("trangThai") Integer trangThai,
//            @Param("doiTac") String doiTac,
//            @Param("timeFrom") LocalDateTime timeFrom,
//            @Param("timeTo") LocalDateTime timeTo,
//            @Param("khoID") String khoID,
//            @Param("khoNhapID") String khoNhapID,
//            @Param("sanPhamID") Long sanPhamID,
//            @Param("keyword") String keyword,
//            @Param("isDeleted") Boolean isDeleted,
//            @Param("noiBo") Boolean noiBo,
//            Pageable pageable
//    );
//
//    /**
//     * Lấy danh sách ChungTuKho theo nghiệp vụ Nhập/Xuất luôn với phân trang
//     */
//    @Query("""
//            SELECT ct
//            FROM ChungTuKho ct
//            WHERE ct.comId = :comId
//              AND ct.loaiChungTu = :loaiChungTu
//              AND ct.isDeleted = false
//
//              AND (:donViId IS NULL OR ct.donViId = :donViId)
//              AND (:donViThucHienID IS NULL OR ct.donViThucHienId = :donViThucHienID)
//              AND (:trangThai = -1 OR ct.trangThai = :trangThai)
//              AND (:timeFrom IS NULL OR ct.ngayPhatSinh >= :timeFrom)
//              AND (:timeTo IS NULL OR ct.ngayPhatSinh < :timeTo)
//              AND (:doiTac IS NULL OR
//                   LOWER(ct.maDoiTac) LIKE LOWER(CONCAT('%', :doiTac, '%')) OR
//                   LOWER(ct.tenDoiTac) LIKE LOWER(CONCAT('%', :doiTac, '%')))
//            """)
//    Page<ChungTuKho> listNhapXuatLuon(
//            @Param("comId") Integer comId,
//            @Param("donViId") UUID donViId,
//            @Param("donViThucHienID") UUID donViThucHienID,
//            @Param("loaiChungTu") String loaiChungTu,
//            @Param("trangThai") Integer trangThai,
//            @Param("doiTac") String doiTac,
//            @Param("timeFrom") LocalDateTime timeFrom,
//            @Param("timeTo") LocalDateTime timeTo,
//            Pageable pageable
//    );
//
//    /**
//     * Tổng hợp Nhập/Xuất theo nhiều điều kiện
//     */
//    @Query("""
//            SELECT DISTINCT ct
//            FROM ChungTuKho ct
//            LEFT JOIN ct.chiTietList ctct
//            WHERE ct.comId = :comId
//              AND ct.ngayPhatSinh >= :fromDate
//              AND ct.ngayPhatSinh <= :toDate
//              AND ct.isDeleted = false
//
//              AND (:donViID IS NULL OR ct.donViId = :donViID)
//              AND (:status = -1 OR ct.trangThai = :status)
//              AND (:khoID IS NULL OR ct.khoGiaoDichId = :khoID OR ct.khoNhapDieuChuyenId = :khoID)
//              AND (:keyword IS NULL OR EXISTS (
//                   SELECT 1 FROM ct.chiTietList d
//                   WHERE LOWER(d.tenSanPham) LIKE LOWER(CONCAT('%', :keyword, '%'))
//              ))
//            """)
//    List<ChungTuKho> tongHopNhapXuat(
//            @Param("comId") Integer comId,
//            @Param("donViID") UUID donViID,
//            @Param("khoID") String khoID,
//            @Param("keyword") String keyword,
//            @Param("fromDate") LocalDateTime fromDate,
//            @Param("toDate") LocalDateTime toDate,
//            @Param("status") Integer status
//    );
//
//
//}
