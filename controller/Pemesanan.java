package controller;

// mengimpor library collection
import java.util.List;

// class untuk mengatur penghubung frame dan service pemesanan
public class Pemesanan {

    // menambahkan data pemesanan
    public static boolean tambah(model.Pemesanan pemesanan) {
        return service.Pemesanan.tambah(pemesanan);
    }

    // menampilkan seluruh data pemesanan
    public static List<model.Pemesanan> tampil() {
        return service.Pemesanan.tampil();
    }

    // mengubah data pemesanan
    public static boolean ubah(model.Pemesanan pemesanan) {
        return service.Pemesanan.ubah(pemesanan);
    }

    // menghapus data pemesanan berdasarkan id
    public static boolean hapus(int idPemesanan) {
        return service.Pemesanan.hapus(idPemesanan);
    }
}