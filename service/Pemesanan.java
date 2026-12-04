package service;

// mengimpor library collection
import java.util.List;

// class untuk mengatur proses data pemesanan
public class Pemesanan {

    // memvalidasi dan menambahkan data pemesanan
    public static boolean tambah(model.Pemesanan pemesanan) {

        if (pemesanan == null) {
            return false;
        }

        if (pemesanan.getIdCustomer() <= 0
                || pemesanan.getTotalHarga() <= 0
                || pemesanan.getStatusPemesanan() == null
                || pemesanan.getStatusPemesanan().trim().isEmpty()) {
            return false;
        }

        return crud.Pemesanan.tambah(pemesanan);
    }

    // menampilkan seluruh data pemesanan
    public static List<model.Pemesanan> tampil() {
        return crud.Pemesanan.tampil();
    }

    // memvalidasi dan mengubah data pemesanan
    public static boolean ubah(model.Pemesanan pemesanan) {

        if (pemesanan == null || pemesanan.getIdPemesanan() <= 0) {
            return false;
        }

        if (pemesanan.getIdCustomer() <= 0
                || pemesanan.getTotalHarga() <= 0
                || pemesanan.getStatusPemesanan() == null
                || pemesanan.getStatusPemesanan().trim().isEmpty()) {
            return false;
        }

        return crud.Pemesanan.ubah(pemesanan);
    }

    // memvalidasi dan menghapus data pemesanan
    public static boolean hapus(int idPemesanan) {

        if (idPemesanan <= 0) {
            return false;
        }

        return crud.Pemesanan.hapus(idPemesanan);
    }
}