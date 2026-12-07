package frame;

// mengimpor library swing, tabel, layout, dan collection
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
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

    // konfigurasi dropdown status tetap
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

    // menyimpan konfigurasi crud
    private final Class<?> controller;
    private final Class<T> model;
    private final String idProperty;
    private final FieldConfig[] fields;

    private final List<T> data = new ArrayList<>();
    private final List<JComponent> inputs = new ArrayList<>();

    private DefaultTableModel tableModel;
    private JTable table;

    private Integer idTerpilih;

    // membuat panel crud
    public CrudPanel(
            String judul,
            Class<?> controller,
            Class<T> model,
            String idProperty,
            FieldConfig... fields) {

        this.controller = controller;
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

        // memuat data pertama kali
        muatData();
    }

    // membuat form input
    private JPanel buatForm() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(putih);

        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        inputs.clear();

        int kolom = 0;
        int baris = 0;

        // membuat input sesuai konfigurasi field
        for (FieldConfig field : fields) {

            gbc.gridx = kolom;
            gbc.gridy = baris;
            gbc.weightx = 0.3;

            JLabel label = new JLabel(field.label);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 13));

            panel.add(label, gbc);

            gbc.gridx = kolom + 1;
            gbc.weightx = 1;

            JComponent input;

            if (field.dropdown) {

                JComboBox<PilihanData> combo = new JComboBox<>();

                combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

                muatPilihan(combo, field);

                input = combo;

            } else {

                JTextField textField = new JTextField(15);

                textField.setFont(new Font("Segoe UI", Font.PLAIN, 13));

                input = textField;
            }

            inputs.add(input);
            panel.add(input, gbc);

            kolom += 2;

            // mengatur jumlah kolom form
            if (kolom >= 4) {
                kolom = 0;
                baris++;
            }
        }

        // membuat tombol crud
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        tombol.setOpaque(false);

        JButton tambah = buatTombol("Tambah");
        JButton ubah = buatTombol("Ubah");
        JButton hapus = buatTombol("Hapus");
        JButton bersihkan = buatTombol("Bersihkan");

        tambah.addActionListener(e -> simpan(false));
        ubah.addActionListener(e -> simpan(true));
        hapus.addActionListener(e -> hapusData());
        bersihkan.addActionListener(e -> bersihkan());

        tombol.add(tambah);
        tombol.add(ubah);
        tombol.add(hapus);
        tombol.add(bersihkan);

        gbc.gridx = 0;
        gbc.gridy = baris + 1;
        gbc.gridwidth = 4;
        gbc.weightx = 1;

        panel.add(tombol, gbc);

        return panel;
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
                8, 15, 8, 15
        ));

        return tombol;
    }

    // membuat tabel data
    private JPanel buatTabel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(putih);

        panel.setBorder(BorderFactory.createLineBorder(
                new Color(225, 230, 238)
        ));

        // membuat kolom tabel
        String[] kolom = new String[fields.length + 1];

        kolom[0] = "ID";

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
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setShowGrid(true);
        table.setGridColor(new Color(230, 235, 242));

        // mengatur tampilan header tabel
        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(
                new Color(225, 237, 252)
        );

        table.getTableHeader().setForeground(teks);
        table.getTableHeader().setReorderingAllowed(false);

        // mengatur posisi isi tabel
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();

        renderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {

            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderer);
        }

        // memilih data dari tabel
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                pilihBaris();
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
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

                    combo.addItem(new PilihanData(
                            pilihan,
                            pilihan
                    ));
                }

                return;
            }

            // memuat pilihan pemesanan
            if (field.pemesanan) {

                // mengambil data melalui nama class controller
                Class<?> classPemesanan =
                        Class.forName("controller.Pemesanan");

                Class<?> classCustomer =
                        Class.forName("controller.Customer");

                List<?> daftarPemesanan =
                        (List<?>) classPemesanan
                                .getMethod("tampil")
                                .invoke(null);

                List<?> daftarCustomer =
                        (List<?>) classCustomer
                                .getMethod("tampil")
                                .invoke(null);

                // menampilkan id pemesanan dan nama customer
                for (Object pemesanan : daftarPemesanan) {

                    Object id = ambilNilai(
                            pemesanan,
                            "idPemesanan"
                    );

                    Object idCustomer = ambilNilai(
                            pemesanan,
                            "idCustomer"
                    );

                    String namaCustomer = String.valueOf(idCustomer);

                    for (Object customer : daftarCustomer) {

                        Object idData = ambilNilai(
                                customer,
                                "idCustomer"
                        );

                        if (String.valueOf(idData).equals(
                                String.valueOf(idCustomer))) {

                            namaCustomer = String.valueOf(
                                    ambilNilai(
                                            customer,
                                            "namaCustomer"
                                    )
                            );

                            break;
                        }
                    }

                    combo.addItem(new PilihanData(
                            id,
                            "Pemesanan #" + id + " - " + namaCustomer
                    ));
                }

                return;
            }

            // memuat pilihan dari controller lain
            if (field.lookupController != null) {

                Method method = field.lookupController.getMethod("tampil");

                List<?> daftar = (List<?>) method.invoke(null);

                for (Object objek : daftar) {

                    Object id = ambilNilai(
                            objek,
                            field.lookupIdProperty
                    );

                    Object nama = ambilNilai(
                            objek,
                            field.lookupLabelProperty
                    );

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

    // memuat data dari database ke tabel
    public void muatData() {

        try {

            data.clear();
            tableModel.setRowCount(0);

            Method method = controller.getMethod("tampil");

            List<?> hasil = (List<?>) method.invoke(null);

            for (Object objek : hasil) {

                T item = model.cast(objek);

                data.add(item);

                Object[] baris = new Object[fields.length + 1];

                baris[0] = ambilNilai(item, idProperty);

                for (int i = 0; i < fields.length; i++) {

                    baris[i + 1] = ambilNilai(
                            item,
                            fields[i].property
                    );
                }

                tableModel.addRow(baris);
            }

        } catch (Exception e) {

            tampilPesan(
                    "Gagal memuat data: " + e.getMessage()
            );
        }
    }

    // memilih baris tabel untuk diubah atau dihapus
    private void pilihBaris() {

        int baris = table.getSelectedRow();

        if (baris < 0 || baris >= data.size()) {
            return;
        }

        T objek = data.get(baris);

        try {

            idTerpilih = Integer.valueOf(
                    String.valueOf(
                            ambilNilai(objek, idProperty)
                    )
            );

            // mengisi form berdasarkan data yang dipilih
            for (int i = 0; i < fields.length; i++) {

                Object nilai = ambilNilai(
                        objek,
                        fields[i].property
                );

                JComponent input = inputs.get(i);

                if (input instanceof JTextField) {

                    ((JTextField) input).setText(
                            nilai == null ? "" : String.valueOf(nilai)
                    );

                } else if (input instanceof JComboBox) {

                    JComboBox<?> combo = (JComboBox<?>) input;

                    for (int j = 0; j < combo.getItemCount(); j++) {

                        PilihanData pilihan =
                                (PilihanData) combo.getItemAt(j);

                        if (String.valueOf(pilihan.id).equals(
                                String.valueOf(nilai))) {

                            combo.setSelectedIndex(j);
                            break;
                        }
                    }
                }
            }

        } catch (Exception e) {

            tampilPesan(
                    "Gagal memilih data: " + e.getMessage()
            );
        }
    }

    // menyimpan data baru atau mengubah data
    private void simpan(boolean ubah) {

        try {

            if (ubah && idTerpilih == null) {

                tampilPesan(
                        "Pilih data yang ingin diubah terlebih dahulu."
                );

                return;
            }

            T objek = model.getDeclaredConstructor().newInstance();

            // mengisi id ketika melakukan perubahan
            if (ubah) {
                aturNilai(objek, idProperty, idTerpilih);
            }

            // mengisi seluruh field model
            for (int i = 0; i < fields.length; i++) {

                FieldConfig field = fields[i];

                JComponent input = inputs.get(i);

                Object nilai;

                if (input instanceof JTextField) {

                    String teksInput =
                            ((JTextField) input).getText().trim();

                    if (teksInput.isEmpty()) {

                        tampilPesan(
                                field.label + " tidak boleh kosong."
                        );

                        return;
                    }

                    if (field.angka) {

                        try {

                            nilai = Integer.parseInt(teksInput);

                        } catch (NumberFormatException e) {

                            tampilPesan(
                                    field.label + " harus berupa angka."
                            );

                            return;
                        }

                        if ((int) nilai < 0) {

                            tampilPesan(
                                    field.label + " tidak boleh negatif."
                            );

                            return;
                        }

                        // memvalidasi rating
                        if (field.property.equals("rating")
                                && ((int) nilai < 1 || (int) nilai > 5)) {

                            tampilPesan(
                                    "Rating harus antara 1 sampai 5."
                            );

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

                        tampilPesan(
                                "Pilih " + field.label + " terlebih dahulu."
                        );

                        return;
                    }

                    nilai = pilihan.id;
                }

                aturNilai(objek, field.property, nilai);
            }

            // memanggil method controller
            String namaMethod = ubah ? "ubah" : "tambah";

            Method method = controller.getMethod(
                    namaMethod,
                    model
            );

            Object hasil = method.invoke(null, objek);

            if (Boolean.TRUE.equals(hasil)) {

                tampilPesan(
                        ubah
                                ? "Data berhasil diubah."
                                : "Data berhasil ditambahkan."
                );

                bersihkan();
                muatData();

            } else {

                tampilPesan(
                        ubah
                                ? "Data gagal diubah."
                                : "Data gagal ditambahkan."
                );
            }

        } catch (Exception e) {

            tampilPesan(
                    "Terjadi kesalahan: " + e.getMessage()
            );
        }
    }

    // menghapus data yang dipilih
    private void hapusData() {

        if (idTerpilih == null) {

            tampilPesan(
                    "Pilih data yang ingin dihapus terlebih dahulu."
            );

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

            Method method = controller.getMethod(
                    "hapus",
                    int.class
            );

            Object hasil = method.invoke(null, idTerpilih);

            if (Boolean.TRUE.equals(hasil)) {

                tampilPesan("Data berhasil dihapus.");

                bersihkan();
                muatData();

            } else {

                tampilPesan("Data gagal dihapus.");
            }

        } catch (Exception e) {

            tampilPesan(
                    "Gagal menghapus data: " + e.getMessage()
            );
        }
    }

    // mengambil nilai dari getter model
    private Object ambilNilai(
            Object objek,
            String property) throws Exception {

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

            if (nilai instanceof Integer
                    && (tipe == int.class || tipe == Integer.class)) {

                method.invoke(objek, nilai);
                return;
            }

            if (nilai instanceof String && tipe == String.class) {

                method.invoke(objek, nilai);
                return;
            }
        }

        throw new NoSuchMethodException(
                "Setter tidak ditemukan: " + namaSetter
        );
    }

    // membersihkan seluruh input form
    private void bersihkan() {

        idTerpilih = null;

        table.clearSelection();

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
    }

    // menampilkan pesan kepada pengguna
    private void tampilPesan(String pesan) {

        JOptionPane.showMessageDialog(this, pesan);
    }
}