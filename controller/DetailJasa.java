package controller;

// mengimpor library collection
import java.util.List;

// class untuk mengatur penghubung frame dan service detail jasa
public class DetailJasa {

    // menambahkan data detail jasa
    public static boolean tambah(model.DetailJasa detailJasa) {
        return service.DetailJasa.tambah(detailJasa);
    }

    // menampilkan seluruh data detail jasa
    public static List<model.DetailJasa> tampil() {
        return service.DetailJasa.tampil();
    }

    // mengubah data detail jasa
    public static boolean ubah(model.DetailJasa detailJasa) {
        return service.DetailJasa.ubah(detailJasa);
    }

    // menghapus data detail jasa berdasarkan id
    public static boolean hapus(int idDetailJasa) {
        return service.DetailJasa.hapus(idDetailJasa);
    }
}