package frame;

// mengimpor library swing dan layout
import javax.swing.*;
import java.awt.*;

// panel untuk mengelola data laporan
public class Laporan extends JPanel {

    public Laporan() {

        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));

        JTabbedPane tab = new JTabbedPane();

        // tab ulasan
        tab.addTab("Ulasan", new CrudPanel<>(
                "Data Ulasan",
                controller.Ulasan.class,
                model.Ulasan.class,
                "idUlasan",
                FieldConfig.pilihanDetailPemesanan(),
                FieldConfig.pilihanTetap(
                        "Rating",
                        "rating",
                        "1",
                        "2",
                        "3",
                        "4",
                        "5"
                ),
                new FieldConfig("Komentar", "komentar", false)
        ));

        add(tab, BorderLayout.CENTER);
    }
}