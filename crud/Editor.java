package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud editor
public class Editor {

    // menambahkan data editor
    public static boolean tambah(model.Editor editor) {
        String sql = "insert into editor (nama_editor, no_wa, username_ig) "
                   + "values (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, editor.getNamaEditor());
            ps.setString(2, editor.getNoWa());
            ps.setString(3, editor.getUsernameIg());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menambahkan editor: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data editor
    public static List<model.Editor> tampil() {
        List<model.Editor> daftar = new ArrayList<>();
        String sql = "select * from editor order by id_editor";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                daftar.add(new model.Editor(
                    rs.getInt("id_editor"),
                    rs.getString("nama_editor"),
                    rs.getString("no_wa"),
                    rs.getString("username_ig")
                ));
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan editor: " + e.getMessage());
        }

        return daftar;
    }

    // mengubah data editor
    public static boolean ubah(model.Editor editor) {
        String sql = "update editor set nama_editor = ?, no_wa = ?, "
                   + "username_ig = ? where id_editor = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, editor.getNamaEditor());
            ps.setString(2, editor.getNoWa());
            ps.setString(3, editor.getUsernameIg());
            ps.setInt(4, editor.getIdEditor());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal mengubah editor: " + e.getMessage());
            return false;
        }
    }

    // menghapus data editor
    public static boolean hapus(int idEditor) {
        String sql = "delete from editor where id_editor = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEditor);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menghapus editor: " + e.getMessage());
            return false;
        }
    }
}