package dao;

import entity.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import connectDB.ConnectDB;

public class DAO_PhieuDatPhong {
	
	public String generateMaPhieuDatPhong(int soChiTietPhieuDatPhong, String loaiPhong) throws SQLException {
	    Connection con = ConnectDB.getConnection();
	    String prefix;
	    
	    // Xác định 2 ký tự đầu tiên của mã
	    if (soChiTietPhieuDatPhong > 1) {
	        prefix = "PD";
	    } else {
	        // Lấy 2 ký tự đầu của loại phòng, nếu loại phòng ngắn hơn 2 ký tự thì thêm số 0
	        if (loaiPhong == null || loaiPhong.isEmpty()) {
	            prefix = "PH"; // Giá trị mặc định nếu loaiPhong không hợp lệ
	        } else {
	            prefix = loaiPhong.substring(0, Math.min(loaiPhong.length(), 2)).toUpperCase();
	            if (prefix.length() < 2) {
	                prefix += "0"; // Bổ sung nếu loaiPhong chỉ có 1 ký tự
	            }
	        }
	    }
	    
	    // Tìm mã lớn nhất hiện có trong database với prefix tương ứng
	    String sql = "SELECT MAX(maPhieuDatPhong) FROM PhieuDatPhong WHERE maPhieuDatPhong LIKE ?";
	    try (PreparedStatement stmt = con.prepareStatement(sql)) {
	        stmt.setString(1, prefix + "%");
	        ResultSet rs = stmt.executeQuery();
	        
	        int maxNumber = 0;
	        if (rs.next()) {
	            String maxMa = rs.getString(1);
	            if (maxMa != null && maxMa.startsWith(prefix)) {
	                String numberStr = maxMa.substring(2);
	                try {
	                    maxNumber = Integer.parseInt(numberStr);
	                } catch (NumberFormatException e) {
	                    maxNumber = 0; // Nếu có lỗi khi parse số
	                }
	            }
	        }
	        
	        // Tăng số lên 1 và format thành 6 chữ số
	        int newNumber = maxNumber + 1;
	        String numberStr = String.format("%06d", newNumber);
	        
	        return prefix + numberStr;
	    }
	}
	
    public boolean themPhieuDatPhong(String maPhieuDatPhong, String maNhanVien, String maKhachHang, LocalDateTime ngayDat, String trangThai, int soNguoiLon, int soTreEm) throws SQLException {
        Connection con = ConnectDB.getConnection();
        String sql = "INSERT INTO PhieuDatPhong (maPhieuDatPhong, nhanVien, khachHang, ngayDat, trangThai, soNguoiLon, soTreEm) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, maPhieuDatPhong);
            stmt.setString(2, maNhanVien);
            stmt.setString(3, maKhachHang);
            stmt.setTimestamp(4, Timestamp.valueOf(ngayDat));
            stmt.setString(5, trangThai);
            stmt.setInt(6, soNguoiLon);
            stmt.setInt(7, soTreEm);
            
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean capNhatPhieuDatPhong(PhieuDatPhong phieu) throws SQLException {
        Connection con = ConnectDB.getConnection();
        String sql = "UPDATE PhieuDatPhong SET nhanVien=?, khachHang=?, ngayDat=?, " +
                     "trangThai=?, soNguoiLon=?, soTreEm=? WHERE maPhieuDatPhong=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, phieu.getNhanVien().getMaNhanVien());
            stmt.setString(2, phieu.getKhachHang().getMaKhachHang());
            stmt.setTimestamp(3, Timestamp.valueOf(phieu.getNgayDat()));
            stmt.setString(4, phieu.getTrangThai());
            stmt.setInt(5, phieu.getSoNguoiLon());
            stmt.setInt(6, phieu.getSoTreEm());
            stmt.setString(7, phieu.getMaPhieuDatPhong());
            
            return stmt.executeUpdate() > 0;
        } 
    }

