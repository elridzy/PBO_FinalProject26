package service;

import java.util.List;

// class untuk mengatur layanan pemesanan
public class Pemesanan {

    // menambahkan data pemesanan
    public static boolean tambah(model.Pemesanan pemesanan) {
        return crud.Pemesanan.tambah(pemesanan);
    }

    // menambahkan pemesanan dan mengambil id yang terbentuk
    public static int tambahDanAmbilId(model.Pemesanan pemesanan) {
        return crud.Pemesanan.tambahDanAmbilId(pemesanan);
    }

    // menampilkan seluruh data pemesanan
    public static List<model.Pemesanan> tampil() {
        return crud.Pemesanan.tampil();
    }

    // mengubah data pemesanan
    public static boolean ubah(model.Pemesanan pemesanan) {
        return crud.Pemesanan.ubah(pemesanan);
    }

    // menghapus data pemesanan
    public static boolean hapus(int idPemesanan) {
        return crud.Pemesanan.hapus(idPemesanan);
    }
}