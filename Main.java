// mengimpor class koneksi database
import frontend.db_koneksi.DatabaseConnection;

// class utama aplikasi
public class Main {

    // method utama untuk menjalankan program
    public static void main(String[] args) {

        // mencoba menghubungkan aplikasi ke database
        if (DatabaseConnection.getConnection() != null) {
            System.out.println("koneksi database berhasil!");
        } else {
            System.out.println("koneksi database gagal!");
        }
    }
}