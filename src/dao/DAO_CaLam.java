package dao;

import entity.CaLam;
import entity.NhanVien;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import connectDB.ConnectDB;

public class DAO_CaLam {
    
	public String generateMaCaLam() throws SQLException {
	    String sql = "SELECT MAX(maCaLam) FROM CaLam";
	    try (Connection con = ConnectDB.getConnection();
	         Statement stm = con.createStatement();
	         ResultSet rs = stm.executeQuery(sql)) {

	        String maxMa = null;
	        if (rs.next()) {
	            maxMa = rs.getString(1); // Lấy giá trị max từ database
	        }

	        // Xử lý trường hợp không có dữ liệu hoặc chuỗi không hợp lệ
	        if (maxMa == null || maxMa.isEmpty() || maxMa.length() < 2) {
	            return "CL000001";
	        }

	        // Kiểm tra định dạng "CLxxxxxx"
	        String prefix = maxMa.substring(0, 2);
	        String numberPart = maxMa.substring(2);

	        if (!prefix.equals("CL") || !numberPart.matches("\\d+")) {
	            // Nếu định dạng sai, trả về mặc định
	            return "CL000001";
	        }

	        try {
	            int number = Integer.parseInt(numberPart);
	            return String.format("CL%06d", number + 1); // Tăng số và định dạng lại
	        } catch (NumberFormatException e) {
	            // Xử lý nếu không parse được số (dù đã check regex)
	            return "CL000001";
	        }
	    }
	}

