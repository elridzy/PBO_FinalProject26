package controller;

// mengimpor library collection
import java.util.List;

// class untuk mengatur penghubung frame dan service editor
public class Editor {

    // menambahkan data editor
    public static boolean tambah(model.Editor editor) {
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

    // menghapus data editor berdasarkan id
    public static boolean hapus(int idEditor) {
        return service.Editor.hapus(idEditor);
    }
}