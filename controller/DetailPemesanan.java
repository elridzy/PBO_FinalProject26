package controller;

import java.util.List;

// class untuk mengatur controller detail pemesanan
public class DetailPemesanan {

    // menambahkan data detail pemesanan
    public static boolean tambah(model.DetailPemesanan detail) {
        return service.DetailPemesanan.tambah(detail);
    }

    // menampilkan seluruh data detail pemesanan
    public static List<model.DetailPemesanan> tampil() {
        return service.DetailPemesanan.tampil();
    }

    // menampilkan detail berdasarkan id pemesanan
    public static List<model.DetailPemesanan> tampilBerdasarkanPemesanan(int idPemesanan) {
        return service.DetailPemesanan.tampilBerdasarkanPemesanan(idPemesanan);
    }

    // mengubah data detail pemesanan
    public static boolean ubah(model.DetailPemesanan detail) {
        return service.DetailPemesanan.ubah(detail);
    }

    // menghapus data detail pemesanan
    public static boolean hapus(int idDetailPemesanan) {
        return service.DetailPemesanan.hapus(idDetailPemesanan);
    }
}