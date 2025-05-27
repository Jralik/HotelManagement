package dao;

import entity.PhuThu;
import connectDB.ConnectDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAO_PhuThu {
	private Connection connection;

	public DAO_PhuThu() {
		try {
			this.connection = ConnectDB.getConnection();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Thêm phụ thu mới
	public boolean insertPhuThu(PhuThu phuThu) throws SQLException {
		String sql = "INSERT INTO PhuThu (maPhuThu, tenPhuThu, tienPhuThu, hoaDon) VALUES (?, ?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, phuThu.getMaPhuThu());
			stmt.setString(2, phuThu.getTenPhuThu());
			stmt.setDouble(3, phuThu.getTienPhuThu());
			stmt.setString(4, phuThu.getHoaDon().getMaHD());

			return stmt.executeUpdate() > 0;
		}
	}

	// Lấy danh sách phụ thu theo mã hóa đơn
	public List<PhuThu> getPhuThuTheoHoaDon(String maHD) throws SQLException {
		List<PhuThu> dsPhuThu = new ArrayList<>();
		String sql = "SELECT * FROM PhuThu WHERE hoaDon = ?";

		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, maHD);

			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					PhuThu pt = new PhuThu();
					pt.setMaPhuThu(rs.getString("maPhuThu"));
					pt.setTenPhuThu(rs.getString("tenPhuThu"));
					pt.setTienPhuThu(rs.getDouble("tienPhuThu"));

					// Lấy thông tin hóa đơn từ DAO_HoaDon nếu cần
					DAO_HoaDon daoHoaDon = new DAO_HoaDon();
					pt.setHoaDon(daoHoaDon.getHoaDonTheoMa(rs.getString("hoaDon")));

					dsPhuThu.add(pt);
				}
			}
		}
		return dsPhuThu;
	}

	// Cập nhật phụ thu
	public boolean updatePhuThu(PhuThu phuThu) throws SQLException {
		String sql = "UPDATE PhuThu SET tenPhuThu = ?, tienPhuThu = ?, hoaDon = ? WHERE maPhuThu = ?";

		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, phuThu.getTenPhuThu());
			stmt.setDouble(2, phuThu.getTienPhuThu());
			stmt.setString(3, phuThu.getHoaDon().getMaHD());
			stmt.setString(4, phuThu.getMaPhuThu());

			return stmt.executeUpdate() > 0;
		}
	}

	// Xóa phụ thu
	public boolean deletePhuThu(String maPhuThu) throws SQLException {
		String sql = "DELETE FROM PhuThu WHERE maPhuThu = ?";

		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, maPhuThu);
			return stmt.executeUpdate() > 0;
		}
	}

	// Kiểm tra tồn tại phụ thu
	public boolean kiemTraTonTai(String maPhuThu) throws SQLException {
		String sql = "SELECT COUNT(*) FROM PhuThu WHERE maPhuThu = ?";

		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, maPhuThu);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1) > 0;
				}
			}
		}
		return false;
	}

	// Lấy tất cả phụ thu
	public List<PhuThu> getTatCaPhuThu() throws SQLException {
		List<PhuThu> dsPhuThu = new ArrayList<>();
		String sql = "SELECT * FROM PhuThu";

		try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

			while (rs.next()) {
				PhuThu pt = new PhuThu();
				pt.setMaPhuThu(rs.getString("maPhuThu"));
				pt.setTenPhuThu(rs.getString("tenPhuThu"));
				pt.setTienPhuThu(rs.getDouble("tienPhuThu"));

				DAO_HoaDon daoHoaDon = new DAO_HoaDon();
				pt.setHoaDon(daoHoaDon.getHoaDonTheoMa(rs.getString("hoaDon")));

				dsPhuThu.add(pt);
			}
		}
		return dsPhuThu;
	}

	// Tạo mã phụ thu tự động theo định dạng PT + 6 chữ số
	public String generateMaPhuThu() throws SQLException {
		String prefix = "PT";
		String sql = "SELECT MAX(maPhuThu) FROM PhuThu WHERE maPhuThu LIKE '" + prefix + "%'";
		String maxMaPT = null;

		try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
			if (rs.next()) {
				maxMaPT = rs.getString(1);
			}
		}

		int nextNumber = 1;
		if (maxMaPT != null && maxMaPT.length() == 8) { // PT + 6 chữ số = 8 ký tự
			try {
				String numberPart = maxMaPT.substring(prefix.length()); // lấy phần số
				nextNumber = Integer.parseInt(numberPart) + 1;
			} catch (NumberFormatException e) {
				// Nếu không parse được thì giữ nextNumber = 1
			}
		}

		return prefix + String.format("%06d", nextNumber); // Định dạng 6 chữ số
	}

}