    public boolean xoaPhieuDatPhong(String maPhieu) throws SQLException {
        Connection con = ConnectDB.getConnection();
        String sql = "DELETE FROM PhieuDatPhong WHERE maPhieuDatPhong=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, maPhieu);
            return stmt.executeUpdate() > 0;
        }
    }

    public PhieuDatPhong timPhieuDatPhongTheoMa(String maPhieu) throws SQLException {
        Connection con = ConnectDB.getConnection();
        String sql = "SELECT * FROM PhieuDatPhong WHERE maPhieuDatPhong=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, maPhieu);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
                    DAO_KhachHang khachHangDAO = new DAO_KhachHang();
                    
                    return new PhieuDatPhong(
                        rs.getString("maPhieuDatPhong"),
                        nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")),
                        khachHangDAO.getKhachHangTheoMaKhachHang(rs.getString("khachHang")),
                        rs.getTimestamp("ngayDat").toLocalDateTime(),
                        rs.getString("trangThai"),
                        rs.getInt("soNguoiLon"),
                        rs.getInt("soTreEm")
                    );
                }
            }
        }
        return null;
    }

    public List<PhieuDatPhong> getTatCaPhieuDatPhong() throws SQLException {
        Connection con = ConnectDB.getConnection();
        List<PhieuDatPhong> dsPhieu = new ArrayList<>();
        String sql = "SELECT * FROM PhieuDatPhong ORDER BY ngayDat DESC";
        
        // DAO để lấy chi tiết phiếu đặt phòng
        DAO_ChiTietPhieuDatPhong chiTietDAO = new DAO_ChiTietPhieuDatPhong();
        
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
            DAO_KhachHang khachHangDAO = new DAO_KhachHang();
            
            while (rs.next()) {
                dsPhieu.add(new PhieuDatPhong(
                    rs.getString("maPhieuDatPhong"),
                    nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")),
                    khachHangDAO.getKhachHangTheoMaKhachHang(rs.getString("khachHang")),
                    rs.getTimestamp("ngayDat").toLocalDateTime(),
                    rs.getString("trangThai"),
                    rs.getInt("soNguoiLon"),
                    rs.getInt("soTreEm")
                ));
            }
        }
        
        // Sắp xếp danh sách phiếu dựa trên ngày đến giảm dần trong chi tiết
        dsPhieu.sort((p1, p2) -> {
            try {
                LocalDateTime ngayDen1 = chiTietDAO.getChiTietTheoPhieuDatPhong(p1.getMaPhieuDatPhong())
                    .stream()
                    .map(ChiTietPhieuDatPhong::getNgayDen)
                    .min(LocalDateTime::compareTo)
                    .orElse(LocalDateTime.MAX);
                
                LocalDateTime ngayDen2 = chiTietDAO.getChiTietTheoPhieuDatPhong(p2.getMaPhieuDatPhong())
                    .stream()
                    .map(ChiTietPhieuDatPhong::getNgayDen)
                    .min(LocalDateTime::compareTo)
                    .orElse(LocalDateTime.MAX);
                
                return ngayDen2.compareTo(ngayDen1); // Đảo ngược thứ tự so sánh
            } catch (SQLException e) {
                throw new RuntimeException("Lỗi khi sắp xếp phiếu đặt phòng", e);
            }
        });
        
        return dsPhieu;
    }

    public List<PhieuDatPhong> timPhieuDatPhongTheoTrangThai(String trangThai) throws SQLException {
        Connection con = ConnectDB.getConnection();
        List<PhieuDatPhong> dsPhieu = new ArrayList<>();
        String sql = "SELECT * FROM PhieuDatPhong WHERE trangThai=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, trangThai);
            try (ResultSet rs = stmt.executeQuery()) {
                DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
                DAO_KhachHang khachHangDAO = new DAO_KhachHang();
                
                while (rs.next()) {
                    dsPhieu.add(new PhieuDatPhong(
                        rs.getString("maPhieuDatPhong"),
                        nhanVienDAO.getNhanVienTheoMa(rs.getString("nhanVien")),
                        khachHangDAO.getKhachHangTheoMaKhachHang(rs.getString("khachHang")),
                        rs.getTimestamp("ngayDat").toLocalDateTime(),
                        rs.getString("trangThai"),
                        rs.getInt("soNguoiLon"),
                        rs.getInt("soTreEm")
                    ));
                }
            }
        }
        return dsPhieu;
    }
    public static List<Object[]> getDanhSachPhongDaDat() throws SQLException {
        Connection con = ConnectDB.getConnection();
        List<Object[]> dsPhong = new ArrayList<>();
        String sql = """
            SELECT 
                p.maPhong, 
                p.tenPhong, 
                lp.tenLoaiPhong, 
                (pdp.soNguoiLon + pdp.soTreEm) AS soNguoi,
                ct.ngayDen,
                ct.ngayDi,
                pdp.maPhieuDatPhong
            FROM Phong p
            JOIN ChiTietPhieuDatPhong ct ON p.maPhong = ct.phong
            JOIN PhieuDatPhong pdp ON ct.phieuDatPhong = pdp.maPhieuDatPhong
            JOIN LoaiPhong lp ON p.loaiPhong = lp.maLoaiPhong
            WHERE pdp.trangThai IN (0, 1)
        """;

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Object[] row = new Object[]{
                    rs.getString("maPhong"),
                    rs.getString("maPhieuDatPhong"),
                    rs.getString("tenPhong"),
                    rs.getString("tenLoaiPhong"),
                    rs.getInt("soNguoi"),
                    rs.getDate("ngayDen"),
                    rs.getDate("ngayDi")
                };
                dsPhong.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return dsPhong;
    }


}