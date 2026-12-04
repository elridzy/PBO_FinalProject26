package frame;

import controller.Customer;
import controller.DetailJasa;
import controller.DetailPemesanan;
import controller.Pembayaran;
import controller.Pemesanan;
import controller.Ulasan;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Panel Transaksi yang memuat tab Pemesanan, Detail Pemesanan, Pembayaran, dan Ulasan
 * serta terhubung langsung melalui layer controller.
 */
public class Transaksi extends JPanel {

    private final JTabbedPane tabs = new JTabbedPane();
    private final PemesananPanel pemesananPanel = new PemesananPanel();
    private final DetailPemesananPanel detailPemesananPanel = new DetailPemesananPanel();
    private final PembayaranPanel pembayaranPanel = new PembayaranPanel();
    private final UlasanPanel ulasanPanel = new UlasanPanel();

    public Transaksi() {
        setLayout(new BorderLayout());
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));

        tabs.addTab("Pemesanan", pemesananPanel);
        tabs.addTab("Detail Pemesanan", detailPemesananPanel);
        tabs.addTab("Pembayaran", pembayaranPanel);
        tabs.addTab("Ulasan", ulasanPanel);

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

    private static class PemesananPanel extends BaseCrudPanel {
        private final JTextField txtId = createReadOnlyField();
        private final JComboBox<ComboItem<model.Customer>> cbCustomer = new JComboBox<>();
        private final JTextField txtTotalHarga = new JTextField();
        private final JComboBox<String> cbStatus = new JComboBox<>(
                new String[]{"menunggu", "diproses", "selesai", "dibatalkan"}
        );
        private List<model.Pemesanan> rows = new ArrayList<>();

        PemesananPanel() {
            super(
                    "Transaksi Pemesanan",
                    "Kelola transaksi pemesanan jasa oleh customer",
                    new String[]{"ID", "Customer", "Tanggal Pemesanan", "Total Harga", "Status"}
            );
            addFormField("ID Pemesanan (Otomatis)", txtId);
            addFormField("Customer", cbCustomer);
            addFormField("Total Harga (Rp)", txtTotalHarga);
            addFormField("Status Pemesanan", cbStatus);
            finishFormLayout();
            refreshData();
        }

        @Override
        public void refreshData() {
            cbCustomer.removeAllItems();
            Map<Integer, String> customerMap = new HashMap<>();
            for (model.Customer c : Customer.tampil()) {
                customerMap.put(c.getIdCustomer(), c.getNamaCustomer());
                cbCustomer.addItem(new ComboItem<>(
                        c.getIdCustomer(),
                        c.getIdCustomer() + " - " + c.getNamaCustomer(),
                        c
                ));
            }

            clearTable();
            rows = Pemesanan.tampil();
            for (model.Pemesanan p : rows) {
                addTableRow(new Object[]{
                        p.getIdPemesanan(),
                        customerMap.getOrDefault(p.getIdCustomer(), String.valueOf(p.getIdCustomer())),
                        p.getTanggalPemesanan(),
                        p.getTotalHarga(),
                        p.getStatusPemesanan()
                });
            }
        }

        @SuppressWarnings("unchecked")
        private model.Pemesanan buildFromForm() {
            ComboItem<model.Customer> custItem = (ComboItem<model.Customer>) cbCustomer.getSelectedItem();
            if (custItem == null) {
                showWarning("Pastikan data Customer sudah dibuat di menu Master Data terlebih dahulu!");
                return null;
            }
            Integer total = parsePositiveIntField(txtTotalHarga, "Total Harga");
            if (total == null) {
                return null;
            }
            model.Pemesanan p = new model.Pemesanan();
            p.setIdCustomer(custItem.getId());
            p.setTotalHarga(total);
            p.setStatusPemesanan((String) cbStatus.getSelectedItem());
            return p;
        }

        @Override
        protected void handleAdd() {
            model.Pemesanan p = buildFromForm();
            if (p == null) {
                return;
            }
            if (Pemesanan.tambah(p)) {
                showInfo("Pemesanan berhasil ditambahkan.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menambahkan pemesanan.");
            }
        }

        @Override
        protected void handleUpdate() {
            Integer id = parseOptionalId(txtId, "pemesanan");
            if (id == null) {
                return;
            }
            model.Pemesanan p = buildFromForm();
            if (p == null) {
                return;
            }
            p.setIdPemesanan(id);
            if (Pemesanan.ubah(p)) {
                showInfo("Pemesanan berhasil diubah.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal mengubah pemesanan.");
            }
        }

        @Override
        protected void handleDelete() {
            Integer id = parseOptionalId(txtId, "pemesanan");
            if (id == null || !confirmDelete("pemesanan")) {
                return;
            }
            if (Pemesanan.hapus(id)) {
                showInfo("Pemesanan berhasil dihapus.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menghapus pemesanan (mungkin sudah memiliki detail/pembayaran/ulasan).");
            }
        }

        @Override
        protected void onRowSelected(int rowIndex) {
            if (rowIndex >= 0 && rowIndex < rows.size()) {
                model.Pemesanan p = rows.get(rowIndex);
                txtId.setText(String.valueOf(p.getIdPemesanan()));
                selectComboById(cbCustomer, p.getIdCustomer());
                txtTotalHarga.setText(String.valueOf(p.getTotalHarga()));
                cbStatus.setSelectedItem(p.getStatusPemesanan());
            }
        }

        @Override
        protected void clearForm() {
            txtId.setText("");
            txtTotalHarga.setText("");
            cbStatus.setSelectedIndex(0);
            table.clearSelection();
        }
    }

    private static class DetailPemesananPanel extends BaseCrudPanel {
        private final JTextField txtId = createReadOnlyField();
        private final JComboBox<ComboItem<model.Pemesanan>> cbPemesanan = new JComboBox<>();
        private final JComboBox<ComboItem<model.DetailJasa>> cbDetailJasa = new JComboBox<>();
        private final JTextField txtHargaJasa = new JTextField();
        private final JTextField txtSubtotal = new JTextField();
        private List<model.DetailPemesanan> rows = new ArrayList<>();

        DetailPemesananPanel() {
            super(
                    "Detail Pemesanan",
                    "Kelola item jasa pada setiap transaksi pemesanan",
                    new String[]{"ID", "ID Pemesanan", "Nama Jasa", "Harga Jasa", "Subtotal"}
            );
            cbDetailJasa.addActionListener(e -> autoFillPriceFromSelectedJasa());

            addFormField("ID Detail Pemesanan (Otomatis)", txtId);
            addFormField("Pemesanan", cbPemesanan);
            addFormField("Detail Jasa", cbDetailJasa);
            addFormField("Harga Jasa (Rp)", txtHargaJasa);
            addFormField("Subtotal (Rp)", txtSubtotal);
            finishFormLayout();
            refreshData();
        }

        @SuppressWarnings("unchecked")
        private void autoFillPriceFromSelectedJasa() {
            ComboItem<model.DetailJasa> item = (ComboItem<model.DetailJasa>) cbDetailJasa.getSelectedItem();
            if (item != null && item.getValue() != null && txtId.getText().isEmpty()) {
                int harga = item.getValue().getHargaJasa();
                txtHargaJasa.setText(String.valueOf(harga));
                txtSubtotal.setText(String.valueOf(harga));
            }
        }

        @Override
        public void refreshData() {
            cbPemesanan.removeAllItems();
            for (model.Pemesanan p : Pemesanan.tampil()) {
                cbPemesanan.addItem(new ComboItem<>(
                        p.getIdPemesanan(),
                        "Order #" + p.getIdPemesanan() + " (" + p.getStatusPemesanan() + ")",
                        p
                ));
            }

            cbDetailJasa.removeAllItems();
            Map<Integer, String> jasaMap = new HashMap<>();
            for (model.DetailJasa d : DetailJasa.tampil()) {
                jasaMap.put(d.getIdDetailJasa(), d.getNamaJasa());
                cbDetailJasa.addItem(new ComboItem<>(
                        d.getIdDetailJasa(),
                        d.getIdDetailJasa() + " - " + d.getNamaJasa() + " (Rp" + d.getHargaJasa() + ")",
                        d
                ));
            }

            clearTable();
            rows = DetailPemesanan.tampil();
            for (model.DetailPemesanan dp : rows) {
                addTableRow(new Object[]{
                        dp.getIdDetailPemesanan(),
                        "Order #" + dp.getIdPemesanan(),
                        jasaMap.getOrDefault(dp.getIdDetailJasa(), String.valueOf(dp.getIdDetailJasa())),
                        dp.getHargaJasa(),
                        dp.getSubtotal()
                });
            }
        }

        @SuppressWarnings("unchecked")
        private model.DetailPemesanan buildFromForm() {
            ComboItem<model.Pemesanan> orderItem = (ComboItem<model.Pemesanan>) cbPemesanan.getSelectedItem();
            ComboItem<model.DetailJasa> jasaItem = (ComboItem<model.DetailJasa>) cbDetailJasa.getSelectedItem();
            if (orderItem == null || jasaItem == null) {
                showWarning("Pastikan Pemesanan dan Detail Jasa sudah tersedia terlebih dahulu!");
                return null;
            }
            Integer harga = parsePositiveIntField(txtHargaJasa, "Harga Jasa");
            Integer subtotal = parsePositiveIntField(txtSubtotal, "Subtotal");
            if (harga == null || subtotal == null) {
                return null;
            }
            model.DetailPemesanan dp = new model.DetailPemesanan();
            dp.setIdPemesanan(orderItem.getId());
            dp.setIdDetailJasa(jasaItem.getId());
            dp.setHargaJasa(harga);
            dp.setSubtotal(subtotal);
            return dp;
        }

        @Override
        protected void handleAdd() {
            model.DetailPemesanan dp = buildFromForm();
            if (dp == null) {
                return;
            }
            if (DetailPemesanan.tambah(dp)) {
                showInfo("Detail pemesanan berhasil ditambahkan.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menambahkan detail pemesanan.");
            }
        }

        @Override
        protected void handleUpdate() {
            Integer id = parseOptionalId(txtId, "detail pemesanan");
            if (id == null) {
                return;
            }
            model.DetailPemesanan dp = buildFromForm();
            if (dp == null) {
                return;
            }
            dp.setIdDetailPemesanan(id);
            if (DetailPemesanan.ubah(dp)) {
                showInfo("Detail pemesanan berhasil diubah.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal mengubah detail pemesanan.");
            }
        }

        @Override
        protected void handleDelete() {
            Integer id = parseOptionalId(txtId, "detail pemesanan");
            if (id == null || !confirmDelete("detail pemesanan")) {
                return;
            }
            if (DetailPemesanan.hapus(id)) {
                showInfo("Detail pemesanan berhasil dihapus.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menghapus detail pemesanan.");
            }
        }

        @Override
        protected void onRowSelected(int rowIndex) {
            if (rowIndex >= 0 && rowIndex < rows.size()) {
                model.DetailPemesanan dp = rows.get(rowIndex);
                txtId.setText(String.valueOf(dp.getIdDetailPemesanan()));
                selectComboById(cbPemesanan, dp.getIdPemesanan());
                selectComboById(cbDetailJasa, dp.getIdDetailJasa());
                txtHargaJasa.setText(String.valueOf(dp.getHargaJasa()));
                txtSubtotal.setText(String.valueOf(dp.getSubtotal()));
            }
        }

        @Override
        protected void clearForm() {
            txtId.setText("");
            txtHargaJasa.setText("");
            txtSubtotal.setText("");
            table.clearSelection();
        }
    }

    private static class PembayaranPanel extends BaseCrudPanel {
        private final JTextField txtId = createReadOnlyField();
        private final JComboBox<ComboItem<model.Pemesanan>> cbPemesanan = new JComboBox<>();
        private final JTextField txtJumlah = new JTextField();
        private final JTextField txtBukti = new JTextField();
        private final JComboBox<String> cbStatus = new JComboBox<>(
                new String[]{"menunggu", "lunas", "ditolak"}
        );
        private final JCheckBox chkWaktuSekarang = new JCheckBox("Catat waktu pembayaran saat ini", true);
        private List<model.Pembayaran> rows = new ArrayList<>();

        PembayaranPanel() {
            super(
                    "Transaksi Pembayaran",
                    "Kelola konfirmasi pembayaran untuk setiap pemesanan",
                    new String[]{"ID", "ID Pemesanan", "Tanggal Bayar", "Jumlah", "Bukti", "Status"}
            );
            chkWaktuSekarang.setOpaque(false);
            cbPemesanan.addActionListener(e -> autoFillJumlahFromOrder());

            addFormField("ID Pembayaran (Otomatis)", txtId);
            addFormField("Pemesanan", cbPemesanan);
            addFormField("Jumlah Pembayaran (Rp)", txtJumlah);
            addFormField("Bukti Pembayaran", txtBukti);
            addFormField("Status Pembayaran", cbStatus);
            addFormField("Tanggal Pembayaran", chkWaktuSekarang);
            finishFormLayout();
            refreshData();
        }

        @SuppressWarnings("unchecked")
        private void autoFillJumlahFromOrder() {
            ComboItem<model.Pemesanan> item = (ComboItem<model.Pemesanan>) cbPemesanan.getSelectedItem();
            if (item != null && item.getValue() != null && txtId.getText().isEmpty()) {
                txtJumlah.setText(String.valueOf(item.getValue().getTotalHarga()));
            }
        }

        @Override
        public void refreshData() {
            cbPemesanan.removeAllItems();
            for (model.Pemesanan p : Pemesanan.tampil()) {
                cbPemesanan.addItem(new ComboItem<>(
                        p.getIdPemesanan(),
                        "Order #" + p.getIdPemesanan() + " - Rp" + p.getTotalHarga(),
                        p
                ));
            }

            clearTable();
            rows = Pembayaran.tampil();
            for (model.Pembayaran pb : rows) {
                addTableRow(new Object[]{
                        pb.getIdPembayaran(),
                        "Order #" + pb.getIdPemesanan(),
                        pb.getTanggalPembayaran(),
                        pb.getJumlahPembayaran(),
                        pb.getBuktiPembayaran(),
                        pb.getStatusPembayaran()
                });
            }
        }

        @SuppressWarnings("unchecked")
        private model.Pembayaran buildFromForm() {
            ComboItem<model.Pemesanan> orderItem = (ComboItem<model.Pemesanan>) cbPemesanan.getSelectedItem();
            if (orderItem == null) {
                showWarning("Pastikan data Pemesanan sudah tersedia terlebih dahulu!");
                return null;
            }
            Integer jumlah = parsePositiveIntField(txtJumlah, "Jumlah Pembayaran");
            if (jumlah == null) {
                return null;
            }
            model.Pembayaran pb = new model.Pembayaran();
            pb.setIdPemesanan(orderItem.getId());
            pb.setJumlahPembayaran(jumlah);
            pb.setBuktiPembayaran(txtBukti.getText().trim());
            pb.setStatusPembayaran((String) cbStatus.getSelectedItem());
            pb.setTanggalPembayaran(chkWaktuSekarang.isSelected() ? new Timestamp(System.currentTimeMillis()) : null);
            return pb;
        }

        @Override
        protected void handleAdd() {
            model.Pembayaran pb = buildFromForm();
            if (pb == null) {
                return;
            }
            if (Pembayaran.tambah(pb)) {
                showInfo("Pembayaran berhasil ditambahkan.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menambahkan pembayaran (1 pemesanan hanya boleh punya 1 pembayaran).");
            }
        }

        @Override
        protected void handleUpdate() {
            Integer id = parseOptionalId(txtId, "pembayaran");
            if (id == null) {
                return;
            }
            model.Pembayaran pb = buildFromForm();
            if (pb == null) {
                return;
            }
            pb.setIdPembayaran(id);
            if (Pembayaran.ubah(pb)) {
                showInfo("Pembayaran berhasil diubah.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal mengubah pembayaran.");
            }
        }

        @Override
        protected void handleDelete() {
            Integer id = parseOptionalId(txtId, "pembayaran");
            if (id == null || !confirmDelete("pembayaran")) {
                return;
            }
            if (Pembayaran.hapus(id)) {
                showInfo("Pembayaran berhasil dihapus.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menghapus pembayaran.");
            }
        }

        @Override
        protected void onRowSelected(int rowIndex) {
            if (rowIndex >= 0 && rowIndex < rows.size()) {
                model.Pembayaran pb = rows.get(rowIndex);
                txtId.setText(String.valueOf(pb.getIdPembayaran()));
                selectComboById(cbPemesanan, pb.getIdPemesanan());
                txtJumlah.setText(String.valueOf(pb.getJumlahPembayaran()));
                txtBukti.setText(pb.getBuktiPembayaran() != null ? pb.getBuktiPembayaran() : "");
                cbStatus.setSelectedItem(pb.getStatusPembayaran());
                chkWaktuSekarang.setSelected(pb.getTanggalPembayaran() != null);
            }
        }

        @Override
        protected void clearForm() {
            txtId.setText("");
            txtJumlah.setText("");
            txtBukti.setText("");
            cbStatus.setSelectedIndex(0);
            chkWaktuSekarang.setSelected(true);
            table.clearSelection();
        }
    }

    private static class UlasanPanel extends BaseCrudPanel {
        private final JTextField txtId = createReadOnlyField();
        private final JComboBox<ComboItem<model.Pemesanan>> cbPemesanan = new JComboBox<>();
        private final JComboBox<Integer> cbRating = new JComboBox<>(new Integer[]{5, 4, 3, 2, 1});
        private final JTextArea txtKomentar = new JTextArea(4, 20);
        private List<model.Ulasan> rows = new ArrayList<>();

        UlasanPanel() {
            super(
                    "Ulasan Customer",
                    "Kelola rating dan komentar customer terhadap pemesanan",
                    new String[]{"ID", "ID Pemesanan", "Rating", "Komentar", "Tanggal Ulasan"}
            );
            txtKomentar.setLineWrap(true);
            txtKomentar.setWrapStyleWord(true);
            JScrollPane komentarScroll = new JScrollPane(txtKomentar);
            komentarScroll.setPreferredSize(new Dimension(0, 84));

            addFormField("ID Ulasan (Otomatis)", txtId);
            addFormField("Pemesanan", cbPemesanan);
            addFormField("Rating (1 - 5)", cbRating);
            addFormField("Komentar", komentarScroll);
            finishFormLayout();
            refreshData();
        }

        @Override
        public void refreshData() {
            cbPemesanan.removeAllItems();
            for (model.Pemesanan p : Pemesanan.tampil()) {
                cbPemesanan.addItem(new ComboItem<>(
                        p.getIdPemesanan(),
                        "Order #" + p.getIdPemesanan() + " (" + p.getStatusPemesanan() + ")",
                        p
                ));
            }

            clearTable();
            rows = Ulasan.tampil();
            for (model.Ulasan u : rows) {
                addTableRow(new Object[]{
                        u.getIdUlasan(),
                        "Order #" + u.getIdPemesanan(),
                        u.getRating() + " / 5",
                        u.getKomentar(),
                        u.getTanggalUlasan()
                });
            }
        }

        @SuppressWarnings("unchecked")
        private model.Ulasan buildFromForm() {
            ComboItem<model.Pemesanan> orderItem = (ComboItem<model.Pemesanan>) cbPemesanan.getSelectedItem();
            if (orderItem == null) {
                showWarning("Pastikan data Pemesanan sudah tersedia terlebih dahulu!");
                return null;
            }
            Integer rating = (Integer) cbRating.getSelectedItem();
            model.Ulasan u = new model.Ulasan();
            u.setIdPemesanan(orderItem.getId());
            u.setRating(rating != null ? rating : 5);
            u.setKomentar(txtKomentar.getText().trim());
            return u;
        }

        @Override
        protected void handleAdd() {
            model.Ulasan u = buildFromForm();
            if (u == null) {
                return;
            }
            if (Ulasan.tambah(u)) {
                showInfo("Ulasan berhasil ditambahkan.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menambahkan ulasan (1 pemesanan hanya boleh punya 1 ulasan).");
            }
        }

        @Override
        protected void handleUpdate() {
            Integer id = parseOptionalId(txtId, "ulasan");
            if (id == null) {
                return;
            }
            model.Ulasan u = buildFromForm();
            if (u == null) {
                return;
            }
            u.setIdUlasan(id);
            if (Ulasan.ubah(u)) {
                showInfo("Ulasan berhasil diubah.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal mengubah ulasan.");
            }
        }

        @Override
        protected void handleDelete() {
            Integer id = parseOptionalId(txtId, "ulasan");
            if (id == null || !confirmDelete("ulasan")) {
                return;
            }
            if (Ulasan.hapus(id)) {
                showInfo("Ulasan berhasil dihapus.");
                clearForm();
                refreshData();
            } else {
                showError("Gagal menghapus ulasan.");
            }
        }

        @Override
        protected void onRowSelected(int rowIndex) {
            if (rowIndex >= 0 && rowIndex < rows.size()) {
                model.Ulasan u = rows.get(rowIndex);
                txtId.setText(String.valueOf(u.getIdUlasan()));
                selectComboById(cbPemesanan, u.getIdPemesanan());
                cbRating.setSelectedItem(u.getRating());
                txtKomentar.setText(u.getKomentar() != null ? u.getKomentar() : "");
            }
        }

        @Override
        protected void clearForm() {
            txtId.setText("");
            cbRating.setSelectedIndex(0);
            txtKomentar.setText("");
            table.clearSelection();
        }
    }
}
