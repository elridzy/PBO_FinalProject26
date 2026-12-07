package service;

import java.util.List;

// class untuk mengatur layanan editor
public class Editor {

    // menambahkan data editor
    public static boolean tambah(model.Editor editor) {
        return crud.Editor.tambah(editor);
    }

    // menampilkan seluruh data editor
    public static List<model.Editor> tampil() {
        return crud.Editor.tampil();
    }

    // mengubah data editor
    public static boolean ubah(model.Editor editor) {
        return crud.Editor.ubah(editor);
    }

    // menghapus data editor
    public static boolean hapus(int idEditor) {
        return crud.Editor.hapus(idEditor);
    }
}