package frame;

// mengimpor library swing dan layout
import javax.swing.*;
import java.awt.*;

// class dashboard sebagai halaman utama aplikasi
public class Dashboard extends JFrame {

    // mengatur warna aplikasi
    private final Color background = new Color(245, 247, 250);
    private final Color biru = new Color(24, 119, 242);
    private final Color teks = new Color(40, 45, 55);

    // mengatur navigasi halaman
    private CardLayout cardLayout;
    private JPanel konten;
    private JPanel statistik;
    private JButton tombolAktif;

    public Dashboard() {

        setTitle("sekilasrv");
        setSize(1100, 700);
        setMinimumSize(new Dimension(650, 450));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // membuat navbar sebelah kiri
        JPanel navbar = new JPanel();

        navbar.setPreferredSize(new Dimension(220, 0));
        navbar.setBackground(Color.WHITE);
        navbar.setLayout(new BoxLayout(navbar, BoxLayout.Y_AXIS));

        navbar.setBorder(BorderFactory.createEmptyBorder(
                25, 15, 20, 15
        ));

        // membuat logo
        JLabel logo = new JLabel("sekilasrv");

        logo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        logo.setForeground(biru);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // membuat label menu
        JLabel menu = new JLabel("MENU");

        menu.setFont(new Font("Segoe UI", Font.BOLD, 12));
        menu.setForeground(Color.GRAY);
        menu.setAlignmentX(Component.LEFT_ALIGNMENT);

        navbar.add(logo);
        navbar.add(Box.createVerticalStrut(35));
        navbar.add(menu);
        navbar.add(Box.createVerticalStrut(15));

        // membuat tombol navigasi
        JButton dashboard = tombolMenu("Dashboard");
        JButton dataUtama = tombolMenu("Data Utama");
        JButton transaksi = tombolMenu("Transaksi");
        JButton laporan = tombolMenu("Laporan");

        navbar.add(dashboard);
        navbar.add(Box.createVerticalStrut(8));
        navbar.add(dataUtama);
        navbar.add(Box.createVerticalStrut(8));
        navbar.add(transaksi);
        navbar.add(Box.createVerticalStrut(8));
        navbar.add(laporan);

        add(navbar, BorderLayout.WEST);

        // membuat area konten menggunakan card layout
        cardLayout = new CardLayout();

        konten = new JPanel(cardLayout);
        konten.setBackground(background);

        // menambahkan halaman ke dalam card layout
        konten.add(halamanDashboard(), "dashboard");
        konten.add(new DataUtama(), "dataUtama");
        konten.add(new Transaksi(), "transaksi");
        konten.add(new Laporan(), "laporan");

        add(konten, BorderLayout.CENTER);

        // mengatur aksi tombol navigasi
        dashboard.addActionListener(e ->
                pindahHalaman("dashboard", dashboard));

        dataUtama.addActionListener(e ->
                pindahHalaman("dataUtama", dataUtama));

        transaksi.addActionListener(e ->
                pindahHalaman("transaksi", transaksi));

        laporan.addActionListener(e ->
                pindahHalaman("laporan", laporan));

        // menampilkan dashboard pertama kali
        pindahHalaman("dashboard", dashboard);
    }

    // membuat halaman dashboard
    private JPanel halamanDashboard() {

        JPanel halaman = new JPanel(new BorderLayout(15, 20));

        halaman.setBackground(background);

        halaman.setBorder(BorderFactory.createEmptyBorder(
                30, 30, 30, 30
        ));

        // membuat judul dan subjudul
        JLabel judul = new JLabel("Dashboard");

        judul.setFont(new Font("Segoe UI", Font.BOLD, 28));
        judul.setForeground(teks);

        JLabel subjudul = new JLabel(
                "Sistem Pengelolaan Jasa Editing"
        );

        subjudul.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subjudul.setForeground(Color.GRAY);

        JPanel teksHeader = new JPanel(
                new GridLayout(2, 1, 0, 5)
        );

        teksHeader.setBackground(background);
        teksHeader.add(judul);
        teksHeader.add(subjudul);

        // membuat tombol refresh
        JButton refresh = new JButton("Refresh");

        refresh.setFont(new Font("Segoe UI", Font.BOLD, 13));
        refresh.setBackground(biru);
        refresh.setForeground(Color.WHITE);
        refresh.setFocusPainted(false);
        refresh.setBorderPainted(false);
        refresh.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refresh.setPreferredSize(new Dimension(100, 35));

        JPanel panelRefresh = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        panelRefresh.setBackground(background);
        panelRefresh.add(refresh);

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(background);
        header.add(teksHeader, BorderLayout.WEST);
        header.add(panelRefresh, BorderLayout.EAST);

        // membuat panel statistik
        statistik = new JPanel();

        statistik.setBackground(background);
        statistik.setLayout(new GridLayout(2, 4, 15, 15));

        isiStatistik();

        // mengatur ulang kartu ketika ukuran panel berubah
        statistik.addComponentListener(new java.awt.event.ComponentAdapter() {

            @Override
            public void componentResized(
                    java.awt.event.ComponentEvent e) {

                isiStatistik();
            }
        });

        // menjalankan refresh statistik
        refresh.addActionListener(e -> refreshStatistik());

        halaman.add(header, BorderLayout.NORTH);
        halaman.add(statistik, BorderLayout.CENTER);

        return halaman;
    }

