package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.HoaDonHoanTien;

public class DAO_HoaDonHoanTien {
	private Connection connection;

    public DAO_HoaDonHoanTien() {
        try {
			this.connection = ConnectDB.getConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    //Tạo mã
    public String generateMaHDHT(String loaiNhanVien) throws SQLException {
        // Kiểm tra loại nhân viên hợp lệ
        if (!loaiNhanVien.equals("LT") && !loaiNhanVien.equals("QL")) {
            throw new IllegalArgumentException("Loại nhân viên phải là 'LT' hoặc 'QL'");
        }
        
        String sql = "SELECT MAX(maHDHT) FROM HoaDonHoanTien WHERE maHDHT LIKE 'HDHT%'";
        String maxMaHDHT = null;
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                maxMaHDHT = rs.getString(1);
            }
        }
        
        int nextNumber = 1;
        if (maxMaHDHT != null && maxMaHDHT.length() >= 10) {
            try {
                String numberPart = maxMaHDHT.substring(4, 10);
                nextNumber = Integer.parseInt(numberPart) + 1;
            } catch (NumberFormatException e) {
                // Nếu có lỗi khi parse số, giữ nguyên nextNumber = 1
            }
        }
        
        return String.format("HDHT%06d%s", nextNumber, loaiNhanVien);
    }

    // Thêm hóa đơn hủy phòng mới
    public boolean themHoaDonHoanTien(HoaDonHoanTien hoaDon) throws SQLException {
        String sql = "INSERT INTO HoaDonHoanTien (maHDHT, nhanVien, ngayHuyPhong, tienHoanTra, phieuDatPhong) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, hoaDon.getMaHDHT());
            stmt.setString(2, hoaDon.getNhanVien().getMaNhanVien());
            stmt.setTimestamp(3, Timestamp.valueOf(hoaDon.getNgayHuyPhong()));
            stmt.setDouble(4, hoaDon.getTienHoanTra());
            stmt.setString(5, hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
            
            return stmt.executeUpdate() > 0;
        }
    }

    // Lấy hóa đơn hủy phòng theo mã
    public HoaDonHoanTien layHoaDonTheoMa(String maHDHT) throws SQLException {
        String sql = "SELECT * FROM HoaDonHoanTien WHERE maHDHT = ?";
        HoaDonHoanTien hoaDon = null;
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, maHDHT);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    hoaDon = new HoaDonHoanTien();
                    hoaDon.setMaHDHT(rs.getString("maHDHT"));
                    
                    // Lấy thông tin nhân viên từ DAO_NhanVien
                    DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
                    hoaDon.setNhanVien(nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")));
                    
                    hoaDon.setNgayHuyPhong(rs.getTimestamp("ngayHuyPhong").toLocalDateTime());
                    hoaDon.setTienHoanTra(rs.getFloat("tienHoanTra"));
                    
                    // Lấy thông tin phiếu đặt phòng từ DAO_PhieuDatPhong
                    DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
                    hoaDon.setPhieuDatPhong(phieuDatPhongDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")));
                }
            }
        }
        return hoaDon;
    }

    // Lấy tất cả hóa đơn hủy phòng
    public List<HoaDonHoanTien> layTatCaHoaDon() throws SQLException {
        String sql = "SELECT * FROM HoaDonHoanTien";
        List<HoaDonHoanTien> danhSachHoaDon = new ArrayList<>();
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
            DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
            
            while (rs.next()) {
                HoaDonHoanTien hoaDon = new HoaDonHoanTien();
                hoaDon.setMaHDHT(rs.getString("maHDHT"));
                hoaDon.setNhanVien(nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")));
                hoaDon.setNgayHuyPhong(rs.getTimestamp("ngayHuyPhong").toLocalDateTime());
                hoaDon.setTienHoanTra(rs.getFloat("tienHoanTra"));
                hoaDon.setPhieuDatPhong(phieuDatPhongDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")));
                
                danhSachHoaDon.add(hoaDon);
            }
        }
        return danhSachHoaDon;
    }

    // Cập nhật hóa đơn hủy phòng
    public boolean capNhatHoaDon(HoaDonHoanTien hoaDon) throws SQLException {
        String sql = "UPDATE HoaDonHoanTien SET nhanVien = ?, ngayHuyPhong = ?, tienHoanTra = ?, phieuDatPhong = ? WHERE maHDHT = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, hoaDon.getNhanVien().getMaNhanVien());
            stmt.setTimestamp(2, Timestamp.valueOf(hoaDon.getNgayHuyPhong()));
            stmt.setDouble(3, hoaDon.getTienHoanTra());
            stmt.setString(4, hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
            stmt.setString(5, hoaDon.getMaHDHT());
            
            return stmt.executeUpdate() > 0;
        }
    }

    // Xóa hóa đơn hủy phòng
    public boolean xoaHoaDon(String maHDHT) throws SQLException {
        String sql = "DELETE FROM HoaDonHoanTien WHERE maHDHT = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, maHDHT);
            return stmt.executeUpdate() > 0;
        }
    }

    // Kiểm tra tồn tại hóa đơn hủy phòng
    public boolean kiemTraTonTai(String maHDHT) throws SQLException {
        String sql = "SELECT COUNT(*) FROM HoaDonHoanTien WHERE maHDHT = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, maHDHT);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}
