package controller;

import java.util.List;

// class untuk mengatur controller pemesanan
public class Pemesanan {

    // menambahkan data pemesanan
    public static boolean tambah(model.Pemesanan pemesanan) {
        return service.Pemesanan.tambah(pemesanan);
    }

    // menambahkan pemesanan dan mengambil id yang terbentuk
    public static int tambahDanAmbilId(model.Pemesanan pemesanan) {
        return service.Pemesanan.tambahDanAmbilId(pemesanan);
    }

    // menampilkan seluruh data pemesanan
    public static List<model.Pemesanan> tampil() {
        return service.Pemesanan.tampil();
    }

    // mengubah data pemesanan
    public static boolean ubah(model.Pemesanan pemesanan) {
        return service.Pemesanan.ubah(pemesanan);
    }

    // menghapus data pemesanan
    public static boolean hapus(int idPemesanan) {
        return service.Pemesanan.hapus(idPemesanan);
    }
}