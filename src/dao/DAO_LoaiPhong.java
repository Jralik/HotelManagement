package dao;

import entity.LoaiPhong;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connectDB.ConnectDB;

public class DAO_LoaiPhong {
	// Thêm loại phòng mới
	public boolean themLoaiPhong(LoaiPhong loaiPhong) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "INSERT INTO LoaiPhong (maLoaiPhong, tenLoaiPhong, moTa, giaPhong, soNguoiO) "
				+ "VALUES (?, ?, ?, ?, ?)";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, loaiPhong.getMaLoaiPhong());
			stmt.setString(2, loaiPhong.getTenLoaiPhong());
			stmt.setString(3, loaiPhong.getMoTa());
			stmt.setDouble(4, loaiPhong.getGiaPhong());
			stmt.setInt(5, loaiPhong.getSoNguoiO());

			return stmt.executeUpdate() > 0;
		}
	}

	// Cập nhật thông tin loại phòng
	public boolean capNhatLoaiPhong(LoaiPhong loaiPhong) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "UPDATE LoaiPhong SET tenLoaiPhong=?, moTa=?, giaPhong=?, soNguoiO=? " + "WHERE maLoaiPhong=?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, loaiPhong.getTenLoaiPhong());
			stmt.setString(2, loaiPhong.getMoTa());
			stmt.setDouble(3, loaiPhong.getGiaPhong());
			stmt.setInt(4, loaiPhong.getSoNguoiO());
			stmt.setString(5, loaiPhong.getMaLoaiPhong());

			return stmt.executeUpdate() > 0;
		}
	}

	// Xóa loại phòng
	public boolean xoaLoaiPhong(String maLoaiPhong) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "DELETE FROM LoaiPhong WHERE maLoaiPhong=?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, maLoaiPhong);
			return stmt.executeUpdate() > 0;
		}
	}

	// Tìm loại phòng theo mã phòng
	public LoaiPhong timLoaiPhongTheoMaPhong(String maPhong) throws SQLException {
		Connection con = ConnectDB.getConnection();
		// Truy vấn JOIN giữa bảng Phong và LoaiPhong
		String sql = "SELECT lp.* FROM LoaiPhong lp " + "JOIN Phong p ON lp.maLoaiPhong = p.LoaiPhong "
				+ "WHERE p.maPhong = ?";

		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, maPhong);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return new LoaiPhong(rs.getString("tenLoaiPhong"), rs.getString("maLoaiPhong"),
							rs.getString("moTa"), rs.getDouble("giaPhong"), rs.getInt("soNguoiO"));
				}
			}
		}
		return null;
	}

	// Tìm loại phòng theo mã Loại phòng
	public LoaiPhong timLoaiPhongTheoMa(String maLoaiPhong) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT * FROM LoaiPhong WHERE maLoaiPhong=?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, maLoaiPhong);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return new LoaiPhong(rs.getString("tenLoaiPhong"), rs.getString("maLoaiPhong"),
							rs.getString("moTa"), rs.getDouble("giaPhong"), rs.getInt("soNguoiO"));
				}
			}
		}
		return null;
	}

	// Lấy tất cả loại phòng
	public List<LoaiPhong> getTatCaLoaiPhong() throws SQLException {
		Connection con = ConnectDB.getConnection();
		List<LoaiPhong> dsLoaiPhong = new ArrayList<>();
		String sql = "SELECT * FROM LoaiPhong";
		try (Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				dsLoaiPhong.add(new LoaiPhong(rs.getString("tenLoaiPhong"), rs.getString("maLoaiPhong"),
						rs.getString("moTa"), rs.getDouble("giaPhong"), rs.getInt("soNguoiO")));
			}
		}
		return dsLoaiPhong;
	}

	// Tìm loại phòng theo tên (tìm kiếm tương đối)
	public List<LoaiPhong> timLoaiPhongTheoTen(String tenLoaiPhong) throws SQLException {
		Connection con = ConnectDB.getConnection();
		List<LoaiPhong> dsLoaiPhong = new ArrayList<>();
		String sql = "SELECT * FROM LoaiPhong WHERE tenLoaiPhong LIKE ?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, "%" + tenLoaiPhong + "%");
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					dsLoaiPhong.add(new LoaiPhong(rs.getString("tenLoaiPhong"), rs.getString("maLoaiPhong"),
							rs.getString("moTa"), rs.getDouble("giaPhong"), rs.getInt("soNguoiO")));
				}
			}
		}
		return dsLoaiPhong;
	}

	// Tìm loại phòng theo giá (tìm trong khoảng giá)
	public List<LoaiPhong> timLoaiPhongTheoGia(double giaMin, double giaMax) throws SQLException {
		Connection con = ConnectDB.getConnection();
		List<LoaiPhong> dsLoaiPhong = new ArrayList<>();
		String sql = "SELECT * FROM LoaiPhong WHERE giaPhong BETWEEN ? AND ?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setDouble(1, giaMin);
			stmt.setDouble(2, giaMax);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					dsLoaiPhong.add(new LoaiPhong(rs.getString("tenLoaiPhong"), rs.getString("maLoaiPhong"),
							rs.getString("moTa"), rs.getDouble("giaPhong"), rs.getInt("soNguoiO")));
				}
			}
		}
		return dsLoaiPhong;
	}

	// Tìm loại phòng theo số người ở
	public List<LoaiPhong> timLoaiPhongTheoSoNguoi(int soNguoi) throws SQLException {
		Connection con = ConnectDB.getConnection();
		List<LoaiPhong> dsLoaiPhong = new ArrayList<>();
		String sql = "SELECT * FROM LoaiPhong WHERE soNguoiO >= ?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setInt(1, soNguoi);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					dsLoaiPhong.add(new LoaiPhong(rs.getString("tenLoaiPhong"), rs.getString("maLoaiPhong"),
							rs.getString("moTa"), rs.getDouble("giaPhong"), rs.getInt("soNguoiO")));
				}
			}
		}
		return dsLoaiPhong;
	}
}