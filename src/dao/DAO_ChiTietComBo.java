package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.ChiTietDichVu;
import entity.*;

public class DAO_ChiTietComBo {
    private Connection connection;

    public DAO_ChiTietComBo() {
        try {
            this.connection = ConnectDB.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	public static boolean themChiTietCombo(ChiTietComBo ct) {
		String sql = "INSERT INTO ChiTietComBo (ComBoDichVu, phieuDatPhong, phong, soLuong, ngayDat) VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = ConnectDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, ct.getComBoDichVu().getMaComBo());
			stmt.setString(2, ct.getChiTietPhieuDatPhong().getPhieuDatPhong().getMaPhieuDatPhong());
			stmt.setString(3, ct.getPhong().getMaPhong());
			stmt.setInt(4, ct.getSoLuong());
			stmt.setTimestamp(5, Timestamp.valueOf(ct.getNgayDat()));

			return stmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean xoaChiTietCombo(String maCombo, String maPhieuDatPhong, String maPhong) {
		String sql = "DELETE FROM ChiTietComBo WHERE ComBoDichVu = ? AND phieuDatPhong = ? AND phong = ?";
		try (Connection conn = ConnectDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, maCombo);
			stmt.setString(2, maPhieuDatPhong);
			stmt.setString(3, maPhong);

			int affectedRows = stmt.executeUpdate();
			return true;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<ChiTietComBo> getChiTietComboTheoMaPhong(String maPhong, String maPhieuDatPhong) {
		List<ChiTietComBo> ds = new ArrayList<>();
		String sql = """
				    SELECT cb.maCombo, cb.tenCombo, cb.giaTien, ctcb.soLuong
				    FROM ChiTietComBo ctcb
				    JOIN ComboDichVu cb ON cb.maCombo = ctcb.ComBoDichVu
				    WHERE ctcb.phong = ? AND ctcb.phieuDatPhong = ?
				""";

		try (Connection conn = ConnectDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, maPhong);
			stmt.setString(2, maPhieuDatPhong);

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				ChiTietComBo ctcb = new ChiTietComBo();

				ComBoDichVu cb = new ComBoDichVu();
				cb.setMaComBo(rs.getString("maCombo"));
				cb.setTenComBo(rs.getString("tenCombo"));
				cb.setGiaTien(rs.getDouble("giaTien"));

				ctcb.setComBoDichVu(cb);
				ctcb.setSoLuong(rs.getInt("soLuong"));

				ds.add(ctcb);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return ds;
	}

	public List<ChiTietComBo> getChiTietComboTheoMaPhieu(String maPhieuDatPhong) {
		List<ChiTietComBo> ds = new ArrayList<>();
		String sql = """
				SELECT cb.maCombo, cb.tenCombo, cb.giaTien, ctcb.soLuong
				FROM ChiTietComBo ctcb
				JOIN ComboDichVu cb ON cb.maCombo = ctcb.ComBoDichVu
				WHERE ctcb.phieuDatPhong = ?""";

		try ( PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, maPhieuDatPhong);

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				ChiTietComBo ctcb = new ChiTietComBo();

				ComBoDichVu cb = new ComBoDichVu();
				cb.setMaComBo(rs.getString("maCombo"));
				cb.setTenComBo(rs.getString("tenCombo"));
				cb.setGiaTien(rs.getDouble("giaTien"));

				ctcb.setComBoDichVu(cb);
				ctcb.setSoLuong(rs.getInt("soLuong"));

				ds.add(ctcb);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return ds;
	}

}
