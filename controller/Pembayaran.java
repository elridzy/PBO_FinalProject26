package controller;

import java.util.List;

// class untuk mengatur controller pembayaran
public class Pembayaran {

    // menambahkan data pembayaran
    public static boolean tambah(model.Pembayaran pembayaran) {
        return service.Pembayaran.tambah(pembayaran);
    }

    // menampilkan seluruh data pembayaran
    public static List<model.Pembayaran> tampil() {
        return service.Pembayaran.tampil();
    }

    // mengubah data pembayaran
    public static boolean ubah(model.Pembayaran pembayaran) {
        return service.Pembayaran.ubah(pembayaran);
    }

    // menghapus data pembayaran
    public static boolean hapus(int idPembayaran) {
        return service.Pembayaran.hapus(idPembayaran);
    }
}