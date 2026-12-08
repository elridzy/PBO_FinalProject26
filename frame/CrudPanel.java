package frame;

// mengimpor library swing, tabel, layout, collection, dan reflection
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur konfigurasi setiap field
class FieldConfig {

    String label;
    String property;
    boolean angka;
    boolean dropdown;

    Class<?> lookupController;
    String lookupIdProperty;
    String lookupLabelProperty;

    boolean pemesanan;
    boolean pemesananCustomer;
    boolean detailPemesanan;

    List<String> pilihanTetap;

    // konfigurasi field teks atau angka
    public FieldConfig(String label, String property, boolean angka) {
        this.label = label;
        this.property = property;
        this.angka = angka;
        this.dropdown = false;
        this.pilihanTetap = new ArrayList<>();
    }

    // konfigurasi dropdown berdasarkan data tabel lain
    public static FieldConfig pilihan(
            String label,
            String property,
            Class<?> controller,
            String idProperty,
            String labelProperty) {

        FieldConfig field = new FieldConfig(label, property, false);
        field.dropdown = true;
        field.lookupController = controller;
        field.lookupIdProperty = idProperty;
        field.lookupLabelProperty = labelProperty;

        return field;
    }

    // konfigurasi dropdown status atau pilihan tetap
    public static FieldConfig pilihanTetap(
            String label,
            String property,
            String... pilihan) {

        FieldConfig field = new FieldConfig(label, property, false);
        field.dropdown = true;

        for (String nilai : pilihan) {
            field.pilihanTetap.add(nilai);
        }

        return field;
    }

    // konfigurasi dropdown pemesanan
    public static FieldConfig pilihanPemesanan() {

        FieldConfig field = new FieldConfig(
                "Pemesanan",
                "idPemesanan",
                false
        );

        field.dropdown = true;
        field.pemesanan = true;

        return field;
    }

    // konfigurasi dropdown detail pemesanan untuk ulasan
    public static FieldConfig pilihanDetailPemesanan() {

        FieldConfig field = new FieldConfig(
                "Pemesanan",
                "idDetailPemesanan",
                false
        );

        field.dropdown = true;
        field.detailPemesanan = true;

        return field;
    }

    // konfigurasi dropdown customer untuk pemesanan baru
    public static FieldConfig pilihanPemesananCustomer(
            Class<?> controller,
            String idProperty,
            String labelProperty) {

        FieldConfig field = pilihan(
                "Customer",
                "idCustomer",
                controller,
                idProperty,
                labelProperty
        );

        field.pemesananCustomer = true;

        return field;
    }
}

// class untuk menyimpan pilihan dropdown
class PilihanData {

    Object id;
    String nama;

    public PilihanData(Object id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    @Override
    public String toString() {
        return nama;
    }
}

// class untuk membuat panel crud secara umum
public class CrudPanel<T> extends JPanel {

    // mengatur warna aplikasi
    private final Color background = new Color(245, 247, 250);
    private final Color biru = new Color(24, 119, 242);
    private final Color putih = Color.WHITE;
    private final Color teks = new Color(45, 55, 72);
    private final Color garis = new Color(225, 230, 238);

    // menyimpan konfigurasi crud
    private final Class<?> controllerClass;
    private final Class<T> model;
    private final String idProperty;
    private final FieldConfig[] fields;

    private final List<T> data = new ArrayList<>();
    private final List<JComponent> inputs = new ArrayList<>();

    private DefaultTableModel tableModel;
    private JTable table;

    private Integer idTerpilih;
    private boolean sedangMemuat = false;

    // membuat panel crud
    public CrudPanel(
            String judul,
            Class<?> controller,
            Class<T> model,
            String idProperty,
            FieldConfig... fields) {

        this.controllerClass = controller;
        this.model = model;
        this.idProperty = idProperty;
        this.fields = fields;

        setLayout(new BorderLayout(10, 10));
        setBackground(background);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // membuat judul panel
        JLabel labelJudul = new JLabel(judul);
        labelJudul.setFont(new Font("Segoe UI", Font.BOLD, 20));
        labelJudul.setForeground(teks);

        add(labelJudul, BorderLayout.NORTH);

        // membuat bagian form dan tabel
        JPanel bagianTengah = new JPanel(new BorderLayout(10, 10));
        bagianTengah.setOpaque(false);

        bagianTengah.add(buatForm(), BorderLayout.NORTH);
        bagianTengah.add(buatTabel(), BorderLayout.CENTER);

        add(bagianTengah, BorderLayout.CENTER);

        // memasang logika field otomatis
        pasangListenerOtomatis();

        // memuat pilihan jasa berdasarkan kategori
        muatJasaBerdasarkanKategori();

        // memuat data pertama kali
        muatData();
    }

