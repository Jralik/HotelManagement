package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import connectDB.ConnectDB;
import entity.HoaDon;
import entity.KhachHang;
import entity.KhuyenMai;
import entity.NhanVien;
import entity.PhieuDatPhong;

public class DAO_HoaDon {
    private Connection connection;

    public DAO_HoaDon() {
        try {
            this.connection = ConnectDB.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Thêm hóa đơn mới
    public boolean themHoaDon(HoaDon hoaDon) throws SQLException {
        String sql = "INSERT INTO HoaDon (maHD, ngayLapHoaDon, thueVAT, thueDichVu, nhanVien, khachHang, phieuDatPhong, khuyenMai, thanhTien, trangThai) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        this.connection = ConnectDB.getConnection();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, hoaDon.getMaHD());
            stmt.setTimestamp(2, Timestamp.valueOf(hoaDon.getNgayLapHoaDon()));
            stmt.setDouble(3, hoaDon.getThueVAT());
            stmt.setDouble(4, hoaDon.getThueDichVu());
            stmt.setString(5, hoaDon.getNhanVien().getMaNhanVien());
            stmt.setString(6, hoaDon.getKhachHang().getMaKhachHang());
            stmt.setString(7, hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
            stmt.setString(8, hoaDon.getKhuyenMai() != null ? hoaDon.getKhuyenMai().getMaKhuyenMai() : null);
            stmt.setDouble(9, hoaDon.getThanhTien());
            stmt.setString(10, hoaDon.getTrangThai());
            
            return stmt.executeUpdate() > 0;
        }
    }

 // Lấy hóa đơn theo mã
    public HoaDon getHoaDonTheoMa(String maHD) throws SQLException {
        String sql = "SELECT * FROM HoaDon WHERE maHD = ?";
        HoaDon hoaDon = null;
        this.connection = ConnectDB.getConnection();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, maHD);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    hoaDon = new HoaDon();
                    hoaDon.setMaHD(rs.getString("maHD"));
                    hoaDon.setNgayLapHoaDon(rs.getTimestamp("ngayLapHoaDon").toLocalDateTime());
                    hoaDon.setThueVAT(rs.getDouble("thueVAT"));
                    hoaDon.setThueDichVu(rs.getDouble("thueDichVu"));
                    hoaDon.setTrangThai(rs.getString("trangThai"));
                    
                 // Lấy thông tin nhân viên
                    try {
                        DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
                        hoaDon.setNhanVien(nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")));
                    } catch (Exception e) {
                        System.out.println("=> Lỗi lấy nhân viên: " + e.getMessage());
                    }

                    // Lấy thông tin khách hàng
                    try {
                        DAO_KhachHang khachHangDAO = new DAO_KhachHang();
                        hoaDon.setKhachHang(khachHangDAO.getKhachHangTheoMaKhachHang(rs.getString("khachHang")));
                    } catch (Exception e) {
                        System.out.println("=> Lỗi lấy khách hàng: " + e.getMessage());
                    }

                    // Lấy thông tin phiếu đặt phòng
                    try {
                        DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
                        hoaDon.setPhieuDatPhong(phieuDatPhongDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")));
                    } catch (Exception e) {
                        System.out.println("=> Lỗi lấy phiếu đặt phòng: " + e.getMessage());
                    }

                    // Lấy khuyến mãi
                    try {
                        String maKhuyenMai = rs.getString("khuyenMai");
                        if (maKhuyenMai != null) {
                            DAO_KhuyenMai khuyenMaiDAO = new DAO_KhuyenMai();
                            hoaDon.setKhuyenMai(khuyenMaiDAO.timKhuyenMaiTheoMa(maKhuyenMai));
                        }
                    } catch (Exception e) {
                        System.out.println("=> Lỗi lấy khuyến mãi: " + e.getMessage());
                    }
                }
            }
        }
        return hoaDon;
    }
    
    // Lấy hóa đơn theo mã
    public HoaDon getHoaDonTheoMaPhieuDatPhong(String maPhieuDatPhong) throws SQLException {
        String sql = "SELECT * FROM HoaDon WHERE phieuDatPhong = ?";
        HoaDon hoaDon = null;
        this.connection = ConnectDB.getConnection();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, maPhieuDatPhong);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    hoaDon = new HoaDon();
                    hoaDon.setMaHD(rs.getString("maHD"));
                    hoaDon.setNgayLapHoaDon(rs.getTimestamp("ngayLapHoaDon").toLocalDateTime());
                    hoaDon.setThueVAT(rs.getDouble("thueVAT"));
                    hoaDon.setThueDichVu(rs.getDouble("thueDichVu"));
                    hoaDon.setTrangThai(rs.getString("trangThai"));
                    
