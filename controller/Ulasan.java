package controller;

import java.util.List;

// class untuk mengatur controller ulasan
public class Ulasan {

    // menambahkan data ulasan
    public static boolean tambah(model.Ulasan ulasan) {
        return service.Ulasan.tambah(ulasan);
    }

    // menampilkan seluruh data ulasan
    public static List<model.Ulasan> tampil() {
        return service.Ulasan.tampil();
    }

    // mengubah data ulasan
    public static boolean ubah(model.Ulasan ulasan) {
        return service.Ulasan.ubah(ulasan);
    }

    // menghapus data ulasan
    public static boolean hapus(int idUlasan) {
        return service.Ulasan.hapus(idUlasan);
    }
}