    // membuat form input
    private JPanel buatForm() {

        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBackground(putih);

        panelUtama.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(garis),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JPanel panelInput = new JPanel(
                new GridLayout(0, 1, 10, 10)
        );

        panelInput.setOpaque(false);
        inputs.clear();

        // membuat input sesuai konfigurasi field
        for (FieldConfig field : fields) {

            JPanel panelField = new JPanel(new BorderLayout(0, 5));
            panelField.setOpaque(false);

            JLabel label = new JLabel(field.label);
            label.setFont(new Font("Segoe UI", Font.BOLD, 12));
            label.setForeground(teks);

            JComponent input;

            if (field.dropdown) {

                JComboBox<PilihanData> combo = new JComboBox<>();

                combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                combo.setPreferredSize(new Dimension(300, 35));
                combo.setMaximumSize(new Dimension(300, 35));

                muatPilihan(combo, field);

                input = combo;

            } else {

                JTextField textField = new JTextField();

                textField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                textField.setPreferredSize(new Dimension(300, 35));
                textField.setMaximumSize(new Dimension(300, 35));

                textField.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(garis),
                        BorderFactory.createEmptyBorder(5, 8, 5, 8)
                ));

                // membatasi input field yang dihitung otomatis
                if (field.property.equals("subtotal")
                        || field.property.equals("jumlahPembayaran")
                        || (field.property.equals("hargaJasa")
                        && cariIndexField("idDetailJasa") >= 0)) {

                    textField.setEditable(false);
                    textField.setBackground(new Color(235, 240, 247));
                }

                input = textField;
            }

            inputs.add(input);

            panelField.add(label, BorderLayout.NORTH);

            JPanel pembungkusInput = new JPanel(
                    new FlowLayout(FlowLayout.LEFT, 0, 0)
            );

            pembungkusInput.setOpaque(false);
            pembungkusInput.add(input);

            panelField.add(pembungkusInput, BorderLayout.CENTER);
            panelInput.add(panelField);
        }

        // membuat tombol crud
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        tombol.setOpaque(false);

        JButton tambah = buatTombol("Tambah");
        JButton ubah = buatTombol("Ubah");
        JButton hapus = buatTombol("Hapus");

        tambah.addActionListener(e -> simpan(false));
        ubah.addActionListener(e -> simpan(true));
        hapus.addActionListener(e -> hapusData());

        tombol.add(tambah);
        tombol.add(ubah);
        tombol.add(hapus);

        panelUtama.add(panelInput, BorderLayout.CENTER);
        panelUtama.add(tombol, BorderLayout.SOUTH);

