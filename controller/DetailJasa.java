package controller;

import java.util.List;

// class untuk mengatur controller detail jasa
public class DetailJasa {

    // menambahkan data detail jasa
    public static boolean tambah(model.DetailJasa detail) {

        // mengambil data editor
        List<model.Editor> daftarEditor = Editor.tampil();

        // memeriksa ketersediaan editor
        if (daftarEditor == null || daftarEditor.isEmpty()) {
            return false;
        }

        // mengisi id editor secara otomatis
        detail.setIdEditor(daftarEditor.get(0).getIdEditor());

        return service.DetailJasa.tambah(detail);
    }

    // menampilkan seluruh data detail jasa
    public static List<model.DetailJasa> tampil() {
        return service.DetailJasa.tampil();
    }

    // mengubah data detail jasa
    public static boolean ubah(model.DetailJasa detail) {

        // mengambil data editor
        List<model.Editor> daftarEditor = Editor.tampil();

        // memeriksa ketersediaan editor
        if (daftarEditor == null || daftarEditor.isEmpty()) {
            return false;
        }

        // mengisi id editor secara otomatis
        detail.setIdEditor(daftarEditor.get(0).getIdEditor());

        return service.DetailJasa.ubah(detail);
    }

    // menghapus data detail jasa
    public static boolean hapus(int idDetailJasa) {
        return service.DetailJasa.hapus(idDetailJasa);
    }
}