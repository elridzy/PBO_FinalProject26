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

        // tab pembayaran
        tab.addTab("Pembayaran", new CrudPanel<>(
                "Data Pembayaran",
                controller.Pembayaran.class,
                model.Pembayaran.class,
                "idPembayaran",

                FieldConfig.pilihanPemesanan(),

                new FieldConfig(
                        "Jumlah Pembayaran",
                        "jumlahPembayaran",
                        true
                ),

                FieldConfig.pilihanTetap(
                        "Status Pembayaran",
                        "statusPembayaran",
                        "belum dibayar",
                        "sudah dibayar"
                )
        ));

        // tab ulasan
        tab.addTab("Ulasan", new CrudPanel<>(
                "Data Ulasan",
                controller.Ulasan.class,
                model.Ulasan.class,
                "idUlasan",

                FieldConfig.pilihan(
                        "Detail Pemesanan",
                        "idDetailPemesanan",
                        controller.DetailPemesanan.class,
                        "idDetailPemesanan",
                        "idDetailPemesanan"
                ),

                new FieldConfig("Rating", "rating", true),
                new FieldConfig("Komentar", "komentar", false)
        ));

        add(tab, BorderLayout.CENTER);
    }
}