package service;

import java.util.List;

// class untuk mengatur layanan detail pemesanan
public class DetailPemesanan {

    // menambahkan data detail pemesanan
    public static boolean tambah(model.DetailPemesanan detail) {
        return crud.DetailPemesanan.tambah(detail);
    }

    // menampilkan seluruh data detail pemesanan
    public static List<model.DetailPemesanan> tampil() {
        return crud.DetailPemesanan.tampil();
    }

    // menampilkan detail berdasarkan id pemesanan
    public static List<model.DetailPemesanan> tampilBerdasarkanPemesanan(int idPemesanan) {
        return crud.DetailPemesanan.tampilBerdasarkanPemesanan(idPemesanan);
    }

    // mengubah data detail pemesanan
    public static boolean ubah(model.DetailPemesanan detail) {
        return crud.DetailPemesanan.ubah(detail);
    }

    // menghapus data detail pemesanan
    public static boolean hapus(int idDetailPemesanan) {
        return crud.DetailPemesanan.hapus(idDetailPemesanan);
    }
}