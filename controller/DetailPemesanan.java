package controller;

// mengimpor library collection
import java.util.List;

// class untuk mengatur penghubung frame dan service detail pemesanan
public class DetailPemesanan {

    // menambahkan data detail pemesanan
    public static boolean tambah(model.DetailPemesanan detailPemesanan) {
        return service.DetailPemesanan.tambah(detailPemesanan);
    }

    // menampilkan seluruh data detail pemesanan
    public static List<model.DetailPemesanan> tampil() {
        return service.DetailPemesanan.tampil();
    }

    // mengubah data detail pemesanan
    public static boolean ubah(model.DetailPemesanan detailPemesanan) {
        return service.DetailPemesanan.ubah(detailPemesanan);
    }

    // menghapus data detail pemesanan berdasarkan id
    public static boolean hapus(int idDetailPemesanan) {
        return service.DetailPemesanan.hapus(idDetailPemesanan);
    }
}