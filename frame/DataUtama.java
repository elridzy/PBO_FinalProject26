package frame;

// mengimpor library swing dan layout
import javax.swing.*;
import java.awt.*;

// panel untuk mengelola data utama
public class DataUtama extends JPanel {

    public DataUtama() {

        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));

        // membuat tab data utama
        JTabbedPane tab = new JTabbedPane();

        // tab customer
        tab.addTab("Customer", new CrudPanel<>(
                "Data Customer",
                controller.Customer.class,
                model.Customer.class,
                "idCustomer",

                new FieldConfig("Nama Customer", "namaCustomer", false),
                new FieldConfig("Nomor WhatsApp", "noWa", false)
        ));

        // tab editor
        tab.addTab("Editor", new CrudPanel<>(
                "Data Editor",
                controller.Editor.class,
                model.Editor.class,
                "idEditor",

                new FieldConfig("Nama Editor", "namaEditor", false),
                new FieldConfig("Nomor WhatsApp", "noWa", false),
                new FieldConfig("Username Instagram", "usernameIg", false)
        ));

        // tab kategori jasa
        tab.addTab("Kategori Jasa", new CrudPanel<>(
                "Data Kategori Jasa",
                controller.KategoriJasa.class,
                model.KategoriJasa.class,
                "idKategoriJasa",

                new FieldConfig("Nama Kategori", "namaKategori", false)
        ));

        // tab detail jasa
        tab.addTab("Detail Jasa", new CrudPanel<>(
                "Data Detail Jasa",
                controller.DetailJasa.class,
                model.DetailJasa.class,
                "idDetailJasa",

                FieldConfig.pilihan(
                        "Kategori Jasa",
                        "idKategoriJasa",
                        controller.KategoriJasa.class,
                        "idKategoriJasa",
                        "namaKategori"
                ),

                FieldConfig.pilihan(
                        "Editor",
                        "idEditor",
                        controller.Editor.class,
                        "idEditor",
                        "namaEditor"
                ),

                new FieldConfig("Nama Jasa", "namaJasa", false),
                new FieldConfig("Harga Jasa", "hargaJasa", true)
        ));

        add(tab, BorderLayout.CENTER);
    }
}