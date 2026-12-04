package service;

// mengimpor library collection
import java.util.List;

// class untuk mengatur proses data editor
public class Editor {

    // memvalidasi dan menambahkan data editor
    public static boolean tambah(model.Editor editor) {

        if (editor == null) {
            return false;
        }

        if (editor.getUsername() == null
                || editor.getUsername().trim().isEmpty()
                || editor.getNoWa() == null
                || editor.getNoWa().trim().isEmpty()) {
            return false;
        }

        return crud.Editor.tambah(editor);
    }

    // menampilkan seluruh data editor
    public static List<model.Editor> tampil() {
        return crud.Editor.tampil();
    }

    // memvalidasi dan mengubah data editor
    public static boolean ubah(model.Editor editor) {

        if (editor == null || editor.getIdEditor() <= 0) {
            return false;
        }

        if (editor.getUsername() == null
                || editor.getUsername().trim().isEmpty()
                || editor.getNoWa() == null
                || editor.getNoWa().trim().isEmpty()) {
            return false;
        }

        return crud.Editor.ubah(editor);
    }

    // memvalidasi dan menghapus data editor
    public static boolean hapus(int idEditor) {

        if (idEditor <= 0) {
            return false;
        }

        return crud.Editor.hapus(idEditor);
    }
}