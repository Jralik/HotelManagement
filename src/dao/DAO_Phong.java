package dao;

import entity.Phong;
import entity.LoaiPhong;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import connectDB.ConnectDB;

public class DAO_Phong {
    // Thêm phòng mới
    public boolean themPhong(Phong phong) throws SQLException {
        Connection con = ConnectDB.getConnection();
        String sql = "INSERT INTO Phong (maPhong, tenPhong, loaiPhong, soTang, trangThai) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, phong.getMaPhong());
            stmt.setString(2, phong.getTenPhong());
            stmt.setString(3, phong.getLoaiPhong().getMaLoaiPhong());
            stmt.setInt(4, phong.getSoTang());
            stmt.setString(5, phong.getTrangThai());
            
            return stmt.executeUpdate() > 0;
        } 
    }

    // Cập nhật thông tin phòng
    public boolean capNhatPhong(Phong phong) throws SQLException {
        Connection con = ConnectDB.getInstance().getConnection();
        String sql = "UPDATE Phong SET tenPhong=?, loaiPhong=?, soTang=?, trangThai=? WHERE maPhong=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, phong.getTenPhong());
            stmt.setString(2, phong.getLoaiPhong().getMaLoaiPhong());
            stmt.setInt(3, phong.getSoTang());
            stmt.setString(4, phong.getTrangThai());
            stmt.setString(5, phong.getMaPhong());
            
            return stmt.executeUpdate() > 0;
        } 
    }

    // Xóa phòng
    public boolean xoaPhong(String maPhong) throws SQLException {
    	Connection con = ConnectDB.getInstance().getConnection();
        String sql = "DELETE FROM Phong WHERE maPhong=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, maPhong);
            return stmt.executeUpdate() > 0;
        } 
    }

    // Tìm phòng theo mã
    public Phong timPhongTheoMa(String loaiPhong) throws SQLException {
    	Connection con = ConnectDB.getInstance().getConnection();
        String sql = "SELECT * FROM Phong WHERE maPhong=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, loaiPhong);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    DAO_LoaiPhong loaiPhongDAO = new DAO_LoaiPhong();
                    LoaiPhong eLoaiPhong = loaiPhongDAO.timLoaiPhongTheoMaPhong(rs.getString("maPhong"));
                    
                    return new Phong(
                        rs.getString("maPhong"),
                        rs.getString("tenPhong"),
                        eLoaiPhong,
                        rs.getInt("soTang"),
                        rs.getString("trangThai")
                    );
                }
            }
        } 
        return null;
    }
    // Tìm phòng theo mã
    public Phong timPhongTheoTenPhong(String tenPhong) throws SQLException {
    	Connection con = ConnectDB.getInstance().getConnection();
        String sql = "SELECT * FROM Phong WHERE tenPhong=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, tenPhong);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    DAO_LoaiPhong loaiPhongDAO = new DAO_LoaiPhong();
                    LoaiPhong eLoaiPhong = loaiPhongDAO.timLoaiPhongTheoMaPhong(rs.getString("maPhong"));
                    
                    return new Phong(
                        rs.getString("maPhong"),
                        rs.getString("tenPhong"),
                        eLoaiPhong,
                        rs.getInt("soTang"),
                        rs.getString("trangThai")
                    );
                }
            }
        } 
        return null;
    }

    // Lấy tất cả phòng
    public ArrayList<Phong> getTatCaPhong() throws SQLException {
    	Connection con = ConnectDB.getInstance().getConnection();
        ArrayList<Phong> dsPhong = new ArrayList<>();
        String sql = "SELECT * FROM Phong";
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            DAO_LoaiPhong loaiPhongDAO = new DAO_LoaiPhong();
            
            while (rs.next()) {
                LoaiPhong loaiPhong = loaiPhongDAO.timLoaiPhongTheoMaPhong(rs.getString("maPhong"));
                
                dsPhong.add(new Phong(
                    rs.getString("maPhong"),
                    rs.getString("tenPhong"),
                    loaiPhong,
                    rs.getInt("soTang"),
                    rs.getString("trangThai")
                ));
            }
        } 
        return dsPhong;
    }

    // Tìm phòng theo loại phòng
    public List<Phong> timPhongTheoLoai(String loaiPhong) throws SQLException {
        Connection con = ConnectDB.getConnection();
        List<Phong> dsPhong = new ArrayList<>();
        String sql = "SELECT * FROM Phong WHERE loaiPhong=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, loaiPhong);
            try (ResultSet rs = stmt.executeQuery()) {
                DAO_LoaiPhong loaiPhongDAO = new DAO_LoaiPhong();
                LoaiPhong eLoaiPhong = loaiPhongDAO.timLoaiPhongTheoMa(loaiPhong);
                
                while (rs.next()) {
                    dsPhong.add(new Phong(
                        rs.getString("maPhong"),
                        rs.getString("tenPhong"),
                        eLoaiPhong,
                        rs.getInt("soTang"),
                        rs.getString("trangThai")
                    ));
                }
            }
        }
        return dsPhong;
    }

    // Tìm phòng theo trạng thái
    public List<Phong> timPhongTheoTrangThai(String trangThai) throws SQLException {
        Connection con = ConnectDB.getConnection();
        List<Phong> dsPhong = new ArrayList<>();
        String sql = "SELECT * FROM Phong WHERE trangThai=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, trangThai);
            try (ResultSet rs = stmt.executeQuery()) {
                DAO_LoaiPhong loaiPhongDAO = new DAO_LoaiPhong();
                
                while (rs.next()) {
                    LoaiPhong loaiPhong = loaiPhongDAO.timLoaiPhongTheoMa(rs.getString("loaiPhong"));
                    
                    dsPhong.add(new Phong(
                        rs.getString("maPhong"),
                        rs.getString("tenPhong"),
                        loaiPhong,
                        rs.getInt("soTang"),
                        rs.getString("trangThai")
                    ));
                }
            }
        }
        return dsPhong;
    }

    // Tìm phòng theo tầng
    public List<Phong> timPhongTheoTang(int soTang) throws SQLException {
        Connection con = ConnectDB.getConnection();
        List<Phong> dsPhong = new ArrayList<>();
        String sql = "SELECT * FROM Phong WHERE soTang=?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, soTang);
            try (ResultSet rs = stmt.executeQuery()) {
                DAO_LoaiPhong loaiPhongDAO = new DAO_LoaiPhong();
                
                while (rs.next()) {
                    LoaiPhong loaiPhong = loaiPhongDAO.timLoaiPhongTheoMaPhong(rs.getString("maPhong"));
                    
                    dsPhong.add(new Phong(
                        rs.getString("maPhong"),
                        rs.getString("tenPhong"),
                        loaiPhong,
                        rs.getInt("soTang"),
                        rs.getString("trangThai")
                    ));
                }
            }
        }
        return dsPhong;
    }

    public ArrayList<Phong> getPhongTrong(LocalDateTime ngayDen, LocalDateTime ngayDi) throws SQLException {
        List<Phong> dsPhongTrong = new ArrayList<>();
        
        // Lấy tất cả phòng đang hoạt động (không bảo trì)
        DAO_Phong phongDAO = new DAO_Phong();
        List<Phong> tatCaPhong = phongDAO.getTatCaPhong().stream()
                .filter(p -> !p.getTrangThai().equals("Bảo trì"))
                .collect(Collectors.toList());

        // Lấy tất cả phòng đã được đặt trong khoảng thời gian này và KHÔNG bị hủy
        String sqlPhongDaDat = "SELECT DISTINCT p.* FROM Phong p " +
                             "JOIN ChiTietPhieuDatPhong ct ON p.maPhong = ct.phong " +
                             "JOIN PhieuDatPhong pd ON ct.phieuDatPhong = pd.maPhieuDatPhong " +
                             "WHERE pd.trangThai != '3' AND " +  // Chỉ lấy phiếu chưa hủy
                             "((ct.ngayDen < ? AND ct.ngayDi > ?) " +
                             "OR (ct.ngayDen >= ? AND ct.ngayDen < ?) " +
                             "OR (ct.ngayDi > ? AND ct.ngayDi <= ?))";
        
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(sqlPhongDaDat)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(ngayDi));
            stmt.setTimestamp(2, Timestamp.valueOf(ngayDen));
            stmt.setTimestamp(3, Timestamp.valueOf(ngayDen));
            stmt.setTimestamp(4, Timestamp.valueOf(ngayDi));
            stmt.setTimestamp(5, Timestamp.valueOf(ngayDen));
            stmt.setTimestamp(6, Timestamp.valueOf(ngayDi));
            
            List<Phong> phongDaDat = new ArrayList<>();
            try (ResultSet rs = stmt.executeQuery()) {
                DAO_LoaiPhong loaiPhongDAO = new DAO_LoaiPhong();
                while (rs.next()) {
                    LoaiPhong loaiPhong = loaiPhongDAO.timLoaiPhongTheoMaPhong(rs.getString("maPhong"));
                    phongDaDat.add(new Phong(
                        rs.getString("maPhong"),
                        rs.getString("tenPhong"),
                        loaiPhong,
                        rs.getInt("soTang"),
                        rs.getString("trangThai")
                    ));
                }
            }

            // Lọc ra các phòng trống (không có trong ds phòng đã đặt hoặc có phiếu đã hủy)
            for (Phong phong : tatCaPhong) {
                boolean isBooked = phongDaDat.stream()
                    .anyMatch(p -> p.getMaPhong().equals(phong.getMaPhong()));
                
                if (!isBooked) {
                    dsPhongTrong.add(phong);
                }
            }
        }
        
        return (ArrayList<Phong>) dsPhongTrong;
    }
    
    public List<Phong> getPhongTrongTheoLoai(String loaiPhong, LocalDateTime ngayDen, LocalDateTime ngayDi) throws SQLException {
        List<Phong> dsPhong = new ArrayList<>();
        String sql = "SELECT p.* FROM Phong p " +
                     "JOIN LoaiPhong lp ON p.loaiPhong = lp.maLoaiPhong " +
                     "WHERE lp.tenLoaiPhong LIKE ? AND p.maPhong NOT IN (" +
                     "    SELECT c.phong FROM ChiTietPhieuDatPhong c " +
                     "    WHERE (c.ngayDen < ? AND c.ngayDi > ?) " +
                     "    OR (c.ngayDen >= ? AND c.ngayDen < ?) " +
                     "    OR (c.ngayDi > ? AND c.ngayDi <= ?))";
        
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
        	ps.setString(1, "%" + loaiPhong + "%");
            ps.setTimestamp(2, Timestamp.valueOf(ngayDi));
            ps.setTimestamp(3, Timestamp.valueOf(ngayDen));
            ps.setTimestamp(4, Timestamp.valueOf(ngayDen));
            ps.setTimestamp(5, Timestamp.valueOf(ngayDi));
            ps.setTimestamp(6, Timestamp.valueOf(ngayDen));
            ps.setTimestamp(7, Timestamp.valueOf(ngayDi));
            
            try (ResultSet rs = ps.executeQuery()) {
            	 DAO_LoaiPhong loaiPhongDAO = new DAO_LoaiPhong();
                while (rs.next()) {
                    Phong phong = new Phong();
                    phong.setMaPhong(rs.getString("maPhong"));
                    phong.setTenPhong(rs.getString("tenPhong"));
                    LoaiPhong eLoaiPhong = loaiPhongDAO.timLoaiPhongTheoMaPhong(rs.getString("maPhong"));
                    phong.setLoaiPhong(eLoaiPhong);
                    phong.setSoTang(rs.getInt("soTang"));
                    phong.setTrangThai(rs.getString("trangThai"));
                    dsPhong.add(phong);
                }
            }
        }
        return dsPhong;
    }
    
    public ArrayList<Phong> getAllPhongVoiTrangThaiGiuaCacNgay(LocalDateTime ngayDen, LocalDateTime ngayDi) throws SQLException {
        ArrayList<Phong> dsPhong = new ArrayList<>();
        
        // Lấy tất cả phòng đang hoạt động (không bảo trì)
        DAO_Phong phongDAO = new DAO_Phong();
        List<Phong> tatCaPhong = phongDAO.getTatCaPhong().stream()
                .filter(p -> !p.getTrangThai().equals("Bảo trì"))
                .collect(Collectors.toList());

        // Lấy tất cả phòng đã được đặt trong khoảng thời gian này
        String sqlPhongDaDat = "SELECT DISTINCT p.*, pd.trangThai as trangThaiDatPhong FROM Phong p " +
                "JOIN ChiTietPhieuDatPhong ct ON p.maPhong = ct.phong " +
                "JOIN PhieuDatPhong pd ON ct.phieuDatPhong = pd.maPhieuDatPhong " + // Added space
                "WHERE ((ct.ngayDen < ? AND ct.ngayDi > ?) " +
                "OR (ct.ngayDen >= ? AND ct.ngayDen < ?) " +
                "OR (ct.ngayDi > ? AND ct.ngayDi <= ?))";
        // Thêm điều kiện loại trừ phiếu đã hủy
        
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(sqlPhongDaDat)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(ngayDi));
            stmt.setTimestamp(2, Timestamp.valueOf(ngayDen));
            stmt.setTimestamp(3, Timestamp.valueOf(ngayDen));
            stmt.setTimestamp(4, Timestamp.valueOf(ngayDi));
            stmt.setTimestamp(5, Timestamp.valueOf(ngayDen));
            stmt.setTimestamp(6, Timestamp.valueOf(ngayDi));
            
            // Map lưu trạng thái đặt phòng và trạng thái phiếu đặt phòng
            Map<String, String> phongTrangThaiMap = new HashMap<>();
            Map<String, String> phongTrangThaiDatPhongMap = new HashMap<>();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String maPhong = rs.getString("maPhong");
                    phongTrangThaiMap.put(maPhong, rs.getString("trangThai"));
                    phongTrangThaiDatPhongMap.put(maPhong, rs.getString("trangThaiDatPhong"));
                }
            }

            // Phân loại trạng thái cho từng phòng
            for (Phong phong : tatCaPhong) {
                Phong phongCopy = new Phong(phong.getMaPhong(), phong.getTenPhong(), phong.getLoaiPhong(), phong.getSoTang(), phong.getTrangThai()); // Tạo bản sao để không ảnh hưởng đến phòng gốc
                
                if (phongTrangThaiMap.containsKey(phong.getMaPhong())) {
                    // Kiểm tra nếu phòng đã check-in
                	
                    if ("Check-in".equalsIgnoreCase(phongTrangThaiDatPhongMap.get(phong.getMaPhong()))) {
                        phongCopy.setTrangThai("Đang ở");
                    }else if("3".equalsIgnoreCase(phongTrangThaiDatPhongMap.get(phong.getMaPhong()))) {
                		phongCopy.setTrangThai("Trống");
                	}
                    else {
                        phongCopy.setTrangThai("Đã đặt");
                    }
                } else {
                    phongCopy.setTrangThai("Trống");
                }
                dsPhong.add(phongCopy);
            }
        }
        return dsPhong;
    }
    
    public Map<String, Integer> thongKePhongTheoTrangThai() throws SQLException {
        Map<String, Integer> stats = new HashMap<>();
        String sql = "SELECT trangThai, COUNT(*) as count FROM Phong GROUP BY trangThai";
        
        try (Connection con = ConnectDB.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             
            while (rs.next()) {
                String trangThai = rs.getString("trangThai");
                int count = rs.getInt("count");
                stats.put(trangThai, count);
            }
        }
        return stats;
    }
    public static String taoMaPhong() throws SQLException {
        String maPhongMoi = "P001"; // Mã mặc định nếu chưa có phòng nào
        
        String sql = "SELECT TOP 1 maPhong FROM Phong ORDER BY maPhong DESC";
        
        try (Connection con = ConnectDB.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             
            if (rs.next()) {
                String maPhongCu = rs.getString("maPhong"); // ví dụ "P023"
                
                // Lấy phần số, bỏ ký tự đầu 'P'
                int soPhong = Integer.parseInt(maPhongCu.substring(1));
                soPhong++; // tăng 1
                
                // Định dạng lại thành Pxxx với 3 chữ số
                maPhongMoi = String.format("P%03d", soPhong);
            }
        }
        
        return maPhongMoi;
    }


}