    // mengisi kartu statistik
    private void isiStatistik() {

        if (statistik == null) {
            return;
        }

        statistik.removeAll();

        // menyesuaikan jumlah kolom dengan lebar panel
        int lebar = statistik.getWidth();

        int kolom;

        if (lebar >= 850) {
            kolom = 4;
        } else if (lebar >= 600) {
            kolom = 3;
        } else {
            kolom = 2;
        }

        // mengatur jumlah baris berdasarkan jumlah data
        int baris = (int) Math.ceil(8.0 / kolom);

        statistik.setLayout(
                new GridLayout(baris, kolom, 15, 15)
        );

        // mengatur ukuran teks berdasarkan lebar panel
        int ukuranAngka;
        int ukuranLabel;

        if (lebar >= 850) {
            ukuranAngka = 28;
            ukuranLabel = 14;
        } else if (lebar >= 600) {
            ukuranAngka = 25;
            ukuranLabel = 13;
        } else {
            ukuranAngka = 21;
            ukuranLabel = 11;
        }

        // mengambil jumlah data dari controller
        tambahStatistik(
                "Customer",
                controller.Customer.tampil().size(),
                ukuranAngka,
                ukuranLabel
        );

        tambahStatistik(
                "Editor",
                controller.Editor.tampil().size(),
                ukuranAngka,
                ukuranLabel
        );

        tambahStatistik(
                "Kategori Jasa",
                controller.KategoriJasa.tampil().size(),
                ukuranAngka,
                ukuranLabel
        );

        tambahStatistik(
                "Detail Jasa",
                controller.DetailJasa.tampil().size(),
                ukuranAngka,
                ukuranLabel
        );

        tambahStatistik(
                "Pemesanan",
                controller.Pemesanan.tampil().size(),
                ukuranAngka,
                ukuranLabel
        );

        tambahStatistik(
                "Detail Pemesanan",
                controller.DetailPemesanan.tampil().size(),
                ukuranAngka,
                ukuranLabel
        );

        tambahStatistik(
                "Pembayaran",
                controller.Pembayaran.tampil().size(),
                ukuranAngka,
                ukuranLabel
        );

        tambahStatistik(
                "Ulasan",
                controller.Ulasan.tampil().size(),
                ukuranAngka,
                ukuranLabel
        );

        statistik.revalidate();
        statistik.repaint();
    }

    // memperbarui statistik
    private void refreshStatistik() {
        isiStatistik();
    }

    // membuat kartu statistik
    private void tambahStatistik(
            String nama,
            int jumlah,
            int ukuranAngka,
            int ukuranLabel) {

        JPanel kartu = new JPanel(
                new GridLayout(2, 1, 0, 8)
        );

        kartu.setBackground(Color.WHITE);

        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 237)
                ),
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        ));

        // membuat angka statistik
        JLabel angka = new JLabel(String.valueOf(jumlah));

        angka.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                ukuranAngka
        ));

        angka.setForeground(biru);
        angka.setHorizontalAlignment(SwingConstants.CENTER);

        // membuat nama statistik
        JLabel label = new JLabel(
                "<html><center>" + nama + "</center></html>"
        );

        label.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                ukuranLabel
        ));

        label.setForeground(teks);
        label.setHorizontalAlignment(SwingConstants.CENTER);

        kartu.add(angka);
        kartu.add(label);

        statistik.add(kartu);
    }

    // membuat tombol navbar
    private JButton tombolMenu(String nama) {

        JButton button = new JButton(nama);

        button.setMaximumSize(new Dimension(190, 42));
        button.setPreferredSize(new Dimension(190, 42));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                14
        ));

        button.setBackground(Color.WHITE);
        button.setForeground(teks);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // berpindah halaman
    private void pindahHalaman(String nama, JButton tombol) {

        cardLayout.show(konten, nama);

        // memperbarui statistik saat kembali ke dashboard
        if (nama.equals("dashboard")) {
            refreshStatistik();
        }

        // mengatur tombol aktif
        if (tombolAktif != null) {

            tombolAktif.setBackground(Color.WHITE);
            tombolAktif.setForeground(teks);
        }

        tombol.setBackground(biru);
        tombol.setForeground(Color.WHITE);

        tombolAktif = tombol;
    }
}