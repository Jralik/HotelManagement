package dao;

import entity.NhanVien;
import gui.*;
import overlayUI.TaoNhanVien;
import entity.TaiKhoan;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDB.ConnectDB;

public class DAO_NhanVien {
	
	public String generateMaNhanVien(String loaiNhanVien, LocalDateTime ngayVaoLam) throws SQLException {
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Xác định 2 ký tự đầu dựa trên loại nhân viên
	    String prefix = loaiNhanVien.equalsIgnoreCase("QL") ? "QL" : "LT";
	    
	    // Lấy 2 số cuối của năm hiện tại
	    String yearSuffix = String.valueOf(ngayVaoLam.getYear()).substring(2);
	    
	    // Tìm số thứ tự tiếp theo
	    String sql = "SELECT MAX(maNhanVien) FROM NhanVien WHERE maNhanVien LIKE ?";
	    try (PreparedStatement statement = con.prepareStatement(sql)) {
	        String searchPattern = prefix + yearSuffix + "%";
	        statement.setString(1, searchPattern);
	        
	        try (ResultSet resultSet = statement.executeQuery()) {
	            if (resultSet.next()) {
	                String lastMaNV = resultSet.getString(1);
	                if (lastMaNV == null) {
	                    return prefix + yearSuffix + "01"; // Nếu chưa có mã nào
	                } else {
	                    // Lấy 2 số cuối và tăng lên 1
	                    int lastNumber = Integer.parseInt(lastMaNV.substring(4));
	                    String newNumber = String.format("%02d", lastNumber + 1);
	                    return prefix + yearSuffix + newNumber;
	                }
	            }
	        }
	    }
	    return prefix + yearSuffix + "01"; // Mặc định nếu có lỗi
	}
    // Thêm nhân viên mới
    public boolean themNhanVien(String tenNhanVien, String loaiNhanVien, LocalDateTime ngayVaoLam, TaiKhoan taikhoan, 
    		String sdt, String email, String TrangThai) throws SQLException {
    	ConnectDB.getInstance();
    	Connection con = ConnectDB.getConnection();
    	
    	String maNV = generateMaNhanVien(loaiNhanVien, ngayVaoLam);
    	
        String sql = "INSERT INTO NhanVien (maNhanVien, tenNhanVien, loaiNhanVien, ngayVaoLam, taiKhoan, sdt, email, trangThai) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, maNV);
            statement.setString(2, tenNhanVien);
            statement.setString(3, loaiNhanVien);
            statement.setTimestamp(4, Timestamp.valueOf(ngayVaoLam));
            statement.setString(5, taikhoan.getIdTaiKhoan());
            statement.setString(6, sdt);
            statement.setString(7, email);
            statement.setString(8, TrangThai);
            return statement.executeUpdate() > 0;
        }
    }

    // Cập nhật thông tin nhân viên
    public boolean updateNhanVien(NhanVien nhanVien) throws SQLException {
    	ConnectDB.getInstance();
    	Connection con = ConnectDB.getConnection();
        String sql = "UPDATE NhanVien SET tenNhanVien=?, loaiNhanVien=?, ngayVaoLam=?, taiKhoan=?, sdt=?, email=?, trangThai=? " +
                     "WHERE maNhanVien=?";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, nhanVien.getTenNhanVien());
            statement.setString(2, nhanVien.getLoaiNhanVien());
            statement.setTimestamp(3, Timestamp.valueOf(nhanVien.getNgayVaoLam()));
            statement.setString(4, nhanVien.getTaiKhoan().getIdTaiKhoan());
            statement.setString(5, nhanVien.getsDT());
            statement.setString(6, nhanVien.getEmail());
            statement.setString(7, nhanVien.getTrangThai());
            statement.setString(8, nhanVien.getMaNhanVien());
            return statement.executeUpdate() > 0;
        }
    }

    // Xóa nhân viên theo mã
    public boolean xoaNhanVien(String maNhanVien) throws SQLException {
    	ConnectDB.getInstance();
    	Connection con = ConnectDB.getConnection();
        String sql = "DELETE FROM NhanVien WHERE maNhanVien=?";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, maNhanVien);
            return statement.executeUpdate() > 0;
        }
    }

 // Lấy danh sách nhân viên (kèm thông tin tài khoản)
    public ArrayList<NhanVien> getTatCaNhanVien() throws SQLException {
    	ConnectDB.getInstance();
    	Connection con = ConnectDB.getConnection();
    	ArrayList<NhanVien> danhSachNhanVien = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien";
        try (Statement statement = con.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                // Lấy thông tin tài khoản từ TaikhoanDAO
                String idTaiKhoan = resultSet.getString("taiKhoan");
                DAO_TaiKhoan ListTaiKhoan = new DAO_TaiKhoan();
                TaiKhoan taiKhoan = (idTaiKhoan != null) ? ListTaiKhoan.getTaiKhoanTheoId(idTaiKhoan) : null;

                NhanVien nhanVien = new NhanVien(
                    resultSet.getString("maNhanVien"),
                    resultSet.getString("tenNhanVien"),
                    resultSet.getString("loaiNhanVien"),
                    resultSet.getTimestamp("ngayVaoLam").toLocalDateTime(),
                    taiKhoan, // Gán tài khoản đã load
                    resultSet.getString("sdt"),
                    resultSet.getString("email"),
                    resultSet.getString("trangThai")
                );
                danhSachNhanVien.add(nhanVien);
            }
        }
        return danhSachNhanVien;
    }

    // Tìm nhân viên theo mã (kèm thông tin tài khoản)
    public NhanVien getNhanVienTheoMa(String maNhanVien) throws SQLException {
    	ConnectDB.getInstance();
    	Connection con = ConnectDB.getConnection();
        String sql = "SELECT * FROM NhanVien WHERE maNhanVien=?";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, maNhanVien);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    // Lấy thông tin tài khoản từ TaikhoanDAO
                    String idTaiKhoan = resultSet.getString("taiKhoan");
                    DAO_TaiKhoan ListTaiKhoan = new DAO_TaiKhoan();
                    TaiKhoan taiKhoan = (idTaiKhoan != null) ? ListTaiKhoan.getTaiKhoanTheoId(idTaiKhoan) : null;

                    return new NhanVien(
                        resultSet.getString("maNhanVien"),
                        resultSet.getString("tenNhanVien"),
                        resultSet.getString("loaiNhanVien"),
                        resultSet.getTimestamp("ngayVaoLam").toLocalDateTime(),
                        taiKhoan, // Gán tài khoản đã load
                        resultSet.getString("sdt"),
                        resultSet.getString("email"),
                        resultSet.getString("trangThai")
                    );
                }
            }
        }
        return null;
    }
 // Tìm nhân viên theo mã (kèm thông tin tài khoản)
    public NhanVien getNhanVienTheoIdTaiKhoan(String idTaiKhoan) throws SQLException {
    	ConnectDB.getInstance();
    	Connection con = ConnectDB.getConnection();
        String sql = "SELECT * FROM NhanVien WHERE taiKhoan=?";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, idTaiKhoan);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    // Lấy thông tin tài khoản từ TaikhoanDAO
                	DAO_TaiKhoan ListTaiKhoan = new DAO_TaiKhoan();
                    TaiKhoan taiKhoan = (idTaiKhoan != null) ? ListTaiKhoan.getTaiKhoanTheoId(idTaiKhoan) : null;
                    return new NhanVien(
                        resultSet.getString("maNhanVien"),
                        resultSet.getString("tenNhanVien"),
                        resultSet.getString("loaiNhanVien"),
                        resultSet.getTimestamp("ngayVaoLam").toLocalDateTime(),
                        taiKhoan, // Gán tài khoản đã load
                        resultSet.getString("sdt"),
                        resultSet.getString("email"),
                        resultSet.getString("trangThai")
                    );
                }
            }
        }
        return null;
    }
    public void capNhatMaNhanVien() {
        try {
            String loaiNV = (String) TaoNhanVien.loaiNhanVienComboBox.getSelectedItem();
            TaoNhanVien.khoiTaoMaNhanVien = new DAO_NhanVien().generateMaNhanVien(loaiNV, LocalDateTime.now());
            TaoNhanVien.maNhanVienTextField.setText(TaoNhanVien.khoiTaoMaNhanVien);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}