    public boolean themCaLam(CaLam ca) throws SQLException {
        if (getCaLamDangHoatDong() != null && ca.getTrangThai().equals(CaLam.DANG_HOAT_DONG)) {
            throw new IllegalStateException("Đang có ca làm việc đang mở!");
        }

        String sql = "INSERT INTO CaLam VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, ca.getMaCaLam());
            ps.setString(2, ca.getNhanVien().getMaNhanVien());
            ps.setString(3, ca.getTrangThai());
            ps.setDouble(4, ca.getTienQuy());
            ps.setTimestamp(5, Timestamp.valueOf(ca.getThoiGianMo()));
            ps.setTimestamp(6, ca.getThoiGianKet() != null ? Timestamp.valueOf(ca.getThoiGianKet()) : null);

            return ps.executeUpdate() > 0;
        }
    }

    public CaLam getCaLamDangHoatDong() throws SQLException {
        String sql = "SELECT * FROM CaLam WHERE trangThai = ?";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, CaLam.DANG_HOAT_DONG);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new CaLam(
                        rs.getString("maCaLam"),
                        new NhanVien(rs.getString("maNhanVien")),
                        rs.getString("trangThai"),
                        rs.getDouble("tienQuy"),
                        rs.getTimestamp("thoiGianMo").toLocalDateTime(),
                        rs.getTimestamp("thoiGianKet") != null ? 
                            rs.getTimestamp("thoiGianKet").toLocalDateTime() : null
                    );
                }
            }
            return null;
        }
    }

    public List<CaLam> getAllCaLam() throws SQLException {
        List<CaLam> ds = new ArrayList<>();
        String sql = "SELECT * FROM CaLam";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                ds.add(new CaLam(
                    rs.getString("maCaLam"),
                    new NhanVien(rs.getString("maNhanVien")),
                    rs.getString("trangThai"),
                    rs.getDouble("tienQuy"),
                    rs.getTimestamp("thoiGianMo").toLocalDateTime(),
                    rs.getTimestamp("thoiGianKet") != null ? 
                        rs.getTimestamp("thoiGianKet").toLocalDateTime() : null
                ));
            }
        }
        return ds;
    }
    
    // Lấy danh sách ca làm theo nhân viên và khoảng ngày (dùng java.util.Date)
    public ArrayList<CaLam> getCaLamTheoNhanVienVaKhoangNgay(String maNhanVien, java.util.Date tuNgay, java.util.Date denNgay) {
        ArrayList<CaLam> danhSachCaLam = new ArrayList<>();
        String sql = "SELECT c.*, n.tenNhanVien FROM CaLam c " +
                     "JOIN NhanVien n ON c.maNhanVien = n.maNhanVien " +
                     "WHERE c.maNhanVien = ? AND c.thoiGianMo BETWEEN ? AND ? " +
                     "ORDER BY c.thoiGianMo DESC";

        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maNhanVien);
            ps.setTimestamp(2, new Timestamp(tuNgay.getTime()));
            ps.setTimestamp(3, new Timestamp(denNgay.getTime()));

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                NhanVien nv = new NhanVien(rs.getString("maNhanVien"));
                nv.setTenNhanVien(rs.getString("tenNhanVien"));

                CaLam caLam = new CaLam(
                    rs.getString("maCaLam"),
                    nv,
                    rs.getString("trangThai"),
                    rs.getDouble("tienQuy"),
                    rs.getTimestamp("thoiGianMo").toLocalDateTime(),
                    rs.getTimestamp("thoiGianKet") != null ? rs.getTimestamp("thoiGianKet").toLocalDateTime() : null
                );
                danhSachCaLam.add(caLam);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return danhSachCaLam;
    }
    
    // Trong DAO_CaLam.java
    public boolean capNhatCaLam(CaLam caLam) {
        String sql = "UPDATE CaLam SET trangThai=?, tienQuy=?, thoiGianKet=? WHERE maCaLam=?";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, caLam.getTrangThai());
            ps.setDouble(2, caLam.getTienQuy());
            ps.setTimestamp(3, Timestamp.valueOf(caLam.getThoiGianKet()));
            ps.setString(4, caLam.getMaCaLam());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    // Get all shifts
    public List<CaLam> getTatCaCaLam() {
        List<CaLam> dsCaLam = new ArrayList<>();
        String sql = "SELECT c.*, n.tenNhanVien FROM CaLam c JOIN NhanVien n ON c.maNhanVien = n.maNhanVien";
        
        try (Connection con = ConnectDB.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             
            while (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setMaNhanVien(rs.getString("maNhanVien"));
                nv.setTenNhanVien(rs.getString("tenNhanVien"));
                
                CaLam ca = new CaLam();
                ca.setMaCaLam(rs.getString("maCaLam"));
                ca.setNhanVien(nv);
                ca.setThoiGianMo(rs.getTimestamp("thoiGianMo").toLocalDateTime());
                ca.setTrangThai(rs.getString("trangThai"));
                ca.setTienQuy(rs.getDouble("tienQuy"));
                ca.setThoiGianKet(rs.getTimestamp("thoiGianKet") != null ? rs.getTimestamp("thoiGianKet").toLocalDateTime() : null);
                
                dsCaLam.add(ca);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(); // Log or handle the exception appropriately
        }
        return dsCaLam;
    }
    
    
    public ArrayList<CaLam> getCaLamTheoKhoangThoiGian(java.util.Date tuNgay, java.util.Date denNgay) {
        ArrayList<CaLam> danhSachCaLam = new ArrayList<>();
        String sql = "SELECT c.*, n.tenNhanVien FROM CaLam c " +
                     "JOIN NhanVien n ON c.maNhanVien = n.maNhanVien " +
                     "WHERE c.thoiGianMo BETWEEN ? AND ? " +
                     "ORDER BY c.thoiGianMo DESC";

        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Xử lý chuyển đổi ngày bắt đầu (00:00:00.000)
            Timestamp startTime = new Timestamp(tuNgay.getTime());

            // Xử lý chuyển đổi ngày kết thúc (23:59:59.999)
            Calendar cal = Calendar.getInstance();
            cal.setTime(denNgay);
            cal.set(Calendar.HOUR_OF_DAY, 23);
            cal.set(Calendar.MINUTE, 59);
            cal.set(Calendar.SECOND, 59);
            cal.set(Calendar.MILLISECOND, 999);
            Timestamp endTime = new Timestamp(cal.getTimeInMillis());

            ps.setTimestamp(1, startTime);
            ps.setTimestamp(2, endTime);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                NhanVien nv = new NhanVien(rs.getString("maNhanVien"));
                nv.setTenNhanVien(rs.getString("tenNhanVien"));

                CaLam caLam = new CaLam(
                    rs.getString("maCaLam"),
                    nv,
                    rs.getString("trangThai"),
                    rs.getDouble("tienQuy"),
                    rs.getTimestamp("thoiGianMo").toLocalDateTime(),
                    rs.getTimestamp("thoiGianKet") != null ? 
                        rs.getTimestamp("thoiGianKet").toLocalDateTime() : null
                );
                danhSachCaLam.add(caLam);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return danhSachCaLam;
    }
    
    public ArrayList<CaLam> getCaLamTheoKhoangNgay(java.util.Date tuNgay, java.util.Date denNgay) {
        ArrayList<CaLam> danhSachCaLam = new ArrayList<>();
        String sql = "SELECT c.*, n.tenNhanVien FROM CaLam c " +
                     "JOIN NhanVien n ON c.maNhanVien = n.maNhanVien " +
                     "WHERE c.thoiGianMo BETWEEN ? AND ? " +
                     "ORDER BY c.thoiGianMo DESC";

        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setTimestamp(1, new Timestamp(tuNgay.getTime()));
            ps.setTimestamp(2, new Timestamp(denNgay.getTime()));

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                NhanVien nv = new NhanVien(rs.getString("maNhanVien"));
                nv.setTenNhanVien(rs.getString("tenNhanVien"));

                CaLam caLam = new CaLam(
                    rs.getString("maCaLam"),
                    nv,
                    rs.getString("trangThai"),
                    rs.getDouble("tienQuy"),
                    rs.getTimestamp("thoiGianMo").toLocalDateTime(),
                    rs.getTimestamp("thoiGianKet") != null ? rs.getTimestamp("thoiGianKet").toLocalDateTime() : null
                );
                danhSachCaLam.add(caLam);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return danhSachCaLam;
    }
    
    // Get shifts by employee
    public ArrayList<CaLam> getCaLamTheoNhanVien(String maNhanVien) {
        ArrayList<CaLam> danhSachCaLam = new ArrayList<>();
        String sql = "SELECT c.*, n.tenNhanVien FROM CaLam c " +
                     "JOIN NhanVien n ON c.maNhanVien = n.maNhanVien " +
                     "WHERE c.maNhanVien = ? " +
                     "ORDER BY c.thoiGianMo DESC";
        
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maNhanVien);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                NhanVien nv = new NhanVien(rs.getString("maNhanVien"));
                nv.setTenNhanVien(rs.getString("tenNhanVien"));
                
                CaLam caLam = new CaLam(
                    rs.getString("maCaLam"),
                    nv,
                    rs.getString("trangThai"),
                    rs.getDouble("tienQuy"),
                    rs.getTimestamp("thoiGianMo").toLocalDateTime(),
                    rs.getTimestamp("thoiGianKet") != null ? rs.getTimestamp("thoiGianKet").toLocalDateTime() : null
                );
                danhSachCaLam.add(caLam);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(); // Log or handle the exception appropriately
        }
        return danhSachCaLam;
    }
    public CaLam getCaLamDangHoatDongCuaNhanVien(String maNhanVien) throws SQLException {
        String sql = "SELECT * FROM CaLam WHERE trangThai = ? AND maNhanVien = ? ";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, CaLam.DANG_HOAT_DONG);
            ps.setString(2, maNhanVien);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new CaLam(
                        rs.getString("maCaLam"),
                        new NhanVien(rs.getString("maNhanVien")),
                        rs.getString("trangThai"),
                        rs.getDouble("tienQuy"),
                        rs.getTimestamp("thoiGianMo").toLocalDateTime(),
                        rs.getTimestamp("thoiGianKet") != null ? 
                            rs.getTimestamp("thoiGianKet").toLocalDateTime() : null
                    );
                }
            }
            return null;
        }
    }

    
}