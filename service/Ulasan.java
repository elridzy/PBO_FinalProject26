package service;

import java.util.List;

// class untuk mengatur layanan ulasan
public class Ulasan {

    // menambahkan data ulasan
    public static boolean tambah(model.Ulasan ulasan) {
        return crud.Ulasan.tambah(ulasan);
    }

    // menampilkan seluruh data ulasan
    public static List<model.Ulasan> tampil() {
        return crud.Ulasan.tampil();
    }

    // mengubah data ulasan
    public static boolean ubah(model.Ulasan ulasan) {
        return crud.Ulasan.ubah(ulasan);
    }

    // menghapus data ulasan
    public static boolean hapus(int idUlasan) {
        return crud.Ulasan.hapus(idUlasan);
    }
}