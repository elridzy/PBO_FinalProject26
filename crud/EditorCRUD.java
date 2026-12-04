package crud;

// mengimpor class database dan model editor
import db_koneksi.DatabaseConnection;
import model.Editor;

// mengimpor library sql dan collection
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur operasi crud editor
public class EditorCRUD {

    // menambahkan data editor
    public static boolean tambah(Editor editor) {
        String sql = "insert into editor (username, no_wa, username_ig) "
                + "values (?, ?, ?)";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setString(1, editor.getUsername());
                ps.setString(2, editor.getNoWa());
                ps.setString(3, editor.getUsernameIg());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menambahkan editor: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data editor
    public static List<Editor> tampil() {
        List<Editor> daftarEditor = new ArrayList<>();

        String sql = "select * from editor";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return daftarEditor;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Editor editor = new Editor();

                    editor.setIdEditor(rs.getInt("id_editor"));
                    editor.setUsername(rs.getString("username"));
                    editor.setNoWa(rs.getString("no_wa"));
                    editor.setUsernameIg(rs.getString("username_ig"));

                    daftarEditor.add(editor);
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan editor: " + e.getMessage());
        }

        return daftarEditor;
    }

    // mengubah data editor
    public static boolean ubah(Editor editor) {
        String sql = "update editor set username = ?, no_wa = ?, "
                + "username_ig = ? where id_editor = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setString(1, editor.getUsername());
                ps.setString(2, editor.getNoWa());
                ps.setString(3, editor.getUsernameIg());
                ps.setInt(4, editor.getIdEditor());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal mengubah editor: " + e.getMessage());
            return false;
        }
    }

    // menghapus data editor berdasarkan id
    public static boolean hapus(int idEditor) {
        String sql = "delete from editor where id_editor = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, idEditor);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menghapus editor: " + e.getMessage());
            return false;
        }
    }
}