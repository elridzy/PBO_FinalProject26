package frame;

// mengimpor library swing, tabel, layout, dan collection
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

// panel untuk mengelola data transaksi
public class Transaksi extends JPanel {

    // mengatur warna aplikasi
    private final Color background = new Color(245, 247, 250);
    private final Color biru = new Color(24, 119, 242);
    private final Color teks = new Color(40, 45, 55);
    private final Color garis = new Color(225, 230, 238);

    // menyimpan komponen form
    private JComboBox<model.Customer> comboCustomer;
    private JComboBox<model.KategoriJasa> comboKategori;
    private JComboBox<model.DetailJasa> comboJasa;
    private JComboBox<String> comboStatus;

    private JSpinner jumlahJasa;
    private JLabel labelTotal;

    // menyimpan model tabel
    private DefaultTableModel modelKeranjang;
    private DefaultTableModel modelPemesanan;
    private DefaultTableModel modelDetail;

    // menyimpan tabel
    private JTable tabelKeranjang;
    private JTable tabelPemesanan;

    // menyimpan jasa dan jumlah yang dipilih
    private final List<model.DetailJasa> daftarJasa =
            new ArrayList<>();

    private final List<Integer> daftarJumlah =
            new ArrayList<>();

    public Transaksi() {

        setLayout(new BorderLayout());
        setBackground(background);

        // membuat dua tab transaksi
        JTabbedPane tab = new JTabbedPane();

        tab.addTab("Pemesanan", halamanPemesanan());
        tab.addTab("Data Pemesanan", halamanDataPemesanan());

        add(tab, BorderLayout.CENTER);

        // memuat data awal
        muatCustomer();
        muatKategori();
        muatPemesanan();
    }

