package connectDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDB {
    private static Connection con = null;
    private static ConnectDB instance = null;
    
    private ConnectDB() {
        // Private constructor để ngăn việc tạo instance từ bên ngoài
    }
    
    public static ConnectDB getInstance() {
        if (instance == null) {
            instance = new ConnectDB();
        }
        return instance;
    }
    
    public static void connect() throws SQLException {
        if (con == null || con.isClosed()) {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=QuanLyKhachSanMiLoNg";
            String user = "sa";
            String password = "sapassword";
            con = DriverManager.getConnection(url, user, password);
        }
    }
    
    public static void disconnect() {
        if (con != null) {
            try {
                con.close();
                con = null;
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static Connection getConnection() throws SQLException {
        if (con == null || con.isClosed()) {
            connect();
        }
        return con;
    }
}