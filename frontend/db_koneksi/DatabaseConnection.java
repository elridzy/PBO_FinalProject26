package frontend.db_koneksi;

// mengimpor library untuk koneksi database
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// class untuk mengatur koneksi database
public class DatabaseConnection {

    // konfigurasi database mysql
    private static final String URL = "jdbc:mysql://localhost:3306/db_gui_sekilasrv";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // membuat koneksi ke database
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("koneksi database gagal: " + e.getMessage());
            return null;
        }
    }
}