// mengimpor class dashboard
import frame.Dashboard;

// class utama untuk menjalankan aplikasi
public class Main {

    public static void main(String[] args) {

        // menjalankan aplikasi melalui event dispatch thread
        javax.swing.SwingUtilities.invokeLater(() -> {

            // menampilkan halaman dashboard
            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);

        });
    }
}