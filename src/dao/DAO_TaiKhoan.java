package dao;

import entity.TaiKhoan;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import connectDB.ConnectDB;

public class DAO_TaiKhoan {
    public DAO_TaiKhoan() {
        // Không cần truyền Connection vào nữa
    }

    // Phương thức sinh ID tài khoản tự động
    public String generateIDTaiKhoan(String loaiTaiKhoan) throws SQLException {
    	ConnectDB.getInstance();
    	Connection con = ConnectDB.getConnection();
        String prefix = (loaiTaiKhoan.equals("Quản Lý") || loaiTaiKhoan.equals("QL"))  ? "QL" : "LT"; // QL hoặc LT
        String sql = "SELECT MAX(idTaiKhoan) FROM Taikhoan WHERE idTaiKhoan LIKE ?";
        
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, prefix + "%"); // Tìm các ID bắt đầu bằng QL hoặc LT
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    String lastID = resultSet.getString(1);
                    if (lastID == null) {
                        return prefix + "0001"; // Nếu chưa có ID nào, bắt đầu từ 0001
                    } else {
                        // Lấy 4 số cuối, tăng lên 1 và định dạng lại
                        int lastNumber = Integer.parseInt(lastID.substring(2));
                        String newNumber = String.format("%04d", lastNumber + 1);
                        return prefix + newNumber;
                    }
                }
            }
        }
        return prefix + "0001"; // Mặc định nếu có lỗi
    }

    // Thêm tài khoản mới (sử dụng generateIDTaiKhoan)
    public boolean themTaiKhoan(String tenTaiKhoan, String matKhau, LocalDateTime ngayTao, String loaiTaiKhoan) throws SQLException {
    	ConnectDB.getInstance();
        Connection con = ConnectDB.getConnection();
        
        String idTaiKhoan = generateIDTaiKhoan(loaiTaiKhoan); // Tạo ID tự động  
        
        String sql = "INSERT INTO Taikhoan (idTaiKhoan, tenTaiKhoan, matKhau, ngayTao) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, idTaiKhoan);
            statement.setString(2, tenTaiKhoan);
            statement.setString(3, matKhau);
            statement.setTimestamp(4, Timestamp.valueOf( ngayTao));
            return statement.executeUpdate() > 0;
        }
    }


    // Cập nhật thông tin tài khoản
    public boolean updateTaiKhoan(TaiKhoan taiKhoan) throws SQLException {
    	ConnectDB.getInstance();
        Connection con = ConnectDB.getConnection();
        String sql = "UPDATE Taikhoan SET tenTaiKhoan=?, matKhau=?, ngayTao=? WHERE idTaiKhoan=?";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, taiKhoan.getTenTaiKhoan());
            statement.setString(2, taiKhoan.getMatKhau());
            statement.setTimestamp(3, Timestamp.valueOf(taiKhoan.getNgayTao()));
            statement.setString(4, taiKhoan.getIdTaiKhoan());
            return statement.executeUpdate() > 0;
        }
    }

    // Xóa tài khoản theo ID
    public boolean xoaTaiKhoan(String idTaiKhoan) throws SQLException {
    	ConnectDB.getInstance();
        Connection con = ConnectDB.getConnection();
        String sql = "DELETE FROM Taikhoan WHERE idTaiKhoan=?";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, idTaiKhoan);
            return statement.executeUpdate() > 0;
        }
    }

    // Lấy tất cả tài khoản
    public List<TaiKhoan> getDanhSachTaiKhoan() throws SQLException {
    	ConnectDB.getInstance();
        Connection con = ConnectDB.getConnection();
        List<TaiKhoan> danhSachTaiKhoan = new ArrayList<>();
        String sql = "SELECT * FROM Taikhoan";
        try (Statement statement = con.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                TaiKhoan taiKhoan = new TaiKhoan(
                	resultSet.getString("idTaiKhoan"),
                	resultSet.getString("tenTaiKhoan"),
                    resultSet.getString("matKhau"),
                    resultSet.getTimestamp("ngayTao").toLocalDateTime()      
                );
                danhSachTaiKhoan.add(taiKhoan);
            }
        }
        return danhSachTaiKhoan;
    }

    // Tìm tài khoản theo ID
    public TaiKhoan getTaiKhoanTheoId(String idTaiKhoan) throws SQLException {
    	ConnectDB.getInstance();
        Connection con = ConnectDB.getConnection();
        String sql = "SELECT * FROM Taikhoan WHERE idTaiKhoan=?";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, idTaiKhoan);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new TaiKhoan(
                    		resultSet.getString("idTaiKhoan"),
                        	resultSet.getString("tenTaiKhoan"),
                            resultSet.getString("matKhau"),
                            resultSet.getTimestamp("ngayTao").toLocalDateTime()
                    );
                }
            }
        }
        return null;
    }

    // Kiểm tra đăng nhập
    public TaiKhoan kiemTraDangNhap(String tenTaiKhoan, String matKhau) throws SQLException {
    	ConnectDB.getInstance();
        Connection con = ConnectDB.getConnection();
        String sql = "SELECT * FROM Taikhoan WHERE tenTaiKhoan COLLATE SQL_Latin1_General_CP1_CS_AS = ? AND matKhau COLLATE SQL_Latin1_General_CP1_CS_AS = ?";
        try (PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, tenTaiKhoan);
            statement.setString(2, matKhau);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new TaiKhoan(
                        resultSet.getString("idTaiKhoan"),
                        resultSet.getString("tenTaiKhoan"),
                        resultSet.getString("matKhau"),
                        resultSet.getTimestamp("ngayTao").toLocalDateTime()
                    );
                }
            }
        }
        return null;
    }
    public boolean kiemTraTenDangNhapTonTai(String tenDangNhap) {
        String sql = "SELECT 1 FROM TaiKhoan WHERE tenTaiKhoan = ?";
        try (Connection con = ConnectDB.getConnection(); 
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, tenDangNhap);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); 

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


}