        return panelUtama;
    }

    // membuat tombol dengan tampilan seragam
    private JButton buatTombol(String tulisan) {

        JButton tombol = new JButton(tulisan);

        tombol.setFont(new Font("Segoe UI", Font.BOLD, 12));
        tombol.setFocusPainted(false);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tombol.setBackground(biru);
        tombol.setForeground(putih);

        tombol.setBorder(BorderFactory.createEmptyBorder(
                9, 16, 9, 16
        ));

        return tombol;
    }

    // membuat tabel dengan kolom nomor tanpa menampilkan id database
    private JPanel buatTabel() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(putih);
        panel.setBorder(BorderFactory.createLineBorder(garis));

        String[] kolom = new String[fields.length + 1];
        kolom[0] = "No";

        for (int i = 0; i < fields.length; i++) {
            kolom[i + 1] = fields[i].label;
        }

        tableModel = new DefaultTableModel(kolom, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(35);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.setShowGrid(true);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(true);
        table.setGridColor(new Color(185, 195, 210));
        table.setIntercellSpacing(new Dimension(1, 1));

        table.setSelectionBackground(new Color(210, 228, 250));
        table.setSelectionForeground(teks);

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(
                new Color(220, 232, 248)
        );

        table.getTableHeader().setForeground(teks);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setPreferredSize(new Dimension(0, 38));

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderer);
        }

        table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);

        table.getColumnModel().getColumn(0).setMinWidth(45);
        table.getColumnModel().getColumn(0).setPreferredWidth(45);
        table.getColumnModel().getColumn(0).setMaxWidth(45);
        table.getColumnModel().getColumn(0).setResizable(false);

        // memilih data dari tabel
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                pilihBaris();
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    // mengambil nilai dari getter model
    private Object ambilNilai(Object objek, String property) throws Exception {

        String namaGetter = "get"
                + property.substring(0, 1).toUpperCase()
                + property.substring(1);

        Method getter = objek.getClass().getMethod(namaGetter);
        return getter.invoke(objek);
    }

    // mengatur nilai menggunakan setter model
    private void aturNilai(
            Object objek,
            String property,
            Object nilai) throws Exception {

        String namaSetter = "set"
                + property.substring(0, 1).toUpperCase()
                + property.substring(1);

        Method[] methods = objek.getClass().getMethods();

        for (Method method : methods) {

            if (!method.getName().equals(namaSetter)
                    || method.getParameterCount() != 1) {
                continue;
            }

            Class<?> tipe = method.getParameterTypes()[0];

            if (tipe == int.class || tipe == Integer.class) {
                method.invoke(objek, Integer.parseInt(
                        String.valueOf(nilai)
                ));
                return;
            }

            if (tipe == String.class) {
                method.invoke(objek, String.valueOf(nilai));
                return;
            }
        }

        throw new NoSuchMethodException(
                "Setter tidak ditemukan: " + namaSetter
        );
    }

    // memanggil method tampil dari controller
    private List<?> panggilTampil(String namaController) throws Exception {

        Class<?> kelas = Class.forName("controller." + namaController);
        Method method = kelas.getMethod("tampil");

        return (List<?>) method.invoke(null);
    }

    // mencari field berdasarkan nama property
    private int cariIndexField(String property) {

        for (int i = 0; i < fields.length; i++) {
            if (fields[i].property.equals(property)) {
                return i;
            }
        }

        return -1;
    }

    // mengambil komponen input berdasarkan property
    private JComponent cariInput(String property) {

        int index = cariIndexField(property);

        if (index < 0) {
            return null;
        }

        return inputs.get(index);
    }

    // mengambil id dari dropdown yang dipilih
    private Object ambilIdPilihan(String property) {

        JComponent input = cariInput(property);

        if (!(input instanceof JComboBox)) {
            return null;
        }

        JComboBox<?> combo = (JComboBox<?>) input;
        PilihanData pilihan = (PilihanData) combo.getSelectedItem();

        return pilihan == null ? null : pilihan.id;
    }

    // memilih data pada dropdown berdasarkan id
    private void pilihDropdown(String property, Object id) {

        JComponent input = cariInput(property);

        if (!(input instanceof JComboBox)) {
            return;
        }

        JComboBox<?> combo = (JComboBox<?>) input;

        for (int i = 0; i < combo.getItemCount(); i++) {

            PilihanData pilihan =
                    (PilihanData) combo.getItemAt(i);

            if (String.valueOf(pilihan.id).equals(String.valueOf(id))) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    // membuat label pemesanan dengan nomor dan nama customer
    private String buatLabelPemesanan(
            Object idPemesanan,
            Object idCustomer,
            List<?> daftarCustomer) throws Exception {

        String namaCustomer = "Customer tidak ditemukan";

        for (Object customer : daftarCustomer) {

            Object idData = ambilNilai(customer, "idCustomer");

            if (String.valueOf(idData).equals(String.valueOf(idCustomer))) {

                namaCustomer = String.valueOf(
                        ambilNilai(customer, "namaCustomer")
                );

                break;
            }
        }

        return "Pemesanan " + idPemesanan + " - " + namaCustomer;
    }

    // mencari label pemesanan berdasarkan id detail pemesanan
    private String cariLabelDariDetailPemesanan(
            Object idDetailPemesanan) throws Exception {

        List<?> daftarDetail = panggilTampil("DetailPemesanan");
        List<?> daftarPemesanan = panggilTampil("Pemesanan");
        List<?> daftarCustomer = panggilTampil("Customer");

        for (Object detail : daftarDetail) {

            Object idDetail = ambilNilai(detail, "idDetailPemesanan");

            if (String.valueOf(idDetail).equals(
                    String.valueOf(idDetailPemesanan))) {

                Object idPemesanan = ambilNilai(detail, "idPemesanan");

                for (Object pemesanan : daftarPemesanan) {

                    Object id = ambilNilai(pemesanan, "idPemesanan");

                    if (String.valueOf(id).equals(
                            String.valueOf(idPemesanan))) {

                        Object idCustomer =
                                ambilNilai(pemesanan, "idCustomer");

                        return buatLabelPemesanan(
                                idPemesanan,
                                idCustomer,
                                daftarCustomer
                        );
                    }
                }
            }
        }

        return "Pemesanan tidak ditemukan";
    }

    // memuat pilihan dropdown
    private void muatPilihan(
            JComboBox<PilihanData> combo,
            FieldConfig field) {

        combo.removeAllItems();

        try {

            // memuat pilihan tetap
            if (field.pilihanTetap != null
                    && !field.pilihanTetap.isEmpty()) {

                for (String pilihan : field.pilihanTetap) {
                    combo.addItem(new PilihanData(pilihan, pilihan));
                }

                return;
            }

            // memuat pilihan pemesanan yang sudah dibuat
            if (field.pemesanan) {

                List<?> daftarPemesanan = panggilTampil("Pemesanan");
                List<?> daftarCustomer = panggilTampil("Customer");

                for (Object pemesanan : daftarPemesanan) {

                    Object id = ambilNilai(pemesanan, "idPemesanan");
                    Object idCustomer = ambilNilai(pemesanan, "idCustomer");

                    String label = buatLabelPemesanan(
                            id,
                            idCustomer,
                            daftarCustomer
                    );

                    combo.addItem(new PilihanData(id, label));
                }

                return;
            }

            // memuat pilihan detail pemesanan untuk ulasan
            if (field.detailPemesanan) {

                List<?> daftarDetail = panggilTampil("DetailPemesanan");

                for (Object detail : daftarDetail) {

                    Object idDetail =
                            ambilNilai(detail, "idDetailPemesanan");

                    String label =
                            cariLabelDariDetailPemesanan(idDetail);

                    combo.addItem(new PilihanData(idDetail, label));
                }

                return;
            }

            // memuat pilihan customer untuk pemesanan baru
            if (field.pemesananCustomer) {

                Method method = field.lookupController.getMethod("tampil");
                List<?> daftar = (List<?>) method.invoke(null);

                for (Object objek : daftar) {

                    Object id = ambilNilai(objek, field.lookupIdProperty);
                    Object nama = ambilNilai(objek, field.lookupLabelProperty);

                    combo.addItem(new PilihanData(
                            id,
                            String.valueOf(nama)
                    ));
                }

                return;
            }

            // memuat pilihan dari controller lain
            if (field.lookupController != null) {

                Method method = field.lookupController.getMethod("tampil");
                List<?> daftar = (List<?>) method.invoke(null);

                for (Object objek : daftar) {

                    Object id = ambilNilai(objek, field.lookupIdProperty);
                    Object nama = ambilNilai(objek, field.lookupLabelProperty);

                    combo.addItem(new PilihanData(
                            id,
                            String.valueOf(nama)
                    ));
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "gagal memuat pilihan: " + e.getMessage()
            );
        }
    }

    // memuat pilihan jasa berdasarkan kategori yang dipilih
    @SuppressWarnings("unchecked")
    private void muatJasaBerdasarkanKategori() {

        JComponent inputKategori = cariInput("idKategoriJasa");
        JComponent inputJasa = cariInput("idDetailJasa");

        if (!(inputKategori instanceof JComboBox)
                || !(inputJasa instanceof JComboBox)) {
            return;
        }

        JComboBox<PilihanData> comboJasa =
                (JComboBox<PilihanData>) inputJasa;

        Object idKategori = ambilIdPilihan("idKategoriJasa");

        comboJasa.removeAllItems();

        if (idKategori == null) {
            return;
        }

        try {

            List<?> daftar = panggilTampil("DetailJasa");

            for (Object jasa : daftar) {

                Object idData = ambilNilai(jasa, "idKategoriJasa");

                if (String.valueOf(idData).equals(
                        String.valueOf(idKategori))) {

                    comboJasa.addItem(new PilihanData(
                            ambilNilai(jasa, "idDetailJasa"),
                            String.valueOf(ambilNilai(jasa, "namaJasa"))
                    ));
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "gagal memuat jasa berdasarkan kategori: "
                    + e.getMessage()
            );
        }
    }

    // mencari kategori berdasarkan jasa
    private Object cariKategoriJasa(Object idDetailJasa) {

        if (idDetailJasa == null) {
            return null;
        }

        try {

            List<?> daftar = panggilTampil("DetailJasa");

            for (Object jasa : daftar) {

                Object id = ambilNilai(jasa, "idDetailJasa");

                if (String.valueOf(id).equals(
                        String.valueOf(idDetailJasa))) {

                    return ambilNilai(jasa, "idKategoriJasa");
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "gagal mencari kategori jasa: " + e.getMessage()
            );
        }

        return null;
    }

    // mengambil harga jasa berdasarkan id detail jasa
    private int cariHargaJasa(Object idDetailJasa) {

        if (idDetailJasa == null) {
            return 0;
        }

        try {

            List<?> daftar = panggilTampil("DetailJasa");

            for (Object jasa : daftar) {

                Object id = ambilNilai(jasa, "idDetailJasa");

                if (String.valueOf(id).equals(
                        String.valueOf(idDetailJasa))) {

                    return Integer.parseInt(
                            String.valueOf(ambilNilai(jasa, "hargaJasa"))
                    );
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "gagal mengambil harga jasa: " + e.getMessage()
            );
        }

        return 0;
    }

    // menghitung subtotal jasa
    private void hitungSubtotal() {

        JComponent inputJumlah = cariInput("jumlahJasa");
        JComponent inputHarga = cariInput("hargaJasa");
        JComponent inputSubtotal = cariInput("subtotal");

        if (!(inputJumlah instanceof JTextField)
                || !(inputHarga instanceof JTextField)
                || !(inputSubtotal instanceof JTextField)) {
            return;
        }

        try {

            int jumlah = Integer.parseInt(
                    ((JTextField) inputJumlah).getText().trim()
            );

            int harga = Integer.parseInt(
                    ((JTextField) inputHarga).getText().trim()
            );

            if (jumlah < 1 || harga < 0) {
                ((JTextField) inputSubtotal).setText("");
                return;
            }

            long subtotal = (long) jumlah * harga;

            if (subtotal > Integer.MAX_VALUE) {
                ((JTextField) inputSubtotal).setText("");
                return;
            }

            ((JTextField) inputSubtotal).setText(
                    String.valueOf(subtotal)
            );

        } catch (NumberFormatException e) {

            ((JTextField) inputSubtotal).setText("");
        }
    }

    // menghitung jumlah pembayaran dari seluruh detail pemesanan
    private void hitungJumlahPembayaran() {

        JComponent inputPembayaran = cariInput("jumlahPembayaran");

        if (!(inputPembayaran instanceof JTextField)) {
            return;
        }

        Object idPemesanan = ambilIdPilihan("idPemesanan");

        if (idPemesanan == null) {
            ((JTextField) inputPembayaran).setText("");
            return;
        }

        try {

            Method method = Class.forName("controller.DetailPemesanan")
                    .getMethod("tampilBerdasarkanPemesanan", int.class);

            List<?> daftar = (List<?>) method.invoke(
                    null,
                    Integer.parseInt(String.valueOf(idPemesanan))
            );

            long total = 0;

            for (Object detail : daftar) {
                total += Integer.parseInt(
                        String.valueOf(ambilNilai(detail, "subtotal"))
                );
            }

            if (total > Integer.MAX_VALUE) {
                ((JTextField) inputPembayaran).setText("0");
                return;
            }

            ((JTextField) inputPembayaran).setText(
                    String.valueOf(total)
            );

        } catch (Exception e) {

            System.out.println(
                    "gagal menghitung jumlah pembayaran: " + e.getMessage()
            );
        }
    }

    // memasang listener untuk field otomatis
    private void pasangListenerOtomatis() {

        // listener kategori jasa
        JComponent inputKategori = cariInput("idKategoriJasa");

        if (inputKategori instanceof JComboBox) {

            ((JComboBox<?>) inputKategori).addActionListener(e -> {

                if (sedangMemuat) {
                    return;
                }

                muatJasaBerdasarkanKategori();

                JComponent inputHarga = cariInput("hargaJasa");
                if (inputHarga instanceof JTextField) {
                    ((JTextField) inputHarga).setText("");
                }

                JComponent inputSubtotal = cariInput("subtotal");
                if (inputSubtotal instanceof JTextField) {
                    ((JTextField) inputSubtotal).setText("");
                }
            });
        }

        // listener nama jasa
        JComponent inputJasa = cariInput("idDetailJasa");

        if (inputJasa instanceof JComboBox) {

            ((JComboBox<?>) inputJasa).addActionListener(e -> {

                if (sedangMemuat) {
                    return;
                }

                Object idJasa = ambilIdPilihan("idDetailJasa");
                int harga = cariHargaJasa(idJasa);

                JComponent inputHarga = cariInput("hargaJasa");

                if (inputHarga instanceof JTextField) {
                    ((JTextField) inputHarga).setText(
                            harga == 0 ? "" : String.valueOf(harga)
                    );
                }

                hitungSubtotal();
            });
        }

        // listener jumlah jasa
        JComponent inputJumlah = cariInput("jumlahJasa");

        if (inputJumlah instanceof JTextField) {

            ((JTextField) inputJumlah).getDocument().addDocumentListener(
                    new DocumentListener() {

                @Override
                public void insertUpdate(DocumentEvent e) {
                    hitungSubtotal();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    hitungSubtotal();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    hitungSubtotal();
                }
            });
        }

        // listener pemesanan pada pembayaran
        JComponent inputPemesanan = cariInput("idPemesanan");

        if (inputPemesanan instanceof JComboBox) {

            ((JComboBox<?>) inputPemesanan).addActionListener(e -> {

                if (sedangMemuat) {
                    return;
                }

                if (cariIndexField("jumlahPembayaran") >= 0) {
                    hitungJumlahPembayaran();
                }
            });
        }
    }

    // mencari nama berdasarkan id dropdown
    private Object cariNamaDropdown(
            FieldConfig field,
            Object idDicari) throws Exception {

        if (idDicari == null) {
            return "";
        }

        // mencari label pemesanan berdasarkan id pemesanan
        if (field.pemesanan) {

            List<?> daftarPemesanan = panggilTampil("Pemesanan");
            List<?> daftarCustomer = panggilTampil("Customer");

            for (Object pemesanan : daftarPemesanan) {

                Object id = ambilNilai(pemesanan, "idPemesanan");

                if (String.valueOf(id).equals(
                        String.valueOf(idDicari))) {

                    Object idCustomer =
                            ambilNilai(pemesanan, "idCustomer");

                    return buatLabelPemesanan(
                            id,
                            idCustomer,
                            daftarCustomer
                    );
                }
            }

            return "";
        }

        // mencari label pemesanan dari id detail pemesanan
        if (field.detailPemesanan) {
            return cariLabelDariDetailPemesanan(idDicari);
        }

        // mencari nama customer
        if (field.pemesananCustomer) {

            Method method = field.lookupController.getMethod("tampil");
            List<?> daftar = (List<?>) method.invoke(null);

            for (Object objek : daftar) {

                Object id = ambilNilai(objek, field.lookupIdProperty);

                if (String.valueOf(id).equals(
                        String.valueOf(idDicari))) {

                    return ambilNilai(objek, field.lookupLabelProperty);
                }
            }

            return "";
        }

        // mencari nama dari dropdown biasa
        if (field.lookupController == null) {
            return idDicari;
        }

        Method method = field.lookupController.getMethod("tampil");
        List<?> daftar = (List<?>) method.invoke(null);

        for (Object objek : daftar) {

            Object id = ambilNilai(objek, field.lookupIdProperty);

            if (String.valueOf(id).equals(String.valueOf(idDicari))) {
                return ambilNilai(objek, field.lookupLabelProperty);
            }
        }

        return idDicari;
    }

    // mencari nama kategori dari id kategori
    private Object cariNamaKategori(Object idKategori) throws Exception {

        List<?> daftar = panggilTampil("KategoriJasa");

        for (Object kategori : daftar) {

            Object id = ambilNilai(kategori, "idKategoriJasa");

            if (String.valueOf(id).equals(String.valueOf(idKategori))) {
                return ambilNilai(kategori, "namaKategori");
            }
        }

        return idKategori;
    }

    // memuat data dari database ke tabel
    public void muatData() {

        try {

            data.clear();
            tableModel.setRowCount(0);

            Method method = controllerClass.getMethod("tampil");
            List<?> hasil = (List<?>) method.invoke(null);

            // mengambil data customer untuk label pemesanan
            List<?> daftarCustomer = panggilTampil("Customer");

            for (Object objek : hasil) {

                T item = model.cast(objek);
                data.add(item);

                Object[] baris = new Object[fields.length + 1];
                baris[0] = data.size();

                for (int i = 0; i < fields.length; i++) {

                    FieldConfig field = fields[i];
                    Object nilai;

                    // menampilkan nomor pemesanan dan nama customer
                    if (field.pemesananCustomer) {

                        Object idPemesanan =
                                ambilNilai(item, "idPemesanan");

                        Object idCustomer =
                                ambilNilai(item, "idCustomer");

                        nilai = buatLabelPemesanan(
                                idPemesanan,
                                idCustomer,
                                daftarCustomer
                        );

                    // menampilkan nama kategori pada detail pemesanan
                    } else if (field.property.equals("idKategoriJasa")
                            && cariIndexField("idDetailJasa") >= 0) {

                        Object idJasa = ambilNilai(item, "idDetailJasa");
                        Object idKategori = cariKategoriJasa(idJasa);

                        nilai = cariNamaKategori(idKategori);

                    } else {

                        nilai = ambilNilai(item, field.property);

                        if (field.dropdown) {
                            nilai = cariNamaDropdown(field, nilai);
                        }
                    }

                    baris[i + 1] = nilai;
                }

                tableModel.addRow(baris);
            }

            // mengisi jumlah pembayaran otomatis saat data dimuat
            if (cariIndexField("jumlahPembayaran") >= 0) {
                hitungJumlahPembayaran();
            }

        } catch (Exception e) {

            tampilPesan("Gagal memuat data: " + e.getMessage());
        }
    }

    // memperbarui data tabel dan pilihan dropdown
    public void refreshData() {

        bersihkan();

        sedangMemuat = true;

        for (int i = 0; i < fields.length; i++) {

            if (fields[i].dropdown) {

                @SuppressWarnings("unchecked")
                JComboBox<PilihanData> combo =
                        (JComboBox<PilihanData>) inputs.get(i);

                muatPilihan(combo, fields[i]);
            }
        }

        sedangMemuat = false;

        muatJasaBerdasarkanKategori();
        muatData();
    }

    // memilih baris tabel untuk diubah atau dihapus
    private void pilihBaris() {

        int baris = table.getSelectedRow();

        if (baris < 0 || baris >= data.size()) {
            return;
        }

        T objek = data.get(baris);

        try {

            sedangMemuat = true;

            idTerpilih = Integer.valueOf(
                    String.valueOf(ambilNilai(objek, idProperty))
            );

            // mengisi kategori berdasarkan jasa yang dipilih
            if (cariIndexField("idKategoriJasa") >= 0
                    && cariIndexField("idDetailJasa") >= 0) {

                Object idJasa = ambilNilai(objek, "idDetailJasa");
                Object idKategori = cariKategoriJasa(idJasa);

                pilihDropdown("idKategoriJasa", idKategori);
                muatJasaBerdasarkanKategori();
            }

            // mengisi form berdasarkan data yang dipilih
            for (int i = 0; i < fields.length; i++) {

                FieldConfig field = fields[i];
                JComponent input = inputs.get(i);

                if (field.property.equals("idKategoriJasa")
                        && cariIndexField("idDetailJasa") >= 0) {
                    continue;
                }

                Object nilai = ambilNilai(objek, field.property);

                if (input instanceof JTextField) {

                    ((JTextField) input).setText(
                            nilai == null ? "" : String.valueOf(nilai)
                    );

                } else if (input instanceof JComboBox) {

                    pilihDropdown(field.property, nilai);
                }
            }

            sedangMemuat = false;

            // memperbarui nilai otomatis
            if (cariIndexField("idDetailJasa") >= 0) {

                int harga = cariHargaJasa(
                        ambilIdPilihan("idDetailJasa")
                );

                JComponent inputHarga = cariInput("hargaJasa");

                if (inputHarga instanceof JTextField) {
                    ((JTextField) inputHarga).setText(
                            String.valueOf(harga)
                    );
                }

                hitungSubtotal();
            }

            if (cariIndexField("jumlahPembayaran") >= 0) {
                hitungJumlahPembayaran();
            }

        } catch (Exception e) {

            sedangMemuat = false;
            tampilPesan("Gagal memilih data: " + e.getMessage());
        }
    }

    // menyimpan data baru atau mengubah data
    private void simpan(boolean ubah) {

        try {

            if (ubah && idTerpilih == null) {
                tampilPesan("Pilih data yang ingin diubah terlebih dahulu.");
                return;
            }

            // memastikan nilai otomatis sudah diperbarui
            if (cariIndexField("subtotal") >= 0) {
                hitungSubtotal();
            }

            if (cariIndexField("jumlahPembayaran") >= 0) {
                hitungJumlahPembayaran();
            }

            T objek = model.getDeclaredConstructor().newInstance();

            if (ubah) {
                aturNilai(objek, idProperty, idTerpilih);
            }

            // mengisi seluruh field model
            for (int i = 0; i < fields.length; i++) {

                FieldConfig field = fields[i];
                JComponent input = inputs.get(i);

                if (field.property.equals("idKategoriJasa")
                        && cariIndexField("idDetailJasa") >= 0) {
                    continue;
                }

                Object nilai;

                if (input instanceof JTextField) {

                    String teksInput =
                            ((JTextField) input).getText().trim();

                    if (teksInput.isEmpty()) {
                        tampilPesan(field.label + " tidak boleh kosong.");
                        return;
                    }

                    if (field.angka) {

                        try {
                            nilai = Integer.parseInt(teksInput);

                        } catch (NumberFormatException e) {
                            tampilPesan(field.label + " harus berupa angka.");
                            return;
                        }

                        if ((int) nilai < 0) {
                            tampilPesan(field.label + " tidak boleh negatif.");
                            return;
                        }

                        if (field.property.equals("jumlahJasa")
                                && (int) nilai < 1) {

                            tampilPesan("Jumlah jasa minimal 1.");
                            return;
                        }

                        if (field.property.equals("rating")
                                && ((int) nilai < 1 || (int) nilai > 5)) {

                            tampilPesan("Rating harus antara 1 sampai 5.");
                            return;
                        }

                    } else {
                        nilai = teksInput;
                    }

                } else {

                    JComboBox<?> combo = (JComboBox<?>) input;
                    PilihanData pilihan =
                            (PilihanData) combo.getSelectedItem();

                    if (pilihan == null) {
                        tampilPesan("Pilih " + field.label + " terlebih dahulu.");
                        return;
                    }

                    nilai = pilihan.id;
                }

                aturNilai(objek, field.property, nilai);
            }

            // memanggil method controller
            String namaMethod = ubah ? "ubah" : "tambah";

            Method method = controllerClass.getMethod(namaMethod, model);
            Object hasil = method.invoke(null, objek);

            if (Boolean.TRUE.equals(hasil)) {

                tampilPesan(
                        ubah
                                ? "Data berhasil diubah."
                                : "Data berhasil disimpan."
                );

                bersihkan();
                muatData();

            } else {

                if (controllerClass.getSimpleName().equals("Editor") && !ubah) {

                    tampilPesan(
                            "Data gagal disimpan, maksimal hanya 1 editor."
                    );

                } else {

                    tampilPesan(
                            ubah
                                    ? "Data gagal diubah."
                                    : "Data gagal disimpan."
                    );
                }
            }

        } catch (Exception e) {

            tampilPesan("Terjadi kesalahan: " + e.getMessage());
        }
    }

    // menghapus data yang dipilih
    private void hapusData() {

        if (idTerpilih == null) {
            tampilPesan("Pilih data yang ingin dihapus terlebih dahulu.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah anda yakin ingin menghapus data ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            Method method = controllerClass.getMethod("hapus", int.class);
            Object hasil = method.invoke(null, idTerpilih);

            if (Boolean.TRUE.equals(hasil)) {

                tampilPesan("Data berhasil dihapus.");

                bersihkan();
                muatData();

            } else {
                tampilPesan("Data gagal dihapus.");
            }

        } catch (Exception e) {

            tampilPesan("Gagal menghapus data: " + e.getMessage());
        }
    }

    // membersihkan seluruh input form
    private void bersihkan() {

        idTerpilih = null;

        if (table != null) {
            table.clearSelection();
        }

        sedangMemuat = true;

        for (JComponent input : inputs) {

            if (input instanceof JTextField) {

                ((JTextField) input).setText("");

            } else if (input instanceof JComboBox) {

                JComboBox<?> combo = (JComboBox<?>) input;

                if (combo.getItemCount() > 0) {
                    combo.setSelectedIndex(0);
                }
            }
        }

        sedangMemuat = false;

        if (cariIndexField("idKategoriJasa") >= 0
                && cariIndexField("idDetailJasa") >= 0) {

            muatJasaBerdasarkanKategori();
        }

        if (cariIndexField("jumlahPembayaran") >= 0) {
            hitungJumlahPembayaran();
        }
    }

    // menampilkan pesan kepada pengguna
    private void tampilPesan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan);
    }
}