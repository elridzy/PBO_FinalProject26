// mengimpor class koneksi database dan dashboard GUI
import db_koneksi.DatabaseConnection;
import frame.Dashboard;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.sql.Connection;
import java.sql.SQLException;

// class utama aplikasi
public class Main {

    // method utama untuk menjalankan program
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        // mencoba menghubungkan aplikasi ke database
        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn != null) {
                System.out.println("koneksi database berhasil!");
                SwingUtilities.invokeLater(() -> {
                    Dashboard dashboard = new Dashboard();
                    dashboard.setVisible(true);
                });
            } else {
                System.out.println("koneksi database gagal!");
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(
                        null,
                        "Koneksi ke database gagal!\nPastikan service MariaDB/MySQL aktif dan konfigurasi di DatabaseConnection.java sudah benar.",
                        "Error Koneksi Database",
                        JOptionPane.ERROR_MESSAGE
                ));
            }
        } catch (SQLException e) {
            System.out.println("koneksi database gagal: " + e.getMessage());
        }
    }
}
