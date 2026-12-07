package db_koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// class untuk mengatur koneksi database
public class DatabaseConnection {

    // mengatur alamat database
    private static final String URL = "jdbc:mysql://localhost:3306/db_gui_sekilasrv";

    // mengatur username dan password database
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

    // menguji koneksi database
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {

            if (conn != null) {
                System.out.println("koneksi database berhasil");
            }

        } catch (SQLException e) {
            System.out.println("koneksi database gagal: " + e.getMessage());
        }
    }
}