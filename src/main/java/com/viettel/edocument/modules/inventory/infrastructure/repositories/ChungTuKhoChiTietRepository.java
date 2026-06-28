//package com.viettel.edocument.modules.inventory.infrastructure.repositories;
//
//import com.viettel.edocument.modules.inventory.application.dtos.ChiTietSanPhamData;
//import com.viettel.edocument.modules.inventory.application.dtos.ChungTuSumDataDto;
//import com.viettel.edocument.modules.inventory.domain.entities.ChungTuKhoChiTiet;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.time.LocalDateTime;
//import java.util.Collection;
//import java.util.List;
//import java.util.UUID;
//
//@Repository
//public interface ChungTuKhoChiTietRepository extends JpaRepository<ChungTuKhoChiTiet, Long>, JpaSpecificationExecutor<ChungTuKhoChiTiet> {
//
//    /**
//     * Lấy danh sách chi tiết chứng từ kho theo Đối tác (MaDoiTac) và các loại chứng từ
//     */
//    @Query("""
//            SELECT ctct
//            FROM ChungTuKhoChiTiet ctct
//            WHERE ctct.comId = :comId
//              AND ctct.isDeleted = false
//              AND ctct.trangThai >= :trangThaiMin
//              AND ctct.loaiChungTu IN :docTypes
//              AND ctct.maDoiTac = :maDoiTac
//              AND ctct.ngayPhatSinh >= :timeFrom
//              AND ctct.ngayPhatSinh < :timeTo
//            """)
//    List<ChungTuKhoChiTiet> findByDoiTac(
//            @Param("comId") Integer comId,
//            @Param("docTypes") List<String> docTypes,
//            @Param("maDoiTac") String maDoiTac,
//            @Param("timeFrom") LocalDateTime timeFrom,
//            @Param("timeTo") LocalDateTime timeTo,
//            @Param("trangThaiMin") Integer trangThaiMin
//    );
//
//    /**
//     * Lấy danh sách chứng từ chi tiết theo loại chứng từ
//     * ...
//     */
//    @Query("""
//            SELECT ctct
//            FROM ChungTuKhoChiTiet ctct
//            WHERE ctct.comId = :comId
//              AND ctct.loaiChungTu IN :docTypes
//              AND ctct.ngayPhatSinh >= :fromDate
//              AND ctct.ngayPhatSinh < :toDate
//              AND ctct.trangThai != :status
//              AND ctct.isDeleted = false
//              AND (:donViID IS NULL OR ctct.donViId = :donViID)
//            """)
//    List<ChungTuKhoChiTiet> listByDoctype(
//            @Param("comId") Integer comId,
//            @Param("docTypes") List<String> docTypes,
//            @Param("donViID") UUID donViID,
//            @Param("fromDate") LocalDateTime fromDate,
//            @Param("toDate") LocalDateTime toDate,
//            @Param("status") Integer status
//    );
//
//    /**
//     * Tính tổng hợp số lượng, tiền chứng từ theo nhiều điều kiện lọc.
//     * ...
//     */
//    @Query(value = """
//            SELECT
//                SUM(ctct.SLuongCan) as sLuongCan,
//                SUM(ctct.SoLuong)   as soLuong,
//                SUM(ctct.ChenhLech) as chenhLech,
//                SUM(ctct.TienChungTu) as tongTien
//            FROM chungtuchitiet ctct
//            WHERE ctct.IsDeleted = 0
//              AND ctct.TrangThai >= 1
//              AND ctct.ComID = :comId
//              AND (:donViId IS NULL OR ctct.DonViID = :donViId)
//              AND (:loaiChungTu IS NULL OR ctct.LoaiChungTu = :loaiChungTu)
//              AND (:sanPhamID <= 0 OR ctct.SanPhamID = :sanPhamID)
//              AND (:status < 0 OR ctct.TrangThai = :status)
//              AND (:khoID IS NULL OR
//                   (:nhapKho = true AND ctct.KhoIDNo = :khoID) OR
//                   (:nhapKho = false AND ctct.KhoIDCo = :khoID))
//              AND (:doiTac IS NULL OR (ctct.MaDoiTac LIKE :doiTac OR ctct.TenDoiTac LIKE :doiTac))
//              AND (:keyword IS NULL OR ctct.NoiDungChiTiet LIKE :keyword)
//              AND ctct.NgayPhatSinh >= :timeFrom
//              AND ctct.NgayPhatSinh < :timeTo
//            """, nativeQuery = true)
//    ChungTuSumDataDto sumData(
//            @Param("comId") Integer comId,
//            @Param("donViId") UUID donViId,
//            @Param("loaiChungTu") String loaiChungTu,
//            @Param("doiTac") String doiTac,
//            @Param("timeFrom") LocalDateTime timeFrom,
//            @Param("timeTo") LocalDateTime timeTo,
//            @Param("khoID") String khoID,
//            @Param("sanPhamID") Long sanPhamID,
//            @Param("keyword") String keyword,
//            @Param("status") Integer status,
//            @Param("nhapKho") Boolean nhapKho
//    );
//
//    /**
//     * Tính tổng SLuongCan, SoLuong, ChenhLech, TongTien cho nghiệp vụ Nhập/Xuất luôn
//     */
//    @Query(value = """
//            SELECT
//                SUM(ctct.SLuongCan) as sLuongCan,
//                SUM(ctct.SoLuong)   as soLuong,
//                SUM(ctct.ChenhLech) as chenhLech,
//                SUM(ctct.TienCoThue) as tongTien
//            FROM chungtuchitiet ctct
//            WHERE ctct.IsDeleted = 0
//              AND ctct.TrangThai >= 1
//              AND ctct.ComID = :comId
//              AND (:donViId IS NULL OR ctct.DonViID = :donViId)
//              AND (:donViThucHienID IS NULL OR ctct.DonViThucHienID = :donViThucHienID)
//              AND (:loaiChungTu IS NULL OR ctct.LoaiChungTu = :loaiChungTu)
//              AND (:doiTac IS NULL OR (ctct.MaDoiTac LIKE :doiTac OR ctct.TenDoiTac LIKE :doiTac))
//              AND ctct.NgayPhatSinh >= :timeFrom
//              AND ctct.NgayPhatSinh < :timeTo
//            """,
//            nativeQuery = true)
//    ChungTuSumDataDto sumNhapXuatLuon(
//            @Param("comId") Integer comId,
//            @Param("donViId") UUID donViId,
//            @Param("donViThucHienID") UUID donViThucHienID,
//            @Param("loaiChungTu") String loaiChungTu,
//            @Param("doiTac") String doiTac,
//            @Param("timeFrom") LocalDateTime timeFrom,
//            @Param("timeTo") LocalDateTime timeTo
//    );
//
//    /**
//     * Lấy danh sách chi tiết chứng từ kho theo filter + phân trang đặc biệt
//     */
//    @Query("""
//            SELECT ctct
//            FROM ChungTuKhoChiTiet ctct
//            WHERE ctct.comId = :comId
//              AND ctct.loaiChungTu = :loaiChungTu
//              AND ctct.noiBo = :noiBo
//              AND ctct.isDeleted = false
//              AND (:donViID IS NULL OR ctct.donViId = :donViID)
//              AND (:khoID IS NULL OR ctct.khoIdNo = :khoID)
//              AND (:fromDate IS NULL OR ctct.ngayPhatSinh >= :fromDate)
//              AND (:toDate IS NULL OR ctct.ngayPhatSinh < :toDate)
//              AND (:keyword IS NULL OR ctct.tenSanPham LIKE %:keyword%)
//            ORDER BY ctct.ngayPhatSinh DESC
//            """)
//    List<ChungTuKhoChiTiet> findByFilter(
//            @Param("comId") Integer comId,
//            @Param("donViID") UUID donViID,
//            @Param("loaiChungTu") String loaiChungTu,
//            @Param("khoID") String khoID,
//            @Param("keyword") String keyword,
//            @Param("fromDate") LocalDateTime fromDate,
//            @Param("toDate") LocalDateTime toDate,
//            @Param("noiBo") Boolean noiBo
//    );
//
//    /**
//     * Phân trang theo filter - GetbyFilter
//     * Sử dụng Pageable để Spring tự động xử lý LIMIT và OFFSET
//     */
//    @Query("""
//            SELECT ctct
//            FROM ChungTuKhoChiTiet ctct
//            WHERE ctct.comId = :comId
//              AND ctct.loaiChungTu = :loaiChungTu
//              AND ctct.noiBo = :noiBo
//              AND ctct.isDeleted = false
//              AND (:donViID IS NULL OR ctct.donViId = :donViID)
//              AND (:khoID IS NULL OR ctct.khoIdNo = :khoID)
//              AND (:fromDate IS NULL OR ctct.ngayPhatSinh >= :fromDate)
//              AND (:toDate IS NULL OR ctct.ngayPhatSinh < :toDate)
//              AND (:keyword IS NULL OR LOWER(ctct.tenSanPham) LIKE LOWER(CONCAT('%', :keyword, '%')))
//            ORDER BY ctct.ngayPhatSinh DESC
//            """)
//    Page<ChungTuKhoChiTiet> findByFilter(
//            @Param("comId") Integer comId,
//            @Param("donViID") UUID donViID,
//            @Param("loaiChungTu") String loaiChungTu,
//            @Param("khoID") String khoID,
//            @Param("keyword") String keyword,
//            @Param("fromDate") LocalDateTime fromDate,
//            @Param("toDate") LocalDateTime toDate,
//            @Param("noiBo") Boolean noiBo,
//            Pageable pageable
//    );
//
//    /**
//     * Lấy danh sách chi tiết chứng từ theo DonViID và danh sách SanPhamID
//     */
//    List<ChungTuKhoChiTiet> findByDonViIdAndSanPhamIdInAndIsDeletedFalse(UUID donViId, List<Long> itemIds);
//
//    /**
//     * Lấy danh sách ChungTuKhoChiTiet theo kho (KhoIDNo hoặc KhoIDCo)
//     */
//    @Query("""
//            SELECT ctct
//            FROM ChungTuKhoChiTiet ctct
//            WHERE ctct.comId = :comId
//              AND ctct.donViId = :donViId
//              AND ctct.sanPhamId = :sanPhamId
//              AND ctct.isDeleted = false
//              AND (:khoId IS NULL OR ctct.khoIdNo = :khoId OR ctct.khoIdCo = :khoId)
//            """)
//    List<ChungTuKhoChiTiet> getByWarehouse(
//            @Param("comId") Integer comId,
//            @Param("donViId") UUID donViId,
//            @Param("sanPhamId") Long sanPhamId,
//            @Param("khoId") String khoId
//    );
//
//    /**
//     * Lấy danh sách chi tiết chứng từ kho theo danh mục (Category) và các tiêu chí khác
//     * (tương đương GetbyCategory trong C#)
//     */
//    @Query("""
//            SELECT ctct
//            FROM ChungTuKhoChiTiet ctct
//            WHERE ctct.comId = :comId
//              AND ctct.loaiChungTu = :loaiChungTu
//              AND ctct.noiBo = :noiBo
//              AND ctct.isDeleted = false
//
//              AND (:donViID IS NULL OR ctct.donViId = :donViID)
//              AND (:itemCategoryIds IS NULL OR ctct.itemCategoryId IN :itemCategoryIds)
//              AND (:fromDate IS NULL OR ctct.ngayPhatSinh >= :fromDate)
//              AND (:toDate IS NULL OR ctct.ngayPhatSinh < :toDate)
//              AND (:keyword IS NULL OR LOWER(ctct.tenSanPham) LIKE LOWER(CONCAT('%', :keyword, '%')))
//              AND (:chiTieuIds IS NULL OR ctct.chiTieuId IN :chiTieuIds)
//            """)
//    List<ChungTuKhoChiTiet> getByCategory(
//            @Param("comId") Integer comId,
//            @Param("donViID") UUID donViID,
//            @Param("loaiChungTu") String loaiChungTu,
//            @Param("itemCategoryIds") List<Integer> itemCategoryIds,
//            @Param("keyword") String keyword,
//            @Param("fromDate") LocalDateTime fromDate,
//            @Param("toDate") LocalDateTime toDate,
//            @Param("noiBo") Boolean noiBo,
//            @Param("chiTieuIds") List<Integer> chiTieuIds
//    );
//
//    /**
//     * Lấy dữ liệu báo cáo thẻ kho (TheKho) - Join giữa ChungTu và ChungTuChiTiet
//     */
//    @Query(value = """
//            SELECT
//                ctct.ID as id,
//                ct.ID as chungTuID,
//                ct.SoChungTu as soChungTu,
//                ct.LoaiChungTu as loaiChungTu,
//                ct.KhoGiaoDichID as khoGiaoDichID,
//                ct.KhoNhapDieuChuyenID as khoNhapDieuChuyenID,
//                ct.MaNghiepVu as maNghiepVu,
//                ctct.SoLuong as soLuong,
//                ctct.DonGia as donGia,
//                ctct.TienChuaThue as tienChuaThue,
//                ctct.DoiTuongID as doiTuongID,
//                ctct.SanPhamID as sanPhamID,
//                ctct.MaSanPham as maSanPham,
//                ctct.TenSanPham as tenSanPham,
//                ctct.QuyCachGoi as quyCachGoi,
//                ctct.Wtp as wtp,
//                ctct.WtpTB as wtpTB,
//                ctct.Ak as ak,
//                ctct.Qkgr as qkgr,
//                ctct.Vk as vk,
//                ctct.Skch as skch,
//                ct.NoiDungPhatSinh as noiDung,
//                ct.NgayPhatSinh as ngayPhatSinh,
//                ct.TenDoiTac as tenDoiTac,
//                ct.MaDoiTac as maDoiTac,
//                ctct.DoiTuongID as doiTuongIDCT
//            FROM chungtu ct
//            INNER JOIN chungtuchitiet ctct ON ctct.ChungTuID = ct.ID
//            WHERE ctct.DonViID = :donViId
//              AND ct.IsDeleted = 0
//              AND (:khoId IS NULL OR ct.KhoGiaoDichID = :khoId OR ct.KhoNhapDieuChuyenID = :khoId)
//              AND (:doiTuongId IS NULL OR ctct.DoiTuongID = :doiTuongId)
//              AND (:sanPhamId <= 0 OR ctct.SanPhamID = :sanPhamId)
//              AND (:fromDate IS NULL OR ct.NgayPhatSinh >= :fromDate)
//              AND (:toDate IS NULL OR ct.NgayPhatSinh < :toDate)
//            """, nativeQuery = true)
//    List<ChiTietSanPhamData> getDataReportTheKho(
//            @Param("donViId") UUID donViId,
//            @Param("khoId") String khoId,
//            @Param("sanPhamId") Long sanPhamId,
//            @Param("fromDate") LocalDateTime fromDate,
//            @Param("toDate") LocalDateTime toDate,
//            @Param("doiTuongId") UUID doiTuongId
//    );
//
//    /**
//     * Lấy danh sách chi tiết chứng từ theo Lô sản phẩm (No hoặc Co)
//     */
//    List<ChungTuKhoChiTiet> findByComIdAndDonViIdAndLoSanPhamIdNoAndLoSanPhamIdCoAndIsDeletedFalse(
//            Integer comId,
//            UUID donViId,
//            Long loSanPhamIDNo,
//            Long loSanPhamIDCo
//    );
//
//    /**
//     * Tìm tất cả chi tiết thuộc chứng từ có ID = chungTuId
//     * VÀ id KHÔNG nằm trong danh sách keptIds (dùng để xóa những dòng bị user xóa)
//     */
//    List<ChungTuKhoChiTiet> findByChungTuIdAndIdNotIn(Long chungTuId, Collection<Long> ids);
//
//    @Query("""
//            SELECT ct
//            FROM ChungTuKhoChiTiet ct
//            WHERE ct.comId = :comId
//              AND ct.loaiChungTu = :loaiChungTu
//              AND ct.ngayPhatSinh >= :fromDate
//              AND ct.ngayPhatSinh < :toDate
//              AND ct.tongHopGiaoNoiBo = true
//              AND ct.trangThai >= :minTrangThai
//              AND ct.isDeleted = false
//              AND ct.trongNuoc = :trongNuoc
//
//              AND (:maNguonGoc IS NULL OR ct.maNguonGoc = :maNguonGoc)
//              AND (:donViID IS NULL OR ct.donViId = :donViID)
//              AND (:khoID IS NULL OR ct.khoIdCo = :khoID)
//            """)
//    List<ChungTuKhoChiTiet> listTongHopGiaoNoiBo(
//            @Param("comId") Integer comId,
//            @Param("donViID") UUID donViID,
//            @Param("khoID") String khoID,
//            @Param("loaiChungTu") String loaiChungTu,
//            @Param("fromDate") LocalDateTime fromDate,
//            @Param("toDate") LocalDateTime toDate,
//            @Param("minTrangThai") Integer minTrangThai,
//            @Param("maNguonGoc") String maNguonGoc,
//            @Param("trongNuoc") Boolean trongNuoc
//    );
//}