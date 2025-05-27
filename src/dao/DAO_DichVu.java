package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connectDB.ConnectDB;
import entity.DichVu;
import entity.ComBoDichVu;

public class DAO_DichVu {
	private Connection connection;

	public DAO_DichVu() {
		try {
			this.connection = ConnectDB.getConnection();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Thêm dịch vụ mới
	public boolean themDichVu(DichVu dv) {
		String sql = "INSERT INTO DichVu(maDichVu, tenDichVu, giaDichVu, moTa, trangThai) VALUES (?, ?, ?, ?, ?)";
		try (Connection con = ConnectDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, dv.getMaDichVu());
			ps.setString(2, dv.getTenDichVu());
			ps.setDouble(3, dv.getGiaDichVu());
			ps.setString(4, dv.getMota());
			ps.setBoolean(5, dv.getTrangThai());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// Lấy toàn bộ dịch vụ
	public List<DichVu> layDanhSachTatCaDichVu() {
		List<DichVu> ds = new ArrayList<>();
		String sql = "SELECT maDichVu, tenDichVu, giaDichVu, moTa, trangThai FROM DichVu";
		try (Connection con = ConnectDB.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				String ma = rs.getString("maDichVu");
				String ten = rs.getString("tenDichVu");
				double gia = rs.getDouble("giaDichVu");
				String moTa = rs.getString("moTa");
				boolean tt = rs.getBoolean("trangThai");
				ds.add(new DichVu(ma, ten, gia, moTa, tt));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ds;
	}

	// Tìm dịch vụ theo mã
	public DichVu timDichVuTheoMa(String maDichVu) {
		String sql = "SELECT maDichVu, tenDichVu, giaDichVu, moTa, trangThai FROM DichVu WHERE maDichVu = ?";
		try (Connection con = ConnectDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, maDichVu);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					String ten = rs.getString("tenDichVu");
					double gia = rs.getDouble("giaDichVu");
					String moTa = rs.getString("moTa");
					boolean tt = rs.getBoolean("trangThai");
					return new DichVu(maDichVu, ten, gia, moTa, tt);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public DichVu getDichVuTheoMa(String maDichVu) {
		String sql = "SELECT * FROM DichVu WHERE maDichVu = ?";
		DichVu dichVu = null;

		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, maDichVu);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					dichVu = new DichVu();
					dichVu.setMaDichVu(rs.getString("maDichVu"));
					dichVu.setTenDichVu(rs.getString("tenDichVu"));
					dichVu.setGiaDichVu(rs.getDouble("giaDichVu"));
					dichVu.setMota(rs.getString("moTa"));
					dichVu.setTrangThai(rs.getBoolean("trangThai"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return dichVu;
	}

	// Cập nhật dịch vụ
	public boolean updateDichVu(DichVu dv) {
		String sql = "UPDATE DichVu SET tenDichVu = ?, giaDichVu = ?, moTa = ?, trangThai = ? WHERE maDichVu = ?";
		try (Connection con = ConnectDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, dv.getTenDichVu());
			ps.setDouble(2, dv.getGiaDichVu());
			ps.setString(3, dv.getMota());
			ps.setBoolean(4, dv.getTrangThai());
			ps.setString(5, dv.getMaDichVu());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public int demSoLuongDichVu() {
		int count = 0;
		try {
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT COUNT(*) FROM DichVu";
			PreparedStatement stmt = con.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				count = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}
}