    // membuat halaman pemesanan
    private JPanel halamanPemesanan() {

        JPanel halaman = new JPanel(new BorderLayout(10, 10));
        halaman.setBackground(background);
        halaman.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        // membuat judul halaman
        JLabel judul = new JLabel("Tambah Pemesanan");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 20));
        judul.setForeground(teks);

        // membuat form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(garis),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 12);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // membuat pilihan customer
        comboCustomer = new JComboBox<>();
        comboCustomer.setPreferredSize(new Dimension(220, 30));

        // membuat pilihan kategori
        comboKategori = new JComboBox<>();
        comboKategori.setPreferredSize(new Dimension(220, 30));

        // membuat pilihan jasa
        comboJasa = new JComboBox<>();
        comboJasa.setPreferredSize(new Dimension(220, 30));

        // membuat input jumlah jasa
        jumlahJasa = new JSpinner(
                new SpinnerNumberModel(1, 1, 1000, 1));

        jumlahJasa.setPreferredSize(new Dimension(220, 30));

        // membuat pilihan status pemesanan
        comboStatus = new JComboBox<>(new String[]{
            "menunggu balasan",
            "ditolak",
            "sedang dikerjakan",
            "selesai"
        });

        comboStatus.setPreferredSize(new Dimension(220, 30));

        // menambahkan komponen ke form
        tambahForm(form, gbc, 0, "Nama Customer", comboCustomer);
        tambahForm(form, gbc, 1, "Kategori Jasa", comboKategori);
        tambahForm(form, gbc, 2, "Nama Jasa", comboJasa);
        tambahForm(form, gbc, 3, "Jumlah Jasa", jumlahJasa);
        tambahForm(form, gbc, 4, "Status Pemesanan", comboStatus);

        // membuat tombol tambah jasa
        JButton tambahJasa = tombol("Tambah Jasa");

        gbc.gridx = 1;
        gbc.gridy = 5;
        form.add(tambahJasa, gbc);

        // membuat panel form
        JPanel panelForm = new JPanel(new BorderLayout(5, 8));
        panelForm.setBackground(background);
        panelForm.add(judul, BorderLayout.NORTH);
        panelForm.add(form, BorderLayout.CENTER);

        // membuat tabel keranjang
        modelKeranjang = new DefaultTableModel(
                new String[]{"No", "Nama Jasa", "Jumlah", "Harga", "Subtotal"},
                0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelKeranjang = new JTable(modelKeranjang);
        aturTabel(tabelKeranjang);

        // membuat panel keranjang
        JPanel panelKeranjang = new JPanel(new BorderLayout(5, 8));
        panelKeranjang.setBackground(background);

        JLabel judulKeranjang = new JLabel("Daftar Jasa yang Dipesan");
        judulKeranjang.setFont(new Font("Segoe UI", Font.BOLD, 16));

        panelKeranjang.add(judulKeranjang, BorderLayout.NORTH);
        panelKeranjang.add(
                new JScrollPane(tabelKeranjang),
                BorderLayout.CENTER);

        // membuat tombol hapus jasa
        JButton hapusJasa = tombol("Hapus Jasa");

        JPanel panelHapus = new JPanel(
                new FlowLayout(FlowLayout.LEFT));

        panelHapus.setBackground(background);
        panelHapus.add(hapusJasa);

        panelKeranjang.add(panelHapus, BorderLayout.SOUTH);

        // membuat panel total dan tombol
        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBackground(Color.WHITE);
        panelBawah.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(garis),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)));

        labelTotal = new JLabel("Total Harga: Rp0");
        labelTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        labelTotal.setForeground(biru);

        JButton refresh = tombol("Muat Ulang");
        JButton simpan = tombol("Simpan Pemesanan");

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0));

        panelTombol.setBackground(Color.WHITE);
        panelTombol.add(refresh);
        panelTombol.add(simpan);

        panelBawah.add(labelTotal, BorderLayout.WEST);
        panelBawah.add(panelTombol, BorderLayout.EAST);

        // menggabungkan bagian halaman
        JPanel bagianAtas = new JPanel(new BorderLayout(10, 10));
        bagianAtas.setBackground(background);
        bagianAtas.add(panelForm, BorderLayout.NORTH);
        bagianAtas.add(panelKeranjang, BorderLayout.CENTER);

        halaman.add(bagianAtas, BorderLayout.CENTER);
        halaman.add(panelBawah, BorderLayout.SOUTH);

        // mengatur aksi tombol
        comboKategori.addActionListener(e -> muatJasa());
        tambahJasa.addActionListener(e -> tambahKeKeranjang());
        hapusJasa.addActionListener(e -> hapusDariKeranjang());
        simpan.addActionListener(e -> simpanPemesanan());
        refresh.addActionListener(e -> refreshForm());

        return halaman;
    }

    // membuat halaman data pemesanan
    private JPanel halamanDataPemesanan() {

        JPanel halaman = new JPanel(new BorderLayout(10, 10));
        halaman.setBackground(background);
        halaman.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        // membuat judul dan tombol refresh
        JLabel judul = new JLabel("Data Pemesanan");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JButton refresh = tombol("Muat Ulang");

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.setBackground(background);
        panelAtas.add(judul, BorderLayout.WEST);
        panelAtas.add(refresh, BorderLayout.EAST);

        // membuat tabel pemesanan
        modelPemesanan = new DefaultTableModel(
                new String[]{
                    "ID Pemesanan",
                    "Nama Customer",
                    "Total Harga",
                    "Status Pemesanan"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelPemesanan = new JTable(modelPemesanan);
        aturTabel(tabelPemesanan);

        // membuat tabel detail pemesanan
        modelDetail = new DefaultTableModel(
                new String[]{
                    "Kategori Jasa",
                    "Nama Jasa",
                    "Jumlah Jasa",
                    "Harga Jasa",
                    "Subtotal"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabelDetail = new JTable(modelDetail);
        aturTabel(tabelDetail);

        // membuat panel tabel pemesanan
        JPanel panelPemesanan = new JPanel(new BorderLayout(5, 8));
        panelPemesanan.setBackground(background);
        panelPemesanan.add(new JLabel("Daftar Pemesanan"), BorderLayout.NORTH);
        panelPemesanan.add(new JScrollPane(tabelPemesanan), BorderLayout.CENTER);

        // membuat panel tabel detail
        JPanel panelDetail = new JPanel(new BorderLayout(5, 8));
        panelDetail.setBackground(background);
        panelDetail.add(new JLabel("Detail Jasa Pemesanan"), BorderLayout.NORTH);
        panelDetail.add(new JScrollPane(tabelDetail), BorderLayout.CENTER);

        // menggabungkan tabel pemesanan dan detail
        JSplitPane pembagi = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                panelPemesanan,
                panelDetail);

        pembagi.setResizeWeight(0.55);
        pembagi.setDividerSize(8);
        pembagi.setBorder(null);

        halaman.add(panelAtas, BorderLayout.NORTH);
        halaman.add(pembagi, BorderLayout.CENTER);

        // menampilkan detail ketika pemesanan dipilih
        tabelPemesanan.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        pilihPemesanan();
                    }
                });

        // memuat ulang data
        refresh.addActionListener(e -> {
            muatPemesanan();
            modelDetail.setRowCount(0);
        });

        return halaman;
    }

    // menambahkan baris form
    private void tambahForm(
            JPanel panel,
            GridBagConstraints gbc,
            int baris,
            String label,
            JComponent input) {

        gbc.gridx = 0;
        gbc.gridy = baris;
        gbc.weightx = 0;

        JLabel teksLabel = new JLabel(label);
        teksLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        teksLabel.setForeground(teks);

        panel.add(teksLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(input, gbc);
    }

    // membuat tombol
    private JButton tombol(String nama) {

        JButton button = new JButton(nama);

        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(biru);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setMargin(new Insets(8, 14, 8, 14));

        return button;
    }

    // mengatur tampilan tabel
    private void aturTabel(JTable tabel) {

        tabel.setRowHeight(30);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabel.setForeground(teks);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setShowGrid(true);
        tabel.setGridColor(new Color(230, 234, 240));
        tabel.setFillsViewportHeight(true);

        tabel.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12));

        tabel.getTableHeader().setBackground(
                new Color(235, 241, 250));

        tabel.getTableHeader().setForeground(teks);
        tabel.getTableHeader().setReorderingAllowed(false);

        // meratakan isi tabel
        DefaultTableCellRenderer tengah =
                new DefaultTableCellRenderer();

        tengah.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tabel.getColumnCount(); i++) {
            tabel.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(tengah);
        }
    }

    // memuat data customer
    private void muatCustomer() {

        comboCustomer.removeAllItems();

        for (model.Customer customer : controller.Customer.tampil()) {
            comboCustomer.addItem(customer);
        }

        comboCustomer.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                if (value instanceof model.Customer) {
                    setText(((model.Customer) value).getNamaCustomer());
                }

                return this;
            }
        });
    }

    // memuat data kategori jasa
    private void muatKategori() {

        comboKategori.removeAllItems();

        for (model.KategoriJasa kategori :
                controller.KategoriJasa.tampil()) {

            comboKategori.addItem(kategori);
        }

        comboKategori.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                if (value instanceof model.KategoriJasa) {
                    setText(((model.KategoriJasa) value).getNamaKategori());
                }

                return this;
            }
        });

        muatJasa();
    }

    // memuat jasa berdasarkan kategori yang dipilih
    private void muatJasa() {

        if (comboJasa == null) {
            return;
        }

        comboJasa.removeAllItems();

        model.KategoriJasa kategori =
                (model.KategoriJasa) comboKategori.getSelectedItem();

        if (kategori == null) {
            return;
        }

        for (model.DetailJasa jasa : controller.DetailJasa.tampil()) {

            if (jasa.getIdKategoriJasa()
                    == kategori.getIdKategoriJasa()) {

                comboJasa.addItem(jasa);
            }
        }

        comboJasa.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                if (value instanceof model.DetailJasa) {
                    setText(((model.DetailJasa) value).getNamaJasa());
                }

                return this;
            }
        });
    }

    // menambahkan jasa ke keranjang
    private void tambahKeKeranjang() {

        model.DetailJasa jasa =
                (model.DetailJasa) comboJasa.getSelectedItem();

        if (jasa == null) {
            pesan("Pilih jasa terlebih dahulu.");
            return;
        }

        int jumlah = (int) jumlahJasa.getValue();

        // mencegah jasa yang sama ditambahkan dua kali
        for (model.DetailJasa item : daftarJasa) {

            if (item.getIdDetailJasa() == jasa.getIdDetailJasa()) {
                pesan("Jasa tersebut sudah ada di keranjang.");
                return;
            }
        }

        daftarJasa.add(jasa);
        daftarJumlah.add(jumlah);

        modelKeranjang.addRow(new Object[]{
            daftarJasa.size(),
            jasa.getNamaJasa(),
            jumlah,
            jasa.getHargaJasa(),
            jasa.getHargaJasa() * jumlah
        });

        hitungTotal();
    }

    // menghapus jasa dari keranjang
    private void hapusDariKeranjang() {

        int baris = tabelKeranjang.getSelectedRow();

        if (baris < 0) {
            pesan("Pilih jasa yang ingin dihapus.");
            return;
        }

        daftarJasa.remove(baris);
        daftarJumlah.remove(baris);
        modelKeranjang.removeRow(baris);

        // memperbarui nomor urut
        for (int i = 0; i < modelKeranjang.getRowCount(); i++) {
            modelKeranjang.setValueAt(i + 1, i, 0);
        }

        hitungTotal();
    }

    // menghitung total harga seluruh jasa
    private int hitungTotal() {

        int total = 0;

        for (int i = 0; i < daftarJasa.size(); i++) {
            total += daftarJasa.get(i).getHargaJasa()
                    * daftarJumlah.get(i);
        }

        labelTotal.setText("Total Harga: Rp" + total);

        return total;
    }

    // menyimpan pemesanan dan detail jasa
    private void simpanPemesanan() {

        model.Customer customer =
                (model.Customer) comboCustomer.getSelectedItem();

        if (customer == null) {
            pesan("Pilih customer terlebih dahulu.");
            return;
        }

        if (daftarJasa.isEmpty()) {
            pesan("Tambahkan minimal satu jasa ke keranjang.");
            return;
        }

        int total = hitungTotal();

        // membuat objek pemesanan
        model.Pemesanan pemesanan = new model.Pemesanan();

        pemesanan.setIdCustomer(customer.getIdCustomer());
        pemesanan.setTotalHarga(total);
        pemesanan.setStatusPemesanan(
                (String) comboStatus.getSelectedItem());

        // menyimpan pemesanan dan mengambil id yang terbentuk
        int idPemesanan =
                controller.Pemesanan.tambahDanAmbilId(pemesanan);

        if (idPemesanan <= 0) {
            pesan("Pemesanan gagal disimpan.");
            return;
        }

        // menyimpan seluruh detail jasa
        boolean berhasil = true;

        for (int i = 0; i < daftarJasa.size(); i++) {

            model.DetailPemesanan detail =
                    new model.DetailPemesanan();

            int jumlah = daftarJumlah.get(i);
            int harga = daftarJasa.get(i).getHargaJasa();

            detail.setIdPemesanan(idPemesanan);
            detail.setIdDetailJasa(
                    daftarJasa.get(i).getIdDetailJasa());
            detail.setJumlahJasa(jumlah);
            detail.setHargaJasa(harga);
            detail.setSubtotal(jumlah * harga);

            if (!controller.DetailPemesanan.tambah(detail)) {
                berhasil = false;
                break;
            }
        }

        if (berhasil) {

            pesan("Pemesanan berhasil disimpan.");

            kosongkanKeranjang();
            muatPemesanan();

        } else {

            pesan("Sebagian detail gagal disimpan. Periksa database.");
            muatPemesanan();
        }
    }

    // memuat data pemesanan ke tabel
    private void muatPemesanan() {

        if (modelPemesanan == null) {
            return;
        }

        modelPemesanan.setRowCount(0);

        List<model.Customer> customer =
                controller.Customer.tampil();

        for (model.Pemesanan pemesanan :
                controller.Pemesanan.tampil()) {

            String namaCustomer = "Tidak ditemukan";

            for (model.Customer c : customer) {

                if (c.getIdCustomer() == pemesanan.getIdCustomer()) {
                    namaCustomer = c.getNamaCustomer();
                    break;
                }
            }

            modelPemesanan.addRow(new Object[]{
                pemesanan.getIdPemesanan(),
                namaCustomer,
                pemesanan.getTotalHarga(),
                pemesanan.getStatusPemesanan()
            });
        }
    }

    // menampilkan detail pemesanan yang dipilih
    private void pilihPemesanan() {

        int baris = tabelPemesanan.getSelectedRow();

        if (baris < 0) {
            return;
        }

        int idPemesanan = Integer.parseInt(
                modelPemesanan.getValueAt(baris, 0).toString());

        muatDetailPemesanan(idPemesanan);
    }

    // memuat detail jasa berdasarkan id pemesanan
    private void muatDetailPemesanan(int idPemesanan) {

        modelDetail.setRowCount(0);

        List<model.DetailJasa> daftarJasa =
                controller.DetailJasa.tampil();

        List<model.KategoriJasa> daftarKategori =
                controller.KategoriJasa.tampil();

        // mengambil detail khusus pemesanan yang dipilih
        List<model.DetailPemesanan> daftarDetail =
                controller.DetailPemesanan
                        .tampilBerdasarkanPemesanan(idPemesanan);

        for (model.DetailPemesanan detail : daftarDetail) {

            String namaJasa = "Tidak ditemukan";
            String namaKategori = "Tidak ditemukan";

            // mencari nama jasa dan kategorinya
            for (model.DetailJasa jasa : daftarJasa) {

                if (jasa.getIdDetailJasa()
                        == detail.getIdDetailJasa()) {

                    namaJasa = jasa.getNamaJasa();

                    for (model.KategoriJasa kategori : daftarKategori) {

                        if (kategori.getIdKategoriJasa()
                                == jasa.getIdKategoriJasa()) {

                            namaKategori = kategori.getNamaKategori();
                            break;
                        }
                    }

                    break;
                }
            }

            modelDetail.addRow(new Object[]{
                namaKategori,
                namaJasa,
                detail.getJumlahJasa(),
                detail.getHargaJasa(),
                detail.getSubtotal()
            });
        }
    }

    // mengosongkan keranjang
    private void kosongkanKeranjang() {

        daftarJasa.clear();
        daftarJumlah.clear();
        modelKeranjang.setRowCount(0);

        jumlahJasa.setValue(1);
        comboStatus.setSelectedIndex(0);

        hitungTotal();
    }

    // memuat ulang form pemesanan
    private void refreshForm() {

        muatCustomer();
        muatKategori();
        kosongkanKeranjang();
    }

    // menampilkan pesan
    private void pesan(String isi) {
        JOptionPane.showMessageDialog(this, isi);
    }
}