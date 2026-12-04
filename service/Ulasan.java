package service;

// mengimpor library collection
import java.util.List;

// class untuk mengatur proses data ulasan
public class Ulasan {

    // memvalidasi dan menambahkan data ulasan
    public static boolean tambah(model.Ulasan ulasan) {

        if (ulasan == null) {
            return false;
        }

        if (ulasan.getIdPemesanan() <= 0
                || ulasan.getRating() < 1
                || ulasan.getRating() > 5) {
            return false;
        }

        return crud.Ulasan.tambah(ulasan);
    }

    // menampilkan seluruh data ulasan
    public static List<model.Ulasan> tampil() {
        return crud.Ulasan.tampil();
    }

    // memvalidasi dan mengubah data ulasan
    public static boolean ubah(model.Ulasan ulasan) {

        if (ulasan == null || ulasan.getIdUlasan() <= 0) {
            return false;
        }

        if (ulasan.getIdPemesanan() <= 0
                || ulasan.getRating() < 1
                || ulasan.getRating() > 5) {
            return false;
        }

        return crud.Ulasan.ubah(ulasan);
    }

    // memvalidasi dan menghapus data ulasan
    public static boolean hapus(int idUlasan) {

        if (idUlasan <= 0) {
            return false;
        }

        return crud.Ulasan.hapus(idUlasan);
    }
}