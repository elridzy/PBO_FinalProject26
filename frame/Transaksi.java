package frame;

// mengimpor library swing dan layout
import javax.swing.*;
import java.awt.*;

// panel untuk mengelola data transaksi
public class Transaksi extends JPanel {

    public Transaksi() {

        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));

        // membuat tab transaksi
        JTabbedPane tab = new JTabbedPane();

        // tab pemesanan
        tab.addTab("Pemesanan", new CrudPanel<>(
                "Data Pemesanan",
                controller.Pemesanan.class,
                model.Pemesanan.class,
                "idPemesanan",

                FieldConfig.pilihanPemesananCustomer(
                        controller.Customer.class,
                        "idCustomer",
                        "namaCustomer"
                ),

                FieldConfig.pilihanTetap(
                        "Status Pemesanan",
                        "statusPemesanan",
                        "menunggu balasan",
                        "ditolak",
                        "sedang dikerjakan",
                        "selesai"
                )
        ));

        // tab detail pemesanan
        tab.addTab("Detail Pemesanan", new CrudPanel<>(
                "Data Detail Pemesanan",
                controller.DetailPemesanan.class,
                model.DetailPemesanan.class,
                "idDetailPemesanan",

                FieldConfig.pilihanPemesanan(),

                FieldConfig.pilihan(
                        "Kategori Jasa",
                        "idKategoriJasa",
                        controller.KategoriJasa.class,
                        "idKategoriJasa",
                        "namaKategori"
                ),

                FieldConfig.pilihan(
                        "Nama Jasa",
                        "idDetailJasa",
                        controller.DetailJasa.class,
                        "idDetailJasa",
                        "namaJasa"
                ),

                new FieldConfig("Jumlah Jasa", "jumlahJasa", true),
                new FieldConfig("Harga per 1 Jasa", "hargaJasa", true),
                new FieldConfig("Total Harga Jasa", "subtotal", true)
        ));

        // tab pembayaran
        tab.addTab("Pembayaran", new CrudPanel<>(
                "Data Pembayaran",
                controller.Pembayaran.class,
                model.Pembayaran.class,
                "idPembayaran",

                FieldConfig.pilihanPemesanan(),

                new FieldConfig("Jumlah Pembayaran", "jumlahPembayaran", true),

                FieldConfig.pilihanTetap(
                        "Status Pembayaran",
                        "statusPembayaran",
                        "belum dibayar",
                        "sudah dibayar"
                )
        ));

        add(tab, BorderLayout.CENTER);
    }
}