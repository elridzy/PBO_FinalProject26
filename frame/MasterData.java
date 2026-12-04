package frame;

import controller.Customer;
import controller.DetailJasa;
import controller.Editor;
import controller.KategoriJasa;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Panel Master Data yang memuat tab Kategori Jasa, Editor, Customer, dan Detail Jasa
 * serta terhubung langsung melalui layer controller.
 */
public class MasterData extends JPanel {

    private final JTabbedPane tabs = new JTabbedPane();
    private final KategoriJasaPanel kategoriPanel = new KategoriJasaPanel();
    private final EditorPanel editorPanel = new EditorPanel();
    private final CustomerPanel customerPanel = new CustomerPanel();
    private final DetailJasaPanel detailJasaPanel = new DetailJasaPanel();

    public MasterData() {
        setLayout(new BorderLayout());
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));

        tabs.addTab("Kategori Jasa", kategoriPanel);
        tabs.addTab("Editor", editorPanel);
        tabs.addTab("Customer", customerPanel);
        tabs.addTab("Detail Jasa", detailJasaPanel);

        tabs.addChangeListener(e -> refreshActiveTab());
        add(tabs, BorderLayout.CENTER);
    }

    public void refreshData() {
        refreshActiveTab();
    }

    private void refreshActiveTab() {
        if (tabs.getSelectedComponent() instanceof BaseCrudPanel panel) {
            panel.refreshData();
        }
    }

    private static class KategoriJasaPanel extends BaseCrudPanel {
        private final JTextField txtId = createReadOnlyField();
        private final JTextField txtNama = new JTextField();
        private List<model.KategoriJasa> rows = new ArrayList<>();

        KategoriJasaPanel() {
            super(
                    "Master Kategori Jasa",
                    "Kelola daftar kategori layanan editing",
                    new String[]{"ID", "Nama Kategori"}
            );
            addFormField("ID Kategori (Otomatis)", txtId);
            addFormField("Nama Kategori", txtNama);
            finishFormLayout();
            refreshData();
        }

        @Override
        public void refreshData() {
            clearTable();
            rows = KategoriJasa.tampil();
            for (model.KategoriJasa k : rows) {
                addTableRow(new Object[]{k.getIdKategoriJasa(), k.getNamaKategori()});
            }
        }

        @Override
        protected void handleAdd() {
            String nama = requireText(txtNama, "Nama Kategori");
            if (nama == null) {
                return;
            }
            model.KategoriJasa k = new model.KategoriJasa();
            k.setNamaKategori(nama);
            if (KategoriJasa.tambah(k)) {
                showInfo("Kategori jasa berhasil ditambahkan.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menambahkan kategori jasa.");
            }
        }

        @Override
        protected void handleUpdate() {
            Integer id = parseOptionalId(txtId, "kategori jasa");
            String nama = requireText(txtNama, "Nama Kategori");
            if (id == null || nama == null) {
                return;
            }
            if (KategoriJasa.ubah(new model.KategoriJasa(id, nama))) {
                showInfo("Kategori jasa berhasil diubah.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal mengubah kategori jasa.");
            }
        }

        @Override
        protected void handleDelete() {
            Integer id = parseOptionalId(txtId, "kategori jasa");
            if (id == null || !confirmDelete("kategori jasa")) {
                return;
            }
            if (KategoriJasa.hapus(id)) {
                showInfo("Kategori jasa berhasil dihapus.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menghapus kategori jasa (mungkin masih dipakai di Detail Jasa).");
            }
        }

        @Override
        protected void onRowSelected(int rowIndex) {
            if (rowIndex >= 0 && rowIndex < rows.size()) {
                model.KategoriJasa k = rows.get(rowIndex);
                txtId.setText(String.valueOf(k.getIdKategoriJasa()));
                txtNama.setText(k.getNamaKategori());
            }
        }

        @Override
        protected void clearForm() {
            txtId.setText("");
            txtNama.setText("");
            table.clearSelection();
        }
    }

    private static class EditorPanel extends BaseCrudPanel {
        private final JTextField txtId = createReadOnlyField();
        private final JTextField txtUsername = new JTextField();
        private final JTextField txtNoWa = new JTextField();
        private final JTextField txtUsernameIg = new JTextField();
        private List<model.Editor> rows = new ArrayList<>();

        EditorPanel() {
            super(
                    "Master Editor",
                    "Kelola daftar editor penyedia jasa",
                    new String[]{"ID", "Username", "No. WhatsApp", "Username IG"}
            );
            addFormField("ID Editor (Otomatis)", txtId);
            addFormField("Username", txtUsername);
            addFormField("No. WhatsApp", txtNoWa);
            addFormField("Username Instagram", txtUsernameIg);
            finishFormLayout();
            refreshData();
        }

        @Override
        public void refreshData() {
            clearTable();
            rows = Editor.tampil();
            for (model.Editor e : rows) {
                addTableRow(new Object[]{e.getIdEditor(), e.getUsername(), e.getNoWa(), e.getUsernameIg()});
            }
        }

        @Override
        protected void handleAdd() {
            String username = requireText(txtUsername, "Username");
            String noWa = requireText(txtNoWa, "No. WhatsApp");
            if (username == null || noWa == null) {
                return;
            }
            model.Editor ed = new model.Editor();
            ed.setUsername(username);
            ed.setNoWa(noWa);
            ed.setUsernameIg(txtUsernameIg.getText().trim());
            if (Editor.tambah(ed)) {
                showInfo("Editor berhasil ditambahkan.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menambahkan editor (username harus unik).");
            }
        }

        @Override
        protected void handleUpdate() {
            Integer id = parseOptionalId(txtId, "editor");
            if (id == null) {
                return;
            }
            String username = requireText(txtUsername, "Username");
            String noWa = requireText(txtNoWa, "No. WhatsApp");
            if (username == null || noWa == null) {
                return;
            }
            model.Editor ed = new model.Editor(id, username, noWa, txtUsernameIg.getText().trim());
            if (Editor.ubah(ed)) {
                showInfo("Editor berhasil diubah.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal mengubah editor.");
            }
        }

        @Override
        protected void handleDelete() {
            Integer id = parseOptionalId(txtId, "editor");
            if (id == null || !confirmDelete("editor")) {
                return;
            }
            if (Editor.hapus(id)) {
                showInfo("Editor berhasil dihapus.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menghapus editor (mungkin masih dipakai di Detail Jasa).");
            }
        }

        @Override
        protected void onRowSelected(int rowIndex) {
            if (rowIndex >= 0 && rowIndex < rows.size()) {
                model.Editor e = rows.get(rowIndex);
                txtId.setText(String.valueOf(e.getIdEditor()));
                txtUsername.setText(e.getUsername());
                txtNoWa.setText(e.getNoWa());
                txtUsernameIg.setText(e.getUsernameIg() != null ? e.getUsernameIg() : "");
            }
        }

        @Override
        protected void clearForm() {
            txtId.setText("");
            txtUsername.setText("");
            txtNoWa.setText("");
            txtUsernameIg.setText("");
            table.clearSelection();
        }
    }

    private static class CustomerPanel extends BaseCrudPanel {
        private final JTextField txtId = createReadOnlyField();
        private final JTextField txtNama = new JTextField();
        private final JTextField txtEmail = new JTextField();
        private final JTextField txtNoWa = new JTextField();
        private final JPasswordField txtPassword = new JPasswordField();
        private List<model.Customer> rows = new ArrayList<>();

        CustomerPanel() {
            super(
                    "Master Customer",
                    "Kelola akun pelanggan layanan",
                    new String[]{"ID", "Nama Customer", "Email", "No. WhatsApp", "Password", "Tanggal Daftar"}
            );
            txtPassword.setPreferredSize(new Dimension(0, 28));
            addFormField("ID Customer (Otomatis)", txtId);
            addFormField("Nama Customer", txtNama);
            addFormField("Email", txtEmail);
            addFormField("No. WhatsApp", txtNoWa);
            addFormField("Password", txtPassword);
            finishFormLayout();
            refreshData();
        }

        @Override
        public void refreshData() {
            clearTable();
            rows = Customer.tampil();
            for (model.Customer c : rows) {
                addTableRow(new Object[]{
                        c.getIdCustomer(),
                        c.getNamaCustomer(),
                        c.getEmail(),
                        c.getNoWa(),
                        "••••••",
                        c.getTanggalDaftar()
                });
            }
        }

        private model.Customer buildFromForm() {
            String nama = requireText(txtNama, "Nama Customer");
            String email = requireText(txtEmail, "Email");
            String noWa = requireText(txtNoWa, "No. WhatsApp");
            String password = new String(txtPassword.getPassword()).trim();
            if (nama == null || email == null || noWa == null) {
                return null;
            }
            if (password.isEmpty()) {
                showWarning("Password tidak boleh kosong!");
                txtPassword.requestFocus();
                return null;
            }
            model.Customer c = new model.Customer();
            c.setNamaCustomer(nama);
            c.setEmail(email);
            c.setNoWa(noWa);
            c.setPassword(password);
            return c;
        }

        @Override
        protected void handleAdd() {
            model.Customer c = buildFromForm();
            if (c == null) {
                return;
            }
            if (Customer.tambah(c)) {
                showInfo("Customer berhasil ditambahkan.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menambahkan customer (email harus unik).");
            }
        }

        @Override
        protected void handleUpdate() {
            Integer id = parseOptionalId(txtId, "customer");
            if (id == null) {
                return;
            }
            model.Customer c = buildFromForm();
            if (c == null) {
                return;
            }
            c.setIdCustomer(id);
            if (Customer.ubah(c)) {
                showInfo("Customer berhasil diubah.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal mengubah customer.");
            }
        }

        @Override
        protected void handleDelete() {
            Integer id = parseOptionalId(txtId, "customer");
            if (id == null || !confirmDelete("customer")) {
                return;
            }
            if (Customer.hapus(id)) {
                showInfo("Customer berhasil dihapus.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menghapus customer (mungkin masih memiliki Pemesanan).");
            }
        }

        @Override
        protected void onRowSelected(int rowIndex) {
            if (rowIndex >= 0 && rowIndex < rows.size()) {
                model.Customer c = rows.get(rowIndex);
                txtId.setText(String.valueOf(c.getIdCustomer()));
                txtNama.setText(c.getNamaCustomer());
                txtEmail.setText(c.getEmail());
                txtNoWa.setText(c.getNoWa());
                txtPassword.setText(c.getPassword());
            }
        }

        @Override
        protected void clearForm() {
            txtId.setText("");
            txtNama.setText("");
            txtEmail.setText("");
            txtNoWa.setText("");
            txtPassword.setText("");
            table.clearSelection();
        }
    }

    private static class DetailJasaPanel extends BaseCrudPanel {
        private final JTextField txtId = createReadOnlyField();
        private final JComboBox<ComboItem<model.KategoriJasa>> cbKategori = new JComboBox<>();
        private final JComboBox<ComboItem<model.Editor>> cbEditor = new JComboBox<>();
        private final JTextField txtNamaJasa = new JTextField();
        private final JTextField txtGambar = new JTextField();
        private final JTextField txtHarga = new JTextField();
        private final JTextArea txtDeskripsi = new JTextArea(3, 20);
        private List<model.DetailJasa> rows = new ArrayList<>();

        DetailJasaPanel() {
            super(
                    "Master Detail Jasa",
                    "Kelola layanan editing beserta kategori, editor, dan harga",
                    new String[]{"ID", "Kategori", "Editor", "Nama Jasa", "Harga", "Portofolio", "Tanggal Upload"}
            );

            JPanel gambarRow = new JPanel(new BorderLayout(6, 0));
            gambarRow.setOpaque(false);
            txtGambar.setPreferredSize(new Dimension(0, 28));
            JButton btnBrowse = new JButton("Pilih");
            btnBrowse.addActionListener(e -> choosePortfolioFile());
            gambarRow.add(txtGambar, BorderLayout.CENTER);
            gambarRow.add(btnBrowse, BorderLayout.EAST);

            txtDeskripsi.setLineWrap(true);
            txtDeskripsi.setWrapStyleWord(true);
            JScrollPane deskripsiScroll = new JScrollPane(txtDeskripsi);
            deskripsiScroll.setPreferredSize(new Dimension(0, 68));

            addFormField("ID Detail Jasa (Otomatis)", txtId);
            addFormField("Kategori Jasa", cbKategori);
            addFormField("Editor", cbEditor);
            addFormField("Nama Jasa", txtNamaJasa);
            addFormField("Gambar Portofolio", gambarRow);
            addFormField("Harga Jasa (Rp)", txtHarga);
            addFormField("Deskripsi Jasa", deskripsiScroll);
            finishFormLayout();
            refreshData();
        }

        private void choosePortfolioFile() {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                txtGambar.setText(chooser.getSelectedFile().getAbsolutePath());
            }
        }

        @Override
        public void refreshData() {
            cbKategori.removeAllItems();
            Map<Integer, String> kategoriMap = new HashMap<>();
            for (model.KategoriJasa k : KategoriJasa.tampil()) {
                kategoriMap.put(k.getIdKategoriJasa(), k.getNamaKategori());
                cbKategori.addItem(new ComboItem<>(
                        k.getIdKategoriJasa(),
                        k.getIdKategoriJasa() + " - " + k.getNamaKategori(),
                        k
                ));
            }

            cbEditor.removeAllItems();
            Map<Integer, String> editorMap = new HashMap<>();
            for (model.Editor e : Editor.tampil()) {
                editorMap.put(e.getIdEditor(), e.getUsername());
                cbEditor.addItem(new ComboItem<>(
                        e.getIdEditor(),
                        e.getIdEditor() + " - " + e.getUsername(),
                        e
                ));
            }

            clearTable();
            rows = DetailJasa.tampil();
            for (model.DetailJasa d : rows) {
                addTableRow(new Object[]{
                        d.getIdDetailJasa(),
                        kategoriMap.getOrDefault(d.getIdKategoriJasa(), String.valueOf(d.getIdKategoriJasa())),
                        editorMap.getOrDefault(d.getIdEditor(), String.valueOf(d.getIdEditor())),
                        d.getNamaJasa(),
                        d.getHargaJasa(),
                        d.getGambarPortofolio(),
                        d.getTanggalUpload()
                });
            }
        }

        @SuppressWarnings("unchecked")
        private model.DetailJasa buildFromForm() {
            ComboItem<model.KategoriJasa> katItem = (ComboItem<model.KategoriJasa>) cbKategori.getSelectedItem();
            ComboItem<model.Editor> editorItem = (ComboItem<model.Editor>) cbEditor.getSelectedItem();
            if (katItem == null || editorItem == null) {
                showWarning("Pastikan Kategori Jasa dan Editor sudah tersedia terlebih dahulu!");
                return null;
            }
            String nama = requireText(txtNamaJasa, "Nama Jasa");
            String gambar = requireText(txtGambar, "Gambar Portofolio");
            Integer harga = parsePositiveIntField(txtHarga, "Harga Jasa");
            if (nama == null || gambar == null || harga == null) {
                return null;
            }
            model.DetailJasa d = new model.DetailJasa();
            d.setIdKategoriJasa(katItem.getId());
            d.setIdEditor(editorItem.getId());
            d.setNamaJasa(nama);
            d.setGambarPortofolio(gambar);
            d.setHargaJasa(harga);
            d.setDeskripsiJasa(txtDeskripsi.getText().trim());
            return d;
        }

        @Override
        protected void handleAdd() {
            model.DetailJasa d = buildFromForm();
            if (d == null) {
                return;
            }
            if (DetailJasa.tambah(d)) {
                showInfo("Detail jasa berhasil ditambahkan.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menambahkan detail jasa.");
            }
        }

        @Override
        protected void handleUpdate() {
            Integer id = parseOptionalId(txtId, "detail jasa");
            if (id == null) {
                return;
            }
            model.DetailJasa d = buildFromForm();
            if (d == null) {
                return;
            }
            d.setIdDetailJasa(id);
            if (DetailJasa.ubah(d)) {
                showInfo("Detail jasa berhasil diubah.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal mengubah detail jasa.");
            }
        }

        @Override
        protected void handleDelete() {
            Integer id = parseOptionalId(txtId, "detail jasa");
            if (id == null || !confirmDelete("detail jasa")) {
                return;
            }
            if (DetailJasa.hapus(id)) {
                showInfo("Detail jasa berhasil dihapus.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menghapus detail jasa (mungkin sudah masuk Detail Pemesanan).");
            }
        }

        @Override
        protected void onRowSelected(int rowIndex) {
            if (rowIndex >= 0 && rowIndex < rows.size()) {
                model.DetailJasa d = rows.get(rowIndex);
                txtId.setText(String.valueOf(d.getIdDetailJasa()));
                selectComboById(cbKategori, d.getIdKategoriJasa());
                selectComboById(cbEditor, d.getIdEditor());
                txtNamaJasa.setText(d.getNamaJasa());
                txtGambar.setText(d.getGambarPortofolio());
                txtHarga.setText(String.valueOf(d.getHargaJasa()));
                txtDeskripsi.setText(d.getDeskripsiJasa() != null ? d.getDeskripsiJasa() : "");
            }
        }

        @Override
        protected void clearForm() {
            txtId.setText("");
            txtNamaJasa.setText("");
            txtGambar.setText("");
            txtHarga.setText("");
            txtDeskripsi.setText("");
            table.clearSelection();
        }
    }
}
