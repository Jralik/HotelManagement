package dao;

import entity.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import connectDB.ConnectDB;

public class DAO_ChiTietPhieuDatPhong {
	public boolean themChiTietPhieuDatPhong(String maPhieuDatPhong, String maPhong, LocalDateTime ngayDen,
			LocalDateTime ngayDi, double tienDatCoc, String moTa) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "INSERT INTO ChiTietPhieuDatPhong (phieuDatPhong, phong, ngayDen, ngayDi, tienDatCoc, moTa) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, maPhieuDatPhong);
			stmt.setString(2, maPhong);
			stmt.setTimestamp(3, Timestamp.valueOf(ngayDen));
			stmt.setTimestamp(4, Timestamp.valueOf(ngayDi));
			stmt.setDouble(5, tienDatCoc);
			stmt.setString(6, moTa);

			return stmt.executeUpdate() > 0;
		}
	}
	public boolean themChiTietPhieuDatPhong2(ChiTietPhieuDatPhong ctpdp) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "INSERT INTO ChiTietPhieuDatPhong (phieuDatPhong, phong, ngayDen, ngayDi, tienDatCoc, moTa) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, ctpdp.getPhieuDatPhong().getMaPhieuDatPhong());
			stmt.setString(2, ctpdp.getPhong().getMaPhong());
			stmt.setTimestamp(3, Timestamp.valueOf(ctpdp.getNgayDen()));
			stmt.setTimestamp(4, Timestamp.valueOf(ctpdp.getNgayDi()));
			stmt.setDouble(5, ctpdp.getTienDatCoc());
			stmt.setString(6, ctpdp.getMoTa());

			return stmt.executeUpdate() > 0;
		}
	}
	public static List<String> layDanhSachPhongTheoPhieu(String maPhieuDatPhong) {
	    List<String> danhSachPhong = new ArrayList<>();
	    String sql = "SELECT phong FROM ChiTietPhieuDatPhong WHERE phieuDatPhong = ?";

	    try (Connection con = ConnectDB.getConnection();
	         PreparedStatement stmt = con.prepareStatement(sql)) {

	        stmt.setString(1, maPhieuDatPhong);
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	            String maPhong = rs.getString("phong");
	            danhSachPhong.add(maPhong);
	        }

	        rs.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return danhSachPhong;
	}


	public boolean capNhatChiTietPhieuDatPhong(ChiTietPhieuDatPhong chiTiet) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "UPDATE ChiTietPhieuDatPhong SET ngayDen=?, ngayDi=?, "
				+ "tienDatCoc=?, moTa=? WHERE phieuDatPhong=? AND phong=?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setTimestamp(1, Timestamp.valueOf(chiTiet.getNgayDen()));
			stmt.setTimestamp(2, Timestamp.valueOf(chiTiet.getNgayDi()));
			stmt.setDouble(3, chiTiet.getTienDatCoc());
			stmt.setString(4, chiTiet.getMoTa());
			stmt.setString(5, chiTiet.getPhieuDatPhong().getMaPhieuDatPhong());
			stmt.setString(6, chiTiet.getPhong().getMaPhong());

			return stmt.executeUpdate() > 0;
		}
	}

	public boolean xoaChiTietPhieuDatPhong(String maPhieu, String phong) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "DELETE FROM ChiTietPhieuDatPhong WHERE phieuDatPhong=? AND phong=?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, maPhieu);
			stmt.setString(2, phong);
			return stmt.executeUpdate() > 0;
		}
	}
	public boolean xoaChiTietPhieuDatPhongTheoPhieu(String maPhieu) throws SQLException {
		Connection con = ConnectDB.getConnection();
		String sql = "DELETE FROM ChiTietPhieuDatPhong WHERE phieuDatPhong=?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, maPhieu);
			return stmt.executeUpdate() > 0;
		}
	}
	public List<ChiTietPhieuDatPhong> getChiTietTheoPhieuDatPhong(String maPhieu) throws SQLException {
		Connection con = ConnectDB.getConnection();
		List<ChiTietPhieuDatPhong> dsChiTiet = new ArrayList<>();
		String sql = "SELECT * FROM ChiTietPhieuDatPhong WHERE phieuDatPhong=? ORDER BY ngayDen";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, maPhieu);
			try (ResultSet rs = stmt.executeQuery()) {
				DAO_PhieuDatPhong phieuDAO = new DAO_PhieuDatPhong();
				DAO_Phong phongDAO = new DAO_Phong();

				while (rs.next()) {
					dsChiTiet.add(new ChiTietPhieuDatPhong(
							phieuDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")),
							phongDAO.timPhongTheoMa(rs.getString("phong")),
							rs.getTimestamp("ngayDen").toLocalDateTime(), rs.getTimestamp("ngayDi").toLocalDateTime(),
							rs.getDouble("tienDatCoc"), rs.getString("moTa")));
				}
			}
		}
		return dsChiTiet;
	}

	public List<ChiTietPhieuDatPhong> getChiTietTheoPhong(String phong) throws SQLException {
		Connection con = ConnectDB.getConnection();
		List<ChiTietPhieuDatPhong> dsChiTiet = new ArrayList<>();
		String sql = "SELECT * FROM ChiTietPhieuDatPhong WHERE phong=?";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, phong);
			try (ResultSet rs = stmt.executeQuery()) {
				DAO_PhieuDatPhong phieuDAO = new DAO_PhieuDatPhong();
				DAO_Phong phongDAO = new DAO_Phong();

				while (rs.next()) {
					dsChiTiet.add(new ChiTietPhieuDatPhong(
							phieuDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")),
							phongDAO.timPhongTheoMa(rs.getString("phong")),
							rs.getTimestamp("ngayDen").toLocalDateTime(), rs.getTimestamp("ngayDi").toLocalDateTime(),
							rs.getDouble("tienDatCoc"), rs.getString("moTa")));
				}
			}
		}
		return dsChiTiet;
	}

	public List<ChiTietPhieuDatPhong> getChiTietTheoNgayDen(LocalDateTime ngay) throws SQLException {
		Connection con = ConnectDB.getConnection();
		List<ChiTietPhieuDatPhong> dsChiTiet = new ArrayList<>();
		String sql = "SELECT * FROM ChiTietPhieuDatPhong WHERE CAST(ngayDen AS DATE) = CAST(? AS DATE)";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setTimestamp(1, Timestamp.valueOf(ngay));
			try (ResultSet rs = stmt.executeQuery()) {
				DAO_PhieuDatPhong phieuDAO = new DAO_PhieuDatPhong();
				DAO_Phong phongDAO = new DAO_Phong();

				while (rs.next()) {
					dsChiTiet.add(new ChiTietPhieuDatPhong(
							phieuDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")),
							phongDAO.timPhongTheoMa(rs.getString("phong")),
							rs.getTimestamp("ngayDen").toLocalDateTime(), rs.getTimestamp("ngayDi").toLocalDateTime(),
							rs.getDouble("tienDatCoc"), rs.getString("moTa")));
				}
			}
		}
		return dsChiTiet;
	}

	/**
	 * Lấy danh sách chi tiết phiếu đặt phòng theo phòng và khoảng thời gian
	 * 
	 * @param maPhong Mã phòng cần tìm
	 * @param ngayDen Ngày đến (bắt đầu)
	 * @param ngayDi  Ngày đi (kết thúc)
	 * @return Danh sách chi tiết phiếu đặt phòng thỏa điều kiện
	 * @throws SQLException
	 */
	public List<ChiTietPhieuDatPhong> getChiTietPhieuDatPhongTheoPhong_ThoiGian(String maPhong, LocalDateTime ngayDen,
			LocalDateTime ngayDi) throws SQLException {

		Connection con = ConnectDB.getConnection();
		List<ChiTietPhieuDatPhong> dsChiTiet = new ArrayList<>();

		// Câu truy vấn tìm các chi tiết có phòng trùng và thời gian giao nhau
		String sql = "SELECT * FROM ChiTietPhieuDatPhong " + "WHERE phong = ? " + "AND ("
				+ "    (ngayDen <= ? AND ngayDi >= ?) OR " // Trường hợp 1: Khoảng thời gian nằm trong
				+ "    (ngayDen >= ? AND ngayDen <= ?) OR " // Trường hợp 2: Ngày đến nằm trong khoảng
				+ "    (ngayDi >= ? AND ngayDi <= ?)" // Trường hợp 3: Ngày đi nằm trong khoảng
				+ ")";

		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, maPhong);
			stmt.setTimestamp(2, Timestamp.valueOf(ngayDi));
			stmt.setTimestamp(3, Timestamp.valueOf(ngayDen));
			stmt.setTimestamp(4, Timestamp.valueOf(ngayDen));
			stmt.setTimestamp(5, Timestamp.valueOf(ngayDi));
			stmt.setTimestamp(6, Timestamp.valueOf(ngayDen));
			stmt.setTimestamp(7, Timestamp.valueOf(ngayDi));

			try (ResultSet rs = stmt.executeQuery()) {
				DAO_PhieuDatPhong phieuDAO = new DAO_PhieuDatPhong();
				DAO_Phong phongDAO = new DAO_Phong();

				while (rs.next()) {
					dsChiTiet.add(new ChiTietPhieuDatPhong(
							phieuDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")),
							phongDAO.timPhongTheoMa(rs.getString("phong")),
							rs.getTimestamp("ngayDen").toLocalDateTime(), rs.getTimestamp("ngayDi").toLocalDateTime(),
							rs.getDouble("tienDatCoc"), rs.getString("moTa")));
				}
			}
		}
		return dsChiTiet;
	}

	/**
	 * Lấy chi tiết phiếu đặt phòng đầu tiên có ngày đến sau mốc thời gian cho trước
	 * 
	 * @param maPhong     Mã phòng cần kiểm tra
	 * @param mocThoiGian Mốc thời gian so sánh
	 * @return Chi tiết phiếu đặt phòng thỏa điều kiện hoặc null nếu không tìm thấy
	 * @throws SQLException
	 */
	public ChiTietPhieuDatPhong getChiTietPhieuDatPhongTrongKhoangThoiGian(String maPhieuDatPhong,
	        String maPhong, LocalDateTime ngayDen) throws SQLException {

	    try (Connection con = ConnectDB.getConnection();
	         PreparedStatement stmt = con.prepareStatement(
	            "SELECT TOP 1 * FROM ChiTietPhieuDatPhong " +
	            "WHERE phong = ? AND ngayDen > ? AND phieuDatPhong <> ? ")) {

	        stmt.setString(1, maPhong);
	        stmt.setTimestamp(2, Timestamp.valueOf(ngayDen));
	        stmt.setString(3, maPhieuDatPhong); // loại trừ chính nó

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                DAO_PhieuDatPhong phieuDAO = new DAO_PhieuDatPhong();
	                DAO_Phong phongDAO = new DAO_Phong();

	                return new ChiTietPhieuDatPhong(
	                    phieuDAO.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong")),
	                    phongDAO.timPhongTheoMa(rs.getString("phong")),
	                    rs.getTimestamp("ngayDen").toLocalDateTime(),
	                    rs.getTimestamp("ngayDi").toLocalDateTime(),
	                    rs.getDouble("tienDatCoc"),
	                    rs.getString("moTa")
	                );
	            }
	        }
	    }
	    return null;
	}

}