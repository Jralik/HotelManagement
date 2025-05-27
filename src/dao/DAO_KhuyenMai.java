package dao;

import connectDB.ConnectDB;
import entity.KhuyenMai;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAO_KhuyenMai {
    // Tên các cột trong database
    private static final String TABLE_NAME = "KhuyenMai";
    private static final String COL_MA = "maKhuyenMai";
    private static final String COL_TEN = "tenKhuyenMai";
    private static final String COL_GIAMGIA = "giamGia";
    private static final String COL_TRANGTHAI = "trangThai";
    private static final String COL_MOTA = "moTa";

    public DAO_KhuyenMai() {
        // Khởi tạo kết nối khi tạo DAO
        ConnectDB.getInstance();
    }
    /**
     * Tạo mã khuyến mãi mới tự động theo định dạng KMxxxxxx
     */
    public String generateMaKhuyenMai() {
        String sql = "SELECT MAX(CAST(SUBSTRING(maKhuyenMai, 3, 6) AS INT)) AS MaxSo FROM KhuyenMai";
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int nextSo = 1;
            if (rs.next()) {
                nextSo = rs.getInt("MaxSo") + 1;
            }

            return String.format("KM%06d", nextSo);
        } catch (SQLException e) {
            e.printStackTrace();
            // Trường hợp không lấy được mã, trả về mã mặc định
            return String.format("KM%06d", 1);
        }
    }

    /**
     * Kiểm tra mã khuyến mãi đã tồn tại chưa
     */
    public boolean kiemTraMaKhuyenMaiTonTai(String maKM) throws SQLException {
        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String sql = "SELECT COUNT(*) FROM " + TABLE_NAME + " WHERE " + COL_MA + " = ?";
            stmt = con.prepareStatement(sql);
            stmt.setString(1, maKM);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return false;
        } finally {
            closeResources(rs, stmt, null);
        }
    }
    
    /**
     * Thêm khuyến mãi mới (phiên bản cải tiến)
     */
    public boolean themKhuyenMai(KhuyenMai km) {
        // Tự động sinh mã trước khi thêm
        String maMoi = generateMaKhuyenMai();
        km.setMaKhuyenMai(maMoi);
        
        String sql = "INSERT INTO " + TABLE_NAME + " (" + COL_MA + ", " + COL_TEN + ", " + COL_GIAMGIA + ", " 
                   + COL_TRANGTHAI + ", " + COL_MOTA + ") VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, km.getMaKhuyenMai());
            ps.setString(2, km.getTenKhuyenMai());
            ps.setDouble(3, km.getGiamGia());
            ps.setString(4, km.getTrangThai());
            ps.setString(5, km.getMoTa());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    /**
     * Tạo mã khuyến mãi mới tự động
     */
    public String taoMaKhuyenMaiMoi() throws SQLException {
        String maCuoi = layMaKhuyenMaiCuoiCung();
        if (maCuoi == null) {
            return "KM000001";
        }
        
        try {
            // Tách số từ mã cuối cùng
            String soStr = maCuoi.replaceAll("\\D+", "");
            int so = Integer.parseInt(soStr);
            so++; // Tăng số lên 1
            return String.format("KM%06d", so);
        } catch (NumberFormatException e) {
            throw new SQLException("Lỗi khi tạo mã khuyến mãi mới: " + e.getMessage());
        }
    }
    /**
     * Lấy danh sách mã khuyến mãi đang hoạt động
     */
    public List<String> layDanhSachMaDangHoatDong() throws SQLException {
        List<String> dsMa = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String sql = "SELECT " + COL_MA + " FROM " + TABLE_NAME 
                       + " WHERE " + COL_TRANGTHAI + " = N'Đang hoạt động'";
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                dsMa.add(rs.getString(COL_MA));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }return dsMa;
    }
    
    

    /**
     * Cập nhật khuyến mãi (phiên bản cải tiến)
     */
    public boolean capNhatKhuyenMai(KhuyenMai km) {
        String sql = "UPDATE " + TABLE_NAME + " SET " + COL_TEN + " = ?, " + COL_GIAMGIA + " = ?, " 
                   + COL_TRANGTHAI + " = ?, " + COL_MOTA + " = ? WHERE " + COL_MA + " = ?";
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, km.getTenKhuyenMai());
            ps.setDouble(2, km.getGiamGia());
            ps.setString(3, km.getTrangThai());
            ps.setString(4, km.getMoTa());
            ps.setString(5, km.getMaKhuyenMai());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Xóa khuyến mãi theo mã
     * @throws SQLException 
     */
    public boolean xoaKhuyenMai(String maKM) throws SQLException {
        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        try {
            String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + COL_MA + " = ?";
            
            stmt = con.prepareStatement(sql);
            stmt.setString(1, maKM);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            closeResources(null, stmt, null);
        }
    }

    /**
     * Lấy tất cả khuyến mãi từ database (phiên bản cải tiến)
     */
    public List<KhuyenMai> getAllKhuyenMai() {
        List<KhuyenMai> ds = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                KhuyenMai km = new KhuyenMai(
                    rs.getString(COL_MA),
                    rs.getDouble(COL_GIAMGIA),
                    rs.getString(COL_TRANGTHAI),
                    rs.getString(COL_TEN)
                );
                km.setMoTa(rs.getString(COL_MOTA));
                ds.add(km);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }

    public List<KhuyenMai> timKhuyenMaiTheoMaHoacTen(String keyword) throws SQLException {
        List<KhuyenMai> dsKhuyenMai = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + COL_MA + " LIKE ? OR " + COL_TEN + " LIKE ?";
            stmt = con.prepareStatement(sql);
            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                KhuyenMai km = new KhuyenMai(
                    rs.getString(COL_MA),
                    rs.getDouble(COL_GIAMGIA),
                    rs.getString(COL_TRANGTHAI),
                    rs.getString(COL_TEN)
                );
                km.setMoTa(rs.getString(COL_MOTA));
                dsKhuyenMai.add(km);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dsKhuyenMai;
    }
    
    public KhuyenMai timKhuyenMaiTheoMa(String maKM) throws SQLException {
        String sql = "SELECT * FROM KhuyenMai WHERE maKhuyenMai = ?";
        KhuyenMai khuyenMai = null;

        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = con.prepareStatement(sql);
            stmt.setString(1, maKM);
            rs = stmt.executeQuery();
            if (rs.next()) {
                khuyenMai = new KhuyenMai();
                khuyenMai.setMaKhuyenMai(rs.getString("maKhuyenMai"));
                khuyenMai.setTenKhuyenMai(rs.getString("tenKhuyenMai"));
                khuyenMai.setGiamGia(rs.getFloat("giamGia"));
                khuyenMai.setTrangThai(rs.getString("trangThai"));
                khuyenMai.setMoTa(rs.getString("moTa"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } 
        return khuyenMai;
    }

    public List<KhuyenMai> timKhuyenMaiTheoTen(String tenKM) throws SQLException {
        List<KhuyenMai> dsKhuyenMai = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + COL_TEN + " LIKE ?";
            stmt = con.prepareStatement(sql);
            stmt.setString(1, "%" + tenKM + "%");
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                KhuyenMai km = new KhuyenMai(
                    rs.getString(COL_MA),
                    rs.getDouble(COL_GIAMGIA),
                    rs.getString(COL_TRANGTHAI),
                    rs.getString(COL_TEN)
                );
                km.setMoTa(rs.getString(COL_MOTA));
                dsKhuyenMai.add(km);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dsKhuyenMai;
    }
    /**
     * Lọc khuyến mãi theo trạng thái
     * @throws SQLException 
     */
    public List<KhuyenMai> locKhuyenMaiTheoTrangThai(String trangThai) throws SQLException {
        List<KhuyenMai> dsKhuyenMai = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String sql = "SELECT * FROM " + TABLE_NAME;
            if (!trangThai.equalsIgnoreCase("Tất cả")) {
                sql += " WHERE " + COL_TRANGTHAI + " = ?";
            }
            sql += " ORDER BY " + COL_MA;
            
            stmt = con.prepareStatement(sql);
            if (!trangThai.equalsIgnoreCase("Tất cả")) {
                stmt.setString(1, trangThai);
            }
            
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                KhuyenMai km = new KhuyenMai(
                    rs.getString(COL_MA),
                    rs.getDouble(COL_GIAMGIA),
                    rs.getString(COL_TRANGTHAI),
                    rs.getString(COL_TEN)
                );
                km.setMoTa(rs.getString(COL_MOTA));
                dsKhuyenMai.add(km);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, stmt, null);
        }
        return dsKhuyenMai;
    }

    /**
     * Lấy mã khuyến mãi cuối cùng để tạo mã mới
     * @throws SQLException 
     */
    public String layMaKhuyenMaiCuoiCung() throws SQLException {
        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String sql = "SELECT TOP 1 " + COL_MA + " FROM " + TABLE_NAME + " ORDER BY " + COL_MA + " DESC";
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getString(COL_MA);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, stmt, null);
        }
        return null;
    }


    /**
     * Đóng các tài nguyên kết nối
     */
    private void closeResources(ResultSet rs, Statement stmt, Connection con) {
        try {
            if (rs != null && !rs.isClosed()) rs.close();
            if (stmt != null && !stmt.isClosed()) stmt.close();
            // Không đóng connection ở đây vì sẽ dùng chung connection
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}