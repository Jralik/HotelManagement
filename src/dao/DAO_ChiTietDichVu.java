package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.ChiTietDichVu;
import entity.ChiTietPhieuDatPhong;
import entity.DichVu;
import entity.PhieuDatPhong;
import entity.Phong;

public class DAO_ChiTietDichVu {
	private Connection connection;

	public DAO_ChiTietDichVu() {
		try {
			this.connection = ConnectDB.getConnection();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static boolean themChiTietDichVu(ChiTietDichVu ct) {
		String sql = "INSERT INTO ChiTietDichVu (dichVu, phieuDatPhong, phong, soLuong, ngayDat) VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = ConnectDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, ct.getDichVu().getMaDichVu());
			stmt.setInt(4, ct.getSoLuong());
			stmt.setString(2, ct.getChiTietPhieuDatPhong().getPhieuDatPhong().getMaPhieuDatPhong());
			stmt.setTimestamp(5, Timestamp.valueOf(ct.getNgayDat()));
			stmt.setString(3, ct.getChiTietPhieuDatPhong().getPhong().getMaPhong());

			return stmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean xoaChiTietDichVu(String maDichVu, String maPhieuDatPhong, String maPhong) {
		String sql = "DELETE FROM ChiTietDichVu WHERE dichVu = ? AND phieuDatPhong = ? AND phong = ?";
		try (Connection conn = ConnectDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, maDichVu);
			stmt.setString(2, maPhieuDatPhong);
			stmt.setString(3, maPhong);

			return stmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<ChiTietDichVu> getChiTietDichVuTheoMaPhong(String maPhong, String maPhieuDatPhong) {
		List<ChiTietDichVu> ds = new ArrayList<>();
		String sql = """
				    SELECT
				        dv.maDichVu,
				        dv.tenDichVu,
				        dv.giaDichVu,
				        ctdv.soLuong,
				        ctdv.ngayDat
				    FROM ChiTietDichVu ctdv
				    JOIN DichVu dv ON dv.maDichVu = ctdv.dichVu
				    WHERE ctdv.phong = ? AND ctdv.phieuDatPhong = ?
				""";

		try (Connection conn = ConnectDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, maPhong);
			stmt.setString(2, maPhieuDatPhong);

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				ChiTietDichVu ct = new ChiTietDichVu();

				DichVu dv = new DichVu();
				dv.setMaDichVu(rs.getString("maDichVu"));
				dv.setTenDichVu(rs.getString("tenDichVu"));
				dv.setGiaDichVu(rs.getDouble("giaDichVu"));
				ct.setDichVu(dv);

				ct.setSoLuong(rs.getInt("soLuong"));
				ct.setNgayDat(rs.getTimestamp("ngayDat").toLocalDateTime());
				;

				ds.add(ct);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return ds;
	}

	public List<ChiTietDichVu> getDanhSachChiTietDichVuTheoPhieuDatPhong(String maPhieuDatPhong) throws SQLException {
		List<ChiTietDichVu> danhSach = new ArrayList<>();
		String sql = "SELECT * FROM ChiTietDichVu WHERE phieuDatPhong = ?";

		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, maPhieuDatPhong);

			try (ResultSet rs = stmt.executeQuery()) {
				DAO_DichVu daoDichVu = new DAO_DichVu();
				DAO_Phong daoPhong = new DAO_Phong();
				DAO_PhieuDatPhong daoPhieuDatPhong = new DAO_PhieuDatPhong();

				while (rs.next()) {
					ChiTietDichVu ct = new ChiTietDichVu();

					// Lấy thông tin dịch vụ
					DichVu dichVu = daoDichVu.getDichVuTheoMa(rs.getString("dichVu"));
					ct.setDichVu(dichVu);

					// Lấy thông tin phiếu đặt phòng
					PhieuDatPhong phieuDatPhong = daoPhieuDatPhong
							.timPhieuDatPhongTheoMa(rs.getString("phieuDatPhong"));

					// Lấy thông tin phòng
					Phong phong = daoPhong.timPhongTheoMa(rs.getString("phong"));

					// Thiết lập các thông tin khác
					ct.setSoLuong(rs.getInt("soLuong"));
					ct.setNgayDat(
							rs.getTimestamp("ngayDat") != null ? rs.getTimestamp("ngayDat").toLocalDateTime() : null);

					danhSach.add(ct);
				}
			}
		}
		return danhSach;
	}

	public List<Object[]> layThongTinDichVuTheoPhieu(String maPhieuDatPhong) {
		List<Object[]> danhSach = new ArrayList<>();
		String sql = "SELECT dv.maDichVu, dv.tenDichVu, " + "SUM(ctdv.soLuong) AS tongSoLuong, "
				+ "SUM(ctdv.soLuong * dv.giaDichVu) AS thanhTien " + "FROM ChiTietDichVu ctdv "
				+ "JOIN DichVu dv ON ctdv.dichVu = dv.maDichVu " + "WHERE ctdv.phieuDatPhong = ? "
				+ "GROUP BY dv.maDichVu, dv.tenDichVu";

		try (Connection conn = ConnectDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, maPhieuDatPhong);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					String maDichVu = rs.getString("maDichVu");
					String tenDichVu = rs.getString("tenDichVu");
					int tongSoLuong = rs.getInt("tongSoLuong");
					double thanhTien = rs.getDouble("thanhTien");

					danhSach.add(new Object[] { maDichVu, tenDichVu, tongSoLuong, thanhTien });
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return danhSach;
	}
}
