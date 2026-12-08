package frame;

// mengimpor library swing dan layout
import javax.swing.*;
import java.awt.*;

// panel untuk mengelola data laporan
public class Laporan extends JPanel {

    public Laporan() {

        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));

        // membuat tab laporan
        JTabbedPane tab = new JTabbedPane();

        // tab ulasan
        tab.addTab("Ulasan", new CrudPanel<>(
                "Data Ulasan",
                controller.Ulasan.class,
                model.Ulasan.class,
                "idUlasan",

                // memilih pemesanan berdasarkan nama customer
                FieldConfig.pilihanPemesanan(),

                // memilih rating dari 1 sampai 5
                FieldConfig.pilihanTetap(
                        "Rating",
                        "rating",
                        "1", "2", "3", "4", "5"
                ),

                // mengisi komentar ulasan
                new FieldConfig("Komentar", "komentar", false)
        ));

        add(tab, BorderLayout.CENTER);
    }
}