package dao;

import java.sql.*;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.KhachHang;

public class DAO_KhachHang {

	//Tạo mã khách hàng
	public static String generateMaKhachHang() throws SQLException {
	    String prefix = "KH";
	    int lengthNumber = 6;

	    try (Connection connect = ConnectDB.getConnection();
	         Statement stm = connect.createStatement();
	         ResultSet result = stm.executeQuery("SELECT MAX(maKhachHang) FROM KhachHang")) {

	        if (result.next()) {
	            String maxMaKH = result.getString(1);
	            if (maxMaKH == null) {
	                return prefix + String.format("%0" + lengthNumber + "d", 1);
	            } else if (maxMaKH.length() > 2) {
	                try {
	                    String soStr = maxMaKH.substring(2);
	                    int so = Integer.parseInt(soStr) + 1;
	                    return prefix + String.format("%0" + lengthNumber + "d", so);
	                } catch (NumberFormatException e) {
	                    System.err.println("Lỗi định dạng mã khách hàng trong DB: " + maxMaKH);
	                    return prefix + String.format("%0" + lengthNumber + "d", 1);
	                }
	            } else {
	                return prefix + String.format("%0" + lengthNumber + "d", 1);
	            }
	        }
	    } 
	    return prefix + String.format("%0" + lengthNumber + "d", 1);
	}

	
	// lấy danh sách tất cả khách hàng
	public static ArrayList<KhachHang> getDanhSachKhachHang() throws SQLException {
		ArrayList<KhachHang> listKH = new ArrayList<>();
		ConnectDB.getInstance();
		Connection connect = ConnectDB.getConnection();
		String sql = "SELECT * FROM KhachHang";
		try (Statement stm = connect.createStatement(); ResultSet rs = stm.executeQuery(sql)) {
			while (rs.next()) {
				String maKH = rs.getString("maKhachHang");
				String ten = rs.getString("tenKhachHang");
				String diaChi = rs.getString("diaChi");
				String sdt = rs.getString("soDienThoai");
				String cccd = rs.getString("soCMND_Visa");

				KhachHang kh = new KhachHang(maKH, ten, diaChi, sdt, cccd);
				listKH.add(kh);
			}
		}
		return listKH;
	}
	
	// lấy khách hàng theo mã khách
	public static KhachHang getKhachHangTheoMaKhachHang(String maKH) throws SQLException {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT * FROM KhachHang WHERE maKhachHang = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, maKH);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new KhachHang(
					rs.getString("maKhachHang"),
					rs.getString("tenKhachHang"),
					rs.getString("diaChi"),
					rs.getString("soDienThoai"),
					rs.getString("soCMND_Visa")
				);
			}
		}
		return null;
	}
	
	// Lấy khách hàng theo số cccd
	public static KhachHang getKhachHangTheoCCCD(String cccd) throws SQLException {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT * FROM KhachHang WHERE soCMND_Visa = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, cccd);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new KhachHang(
					rs.getString("maKhachHang"),
					rs.getString("tenKhachHang"),
					rs.getString("diaChi"),
					rs.getString("soDienThoai"),
					rs.getString("soCMND_Visa")
				);
			}
		}
		return null;
	}
	
	// lấy khách hàng theo sdt
	public static KhachHang getKhachHangTheoSDT(String sdt) throws SQLException {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT * FROM KhachHang WHERE soDienThoai = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, sdt);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new KhachHang(
					rs.getString("maKhachHang"),
					rs.getString("tenKhachHang"),
					rs.getString("diaChi"),
					rs.getString("soDienThoai"),
					rs.getString("soCMND_Visa")
				);
			}
		}
		return null;
	}

	// thêm khách hàng vào csdl
	public static boolean insertKhachHang(String tenKhachHang, String diaChi, String soDienThoai, String soCMND_Visa) throws SQLException {
	    String sql = "INSERT INTO KhachHang(maKhachHang, tenKhachHang, diaChi, soDienThoai, soCMND_Visa) VALUES (?, ?, ?, ?, ?)";

	    String maKH = generateMaKhachHang();
	    try (Connection conn = ConnectDB.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	    	stmt.setString(1, maKH);
	        stmt.setString(2, tenKhachHang);
	        stmt.setString(3, diaChi);
	        stmt.setString(4, soDienThoai);
	        stmt.setString(5, soCMND_Visa);

	        int rowsInserted = stmt.executeUpdate();
	        return rowsInserted > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();  // In lỗi chi tiết để debug
	        return false;
	    }
	}



	
	// Chỉnh sửa thông tin khách hàng
	public boolean updateKhachHang(KhachHang kh) throws SQLException {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "UPDATE KhachHang SET tenKhachHang=?, diaChi=?, soDienThoai=?, soCMND_Visa=? WHERE maKhachHang=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, kh.getTenKhachHang());
			ps.setString(2, kh.getDiaChi());
			ps.setString(3, kh.getSoDienThoai());
			ps.setString(4, kh.getSoCMND_Visa());
			ps.setString(5, kh.getMaKhachHang());
			return ps.executeUpdate() > 0;
		}
	}

	// kiểm tra tồn tại dựa trên số cccd
	public static boolean kiemTraKhachHangTheoSoCCCD(String soCMND_Visa) throws SQLException {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT 1 FROM KhachHang WHERE soCMND_Visa = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, soCMND_Visa);
			ResultSet rs = ps.executeQuery();
			return rs.next();
		}
	}
	
	// kiểm tra tồn tại dựa trên số sdt
	public static boolean kiemTraKhachHangTheoSDT(String sdt) throws SQLException {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT 1 FROM KhachHang WHERE soDienThoai = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, sdt);
			ResultSet rs = ps.executeQuery();
			return rs.next();
		}
	}
	public static KhachHang getKhachHangTheoMaPhongVaPhieu(String maPhong, String maPhieuDatPhong) {
	    KhachHang kh = null;
	    String sql = "SELECT kh.* " +
	                 "FROM KhachHang kh " +
	                 "JOIN PhieuDatPhong pdp ON pdp.khachHang = kh.maKhachHang " +
	                 "JOIN ChiTietPhieuDatPhong ct ON ct.phieuDatPhong = pdp.maPhieuDatPhong " +
	                 "WHERE ct.phong = ? AND ct.phieuDatPhong = ?";

	    try (Connection conn = ConnectDB.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setString(1, maPhong);
	        stmt.setString(2, maPhieuDatPhong);

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                kh = new KhachHang();
	                kh.setMaKhachHang(rs.getString("maKhachHang"));
	                kh.setTenKhachHang(rs.getString("tenKhachHang"));
	                kh.setDiaChi(rs.getString("diaChi"));
	                kh.setSoDienThoai(rs.getString("soDienThoai"));
	                kh.setSoCMND_Visa(rs.getString("soCMND_Visa"));
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return kh;
	}

}