                    // Lấy thông tin nhân viên
                    DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
                    hoaDon.setNhanVien(nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")));
                    
                    // Lấy thông tin khách hàng
                    DAO_KhachHang khachHangDAO = new DAO_KhachHang();
                    hoaDon.setKhachHang(khachHangDAO.getKhachHangTheoMaKhachHang(rs.getString("khachHang")));
                    
                    // Lấy thông tin phiếu đặt phòng
                    DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
                    hoaDon.setPhieuDatPhong(phieuDatPhongDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")));
                   
                    // Lấy thông tin khuyến mãi (nếu có)
                    String maKhuyenMai = rs.getString("khuyenMai");
                    if (maKhuyenMai != null) {
                        DAO_KhuyenMai khuyenMaiDAO = new DAO_KhuyenMai();
                        hoaDon.setKhuyenMai(khuyenMaiDAO.timKhuyenMaiTheoMa(maKhuyenMai));
                    }
                }
            }
        }
        return hoaDon;
    }


    // Lấy tất cả hóa đơn
    public List<HoaDon> getTatCaHoaDon() throws SQLException {
        String sql = "SELECT * FROM HoaDon";
        List<HoaDon> danhSachHoaDon = new ArrayList<>();
        this.connection = ConnectDB.getConnection();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
            DAO_KhachHang khachHangDAO = new DAO_KhachHang();
            DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
            DAO_KhuyenMai khuyenMaiDAO = new DAO_KhuyenMai();
            
            while (rs.next()) {
                HoaDon hoaDon = new HoaDon();
                hoaDon.setMaHD(rs.getString("maHD"));
                hoaDon.setNgayLapHoaDon(rs.getTimestamp("ngayLapHoaDon").toLocalDateTime());
                hoaDon.setThueVAT(rs.getDouble("thueVAT"));
                hoaDon.setThueDichVu(rs.getDouble("thueDichVu"));
                hoaDon.setTrangThai(rs.getString("trangThai"));
                hoaDon.setNhanVien(nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")));
                hoaDon.setKhachHang(khachHangDAO.getKhachHangTheoMaKhachHang(rs.getString("khachHang")));
                hoaDon.setPhieuDatPhong(phieuDatPhongDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")));
                
                String maKhuyenMai = rs.getString("khuyenMai");
                if (maKhuyenMai != null) {
                    hoaDon.setKhuyenMai(khuyenMaiDAO.timKhuyenMaiTheoMa(maKhuyenMai));
                }
                
                danhSachHoaDon.add(hoaDon);
            }
        }
        return danhSachHoaDon;
    }

    
    
    // Cập nhật hóa đơn
    public boolean capNhatHoaDon(HoaDon hoaDon) throws SQLException {
        String sql = "UPDATE HoaDon SET ngayLapHoaDon = ?, thueVAT = ?, thueDichVu = ?, nhanVien = ?, "
                   + "khachHang = ?, phieuDatPhong = ?, khuyenMai = ?, thanhTien = ?, trangThai = ? "
                   + "WHERE maHD = ?";
        if (connection == null || connection.isClosed()) {
            connection = ConnectDB.getConnection();
        }
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(hoaDon.getNgayLapHoaDon()));
            stmt.setDouble(2, hoaDon.getThueVAT());
            stmt.setDouble(3, hoaDon.getThueDichVu());
            stmt.setString(4, hoaDon.getNhanVien().getMaNhanVien());
            stmt.setString(5, hoaDon.getKhachHang().getMaKhachHang());
            stmt.setString(6, hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
            stmt.setString(7, hoaDon.getKhuyenMai() != null ? hoaDon.getKhuyenMai().getMaKhuyenMai() : null);
            stmt.setDouble(8, hoaDon.getThanhTien());
            stmt.setString(9, hoaDon.getTrangThai());
            stmt.setString(10, hoaDon.getMaHD());
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    // Add a method to close the connection when done
    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }


    // Xóa hóa đơn
    public boolean xoaHoaDon(String maHD) throws SQLException {
        String sql = "DELETE FROM HoaDon WHERE maHD = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, maHD);
            return stmt.executeUpdate() > 0;
        }
    }

    // Kiểm tra tồn tại hóa đơn
    public boolean kiemTraTonTai(String maHD) throws SQLException {
        String sql = "SELECT COUNT(*) FROM HoaDon WHERE maHD = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, maHD);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    // Tạo mã hóa đơn tự động (HD + năm + tháng + 4 số)
    public String generateMaHD(NhanVien nhanVien) throws SQLException {
        LocalDate today = LocalDate.now();
        
        // 1. HD + 2 số cuối năm
        String yearPart = String.format("%02d", today.getYear() % 100);
        
        // 2. Thứ tự ngày trong năm (3 số)
        String dayOfYear = String.format("%03d", today.getDayOfYear());
        
        // 3. 4 ký tự cuối mã nhân viên
        String maNV = nhanVien.getMaNhanVien();
        String nvPart = maNV.length() > 4 ? 
                       maNV.substring(maNV.length() - 4) : 
                       String.format("%4s", maNV).replace(' ', '0');
        
        // Tạo prefix: HD + năm + ngày trong năm + mã NV
        String prefix = "HD" + yearPart + dayOfYear + nvPart;
        
        // Tìm số thứ tự tiếp theo
        String sql = "SELECT MAX(maHD) FROM HoaDon WHERE maHD LIKE ?";
        String maxMaHD = null;
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, prefix + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    maxMaHD = rs.getString(1);
                }
            }
        }
        
        int nextNumber = 1;
        if (maxMaHD != null && maxMaHD.length() > prefix.length()) {
            try {
                String numberPart = maxMaHD.substring(prefix.length());
                nextNumber = Integer.parseInt(numberPart) + 1;
            } catch (NumberFormatException e) {
                // Nếu có lỗi khi parse số, giữ nguyên nextNumber = 1
            }
        }
        
        return prefix + String.format("%03d", nextNumber);
    }
    public double tinhTienHoaDonTheoNgay(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
        String sql = "Select * From HoaDon hd JOIN PhieuDatPhong pdp "
                + "ON pdp.maPhieuDatPhong = hd.phieuDatPhong "
                + "Where hd.trangThai = '1' AND hd.ngayLapHoaDon BETWEEN ? AND ?";
        HoaDon hoaDon = null;
        double DoanhThu = 0;
        this.connection = ConnectDB.getConnection();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
        	stmt.setTimestamp(1, Timestamp.valueOf(from));
            stmt.setTimestamp(2, Timestamp.valueOf(to));
            
            try (ResultSet rs = stmt.executeQuery()) {
            	 while (rs.next()) {
                    hoaDon = new HoaDon();
                    hoaDon.setMaHD(rs.getString("maHD"));
                    hoaDon.setNgayLapHoaDon(rs.getTimestamp("ngayLapHoaDon").toLocalDateTime());
                    hoaDon.setThueVAT(rs.getDouble("thueVAT"));
                    hoaDon.setThueDichVu(rs.getDouble("thueDichVu"));
                    hoaDon.setTrangThai(rs.getString("trangThai"));
                    
                    // Lấy thông tin nhân viên
                    DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
                    hoaDon.setNhanVien(nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")));
                    
                    // Lấy thông tin khách hàng
                    DAO_KhachHang khachHangDAO = new DAO_KhachHang();
                    hoaDon.setKhachHang(khachHangDAO.getKhachHangTheoMaKhachHang(rs.getString("khachHang")));
                    
                    // Lấy thông tin phiếu đặt phòng
                    DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
                    hoaDon.setPhieuDatPhong(phieuDatPhongDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")));
                   
                    // Lấy thông tin khuyến mãi (nếu có)
                    String maKhuyenMai = rs.getString("khuyenMai");
                    if (maKhuyenMai != null) {
                        DAO_KhuyenMai khuyenMaiDAO = new DAO_KhuyenMai();
                        hoaDon.setKhuyenMai(khuyenMaiDAO.timKhuyenMaiTheoMa(maKhuyenMai));
                    }
                    DoanhThu += hoaDon.getThanhTien();
                }
            }
        }
        return DoanhThu;
    }
    // Lấy hóa đơn theo khoảng thời gian
    public List<HoaDon> layHoaDonTheoThoiGian(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
        String sql = "SELECT * FROM HoaDon WHERE ngayLapHoaDon BETWEEN ? AND ?";
        List<HoaDon> danhSachHoaDon = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(from));
            stmt.setTimestamp(2, Timestamp.valueOf(to));
            
            try (ResultSet rs = stmt.executeQuery()) {
                DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
                DAO_KhachHang khachHangDAO = new DAO_KhachHang();
                DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
                DAO_KhuyenMai khuyenMaiDAO = new DAO_KhuyenMai();
                
                while (rs.next()) {
                    HoaDon hoaDon = new HoaDon();
                    hoaDon.setMaHD(rs.getString("maHD"));
                    hoaDon.setNgayLapHoaDon(rs.getTimestamp("ngayLapHoaDon").toLocalDateTime());
                    hoaDon.setThueVAT(rs.getDouble("thueVAT"));
                    hoaDon.setThueDichVu(rs.getDouble("thueDichVu"));
                    hoaDon.setThanhTien(rs.getDouble("thanhTien"));
                    hoaDon.setTrangThai(rs.getString("trangThai"));
                    
                    hoaDon.setNhanVien(nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")));
                    hoaDon.setKhachHang(khachHangDAO.getKhachHangTheoMaKhachHang(rs.getString("khachHang")));
                    hoaDon.setPhieuDatPhong(phieuDatPhongDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")));
                    
                    String maKhuyenMai = rs.getString("khuyenMai");
                    if (maKhuyenMai != null) {
                        hoaDon.setKhuyenMai(khuyenMaiDAO.timKhuyenMaiTheoMa(maKhuyenMai));
                    }
                    
                    danhSachHoaDon.add(hoaDon);
                }
            }
        }
        return danhSachHoaDon;
    }

    // Lấy doanh thu phòng
    public double tinhDoanhThuPhong(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
        String sql = """
            SELECT 
                DATEDIFF(DAY, ctpdp.ngayDen, ctpdp.ngayDi) AS soNgayO,
                lp.giaPhong,
                km.giamGia
            FROM HoaDon hd
            JOIN PhieuDatPhong pdp ON hd.phieuDatPhong = pdp.maPhieuDatPhong
            JOIN ChiTietPhieuDatPhong ctpdp ON pdp.maPhieuDatPhong = ctpdp.phieuDatPhong
            JOIN Phong p ON ctpdp.phong = p.maPhong
            JOIN LoaiPhong lp ON p.loaiPhong = lp.maLoaiPhong
            LEFT JOIN KhuyenMai km ON hd.khuyenMai = km.maKhuyenMai
            WHERE hd.trangThai = '1' AND hd.ngayLapHoaDon BETWEEN ? AND ?
                AND ctpdp.ngayDen IS NOT NULL AND ctpdp.ngayDi IS NOT NULL
                AND DATEDIFF(DAY, ctpdp.ngayDen, ctpdp.ngayDi) > 0
            """;

        double doanhThuPhong = 0;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(from));
            stmt.setTimestamp(2, Timestamp.valueOf(to));

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int soNgayO = rs.getInt("soNgayO");
                    double giaPhong = rs.getDouble("giaPhong");
                    double giamGia = rs.getDouble("giamGia"); // null sẽ là 0.0 do rs.getDouble default

                    double tienPhong = soNgayO * giaPhong;
                    double thanhTien = tienPhong * (1 - giamGia / 100.0);
                    doanhThuPhong += thanhTien;
                }
            }
        }

        return doanhThuPhong;
    }

    
    public double tinhDoanhThuDichVu(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
    	// 2. Tính tiền dịch vụ (không áp dụng khuyến mãi)
    	double doanhThu = 0;
        // 2. Tính tiền dịch vụ đơn lẻ có áp dụng khuyến mãi
        String sqlTienDichVu = """
            SELECT dv.giaDichVu, ctdv.soLuong, ISNULL(km.giamGia, 0) AS giamGia
            FROM HoaDon hd
            JOIN PhieuDatPhong pdp ON hd.phieuDatPhong = pdp.maPhieuDatPhong
            JOIN ChiTietDichVu ctdv ON pdp.maPhieuDatPhong = ctdv.phieuDatPhong
            JOIN DichVu dv ON ctdv.dichVu = dv.maDichVu
            LEFT JOIN KhuyenMai km ON hd.khuyenMai = km.maKhuyenMai
            WHERE hd.trangThai = '1' AND hd.ngayLapHoaDon BETWEEN ? AND ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sqlTienDichVu)) {
            stmt.setTimestamp(1, Timestamp.valueOf(from));
            stmt.setTimestamp(2, Timestamp.valueOf(to));

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    double giaDichVu = rs.getDouble("giaDichVu");
                    int soLuong = rs.getInt("soLuong");
                    double giamGia = rs.getDouble("giamGia");

                    double tienDichVu = giaDichVu * soLuong;
                    doanhThu += tienDichVu * (1 - giamGia / 100.0);
                }
            }
        }
        
        return doanhThu;
    
    }
    
    public double tinhDoanhThuCombo(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
    	double doanhThu = 0;
    	String sqlTienCombo = """
    	        SELECT cb.giaTien, ctc.soLuong, ISNULL(km.giamGia, 0) AS giamGia
    	        FROM HoaDon hd
    	        JOIN PhieuDatPhong pdp ON hd.phieuDatPhong = pdp.maPhieuDatPhong
    	        JOIN ChiTietComBo ctc ON pdp.maPhieuDatPhong = ctc.phieuDatPhong
    	        JOIN ComBoDichVu cb ON ctc.ComBoDichVu = cb.maCombo
    	        LEFT JOIN KhuyenMai km ON hd.khuyenMai = km.maKhuyenMai
    	        WHERE hd.trangThai = '1' AND hd.ngayLapHoaDon BETWEEN ? AND ?
    	    """;

    	    try (PreparedStatement stmt = connection.prepareStatement(sqlTienCombo)) {
    	        stmt.setTimestamp(1, Timestamp.valueOf(from));
    	        stmt.setTimestamp(2, Timestamp.valueOf(to));

    	        try (ResultSet rs = stmt.executeQuery()) {
    	            while (rs.next()) {
    	                double giaCombo = rs.getDouble("giaTien");
    	                int soLuong = rs.getInt("soLuong");
    	                double giamGia = rs.getDouble("giamGia");

    	                double tienCombo = giaCombo * soLuong;
    	                doanhThu += tienCombo * (1 - giamGia / 100.0);
    	            }
    	        }
    	    }

    	    return doanhThu;
    	}
    
    public double tinhTongPhuThu(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
        double tongPhuThu = 0.0;

        String sql = """
            SELECT pt.tienPhuThu
            FROM PhuThu pt
            JOIN HoaDon hd ON pt.hoaDon = hd.maHD
            WHERE hd.trangThai = '1' AND hd.ngayLapHoaDon BETWEEN ? AND ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(from));
            stmt.setTimestamp(2, Timestamp.valueOf(to));

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    tongPhuThu += rs.getDouble("tienPhuThu");
                }
            }
        }

        return tongPhuThu;
    }
    
    // Tính tổng doanh thu theo khoảng thời gian
    public double tinhTongDoanhThu(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
        String sql = "SELECT SUM(thanhTien) FROM HoaDon WHERE ngayLapHoaDon BETWEEN ? AND ? AND trangThai = '1'";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(from));
            stmt.setTimestamp(2, Timestamp.valueOf(to));
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        }
        return 0;
    }
    
    public Map<String, Integer> tinhSoLuongDichVu(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
        String sql = """
        SELECT dv.tenDichVu, SUM(ctdv.soLuong) AS tongSoLuong
        FROM ChiTietDichVu ctdv
        JOIN ChiTietPhieuDatPhong ctpdp ON ctdv.phieuDatPhong = ctpdp.phieuDatPhong AND ctdv.phong = ctpdp.phong
        JOIN PhieuDatPhong pdp ON pdp.maPhieuDatPhong = ctpdp.phieuDatPhong
        JOIN HoaDon hd ON hd.phieuDatPhong = pdp.maPhieuDatPhong
        JOIN DichVu dv ON dv.maDichVu = ctdv.dichVu
        WHERE hd.trangThai = 1 AND hd.ngayLapHoaDon BETWEEN ? AND ?
        GROUP BY dv.tenDichVu
        """;

        Map<String, Integer> result = new LinkedHashMap<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(from));
            stmt.setTimestamp(2, Timestamp.valueOf(to));
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String tenDichVu = rs.getString("tenDichVu");
                int tongSoLuong = rs.getInt("tongSoLuong");
                result.put(tenDichVu, tongSoLuong);
            }
        }
        return result;
    }
    public Map<String, Integer> tinhSoLanDungPhong(java.time.LocalDateTime from, java.time.LocalDateTime to) throws SQLException {
        String sql = "SELECT phong, COUNT(*) AS soLanDung " +
                     "FROM ChiTietPhieuDatPhong " +
                     "WHERE (ngayDen <= ? AND ngayDi >= ?) " +
                     "GROUP BY phong ";

        Map<String, Integer> soLanDungPhong = new LinkedHashMap<>(); // dùng LinkedHashMap để giữ thứ tự

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(to));    // ngayDen <= to
            stmt.setTimestamp(2, Timestamp.valueOf(from));  // ngayDi >= from

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String maPhong = rs.getString("phong");
                    int count = rs.getInt("soLanDung");
                    soLanDungPhong.put(maPhong, count);
                }
            }
        }
        return soLanDungPhong;
    }
}