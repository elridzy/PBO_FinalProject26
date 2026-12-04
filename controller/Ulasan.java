package controller;

// mengimpor library collection
import java.util.List;

// class untuk mengatur penghubung frame dan service ulasan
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

    // menghapus data ulasan berdasarkan id
    public static boolean hapus(int idUlasan) {
        return service.Ulasan.hapus(idUlasan);
    }
}