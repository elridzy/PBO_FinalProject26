package controller;

import java.util.List;

// class untuk mengatur proses data editor
public class Editor {

    // menambahkan data editor dengan batas maksimal satu data
    public static boolean tambah(model.Editor editor) {

        // memeriksa apakah data editor sudah tersedia
        List<model.Editor> dataEditor = service.Editor.tampil();

        // menolak penambahan jika sudah ada satu editor
        if (dataEditor != null && !dataEditor.isEmpty()) {
            return false;
        }

        // menambahkan data editor jika belum ada
        return service.Editor.tambah(editor);
    }

    // menampilkan seluruh data editor
    public static List<model.Editor> tampil() {
        return service.Editor.tampil();
    }

    // mengubah data editor
    public static boolean ubah(model.Editor editor) {
        return service.Editor.ubah(editor);
    }

    // menghapus data editor
    public static boolean hapus(int id_editor) {
        return service.Editor.hapus(id_editor);
    }
}