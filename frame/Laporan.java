package frame;

import controller.Customer;
import controller.DetailJasa;
import controller.Pembayaran;
import controller.Pemesanan;
import controller.Ulasan;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Panel Laporan untuk menampilkan ringkasan pendapatan, status transaksi,
 * rata-rata rating, filter laporan, dan ekspor CSV melalui layer controller.
 */
public class Laporan extends JPanel {

    private static final Color PAGE_BG = new Color(245, 247, 250);
    private static final Color BORDER_COLOR = new Color(226, 232, 240);

    private final JLabel lblTotalOrder = new JLabel("0");
    private final JLabel lblPendapatanLunas = new JLabel("Rp0");
    private final JLabel lblTotalJasa = new JLabel("0");
    private final JLabel lblRataRating = new JLabel("-");

    private final JComboBox<String> cbFilterStatus = new JComboBox<>(
            new String[]{"Semua", "menunggu", "diproses", "selesai", "dibatalkan"}
    );
    private final DefaultTableModel tableModel;
    private final JTable table;

    public Laporan() {
        setLayout(new BorderLayout(16, 16));
        setBackground(PAGE_BG);
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        // Top section: header + KPI cards
        JPanel topContainer = new JPanel(new BorderLayout(12, 12));
        topContainer.setOpaque(false);

        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setOpaque(false);

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 2, 2));
        titleBox.setOpaque(false);
        JLabel title = new JLabel("Laporan Transaksi & Kinerja");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(15, 23, 42));
        JLabel subtitle = new JLabel("Rekap pemesanan, pembayaran lunas, dan ulasan pelanggan");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(100, 116, 139));
        titleBox.add(title);
        titleBox.add(subtitle);

        JPanel filterBox = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        filterBox.setOpaque(false);
        filterBox.add(new JLabel("Filter Status:"));
        cbFilterStatus.addActionListener(e -> refreshData());
        filterBox.add(cbFilterStatus);

        JButton btnRefresh = createButton("Refresh", new Color(37, 99, 235));
        btnRefresh.addActionListener(e -> refreshData());
        filterBox.add(btnRefresh);

        JButton btnExport = createButton("Export CSV", new Color(22, 163, 74));
        btnExport.addActionListener(e -> exportCsv());
        filterBox.add(btnExport);

        headerRow.add(titleBox, BorderLayout.WEST);
        headerRow.add(filterBox, BorderLayout.EAST);

        JPanel kpiGrid = new JPanel(new GridLayout(1, 4, 14, 14));
        kpiGrid.setOpaque(false);
        kpiGrid.add(createKpiCard("Total Pemesanan", lblTotalOrder, new Color(37, 99, 235)));
        kpiGrid.add(createKpiCard("Pendapatan Lunas", lblPendapatanLunas, new Color(22, 163, 74)));
        kpiGrid.add(createKpiCard("Layanan Jasa Aktif", lblTotalJasa, new Color(245, 158, 11)));
        kpiGrid.add(createKpiCard("Rata-rata Rating", lblRataRating, new Color(124, 58, 237)));

        topContainer.add(headerRow, BorderLayout.NORTH);
        topContainer.add(kpiGrid, BorderLayout.CENTER);
        add(topContainer, BorderLayout.NORTH);

        // Table card
        JPanel tableCard = new JPanel(new BorderLayout(8, 8));
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));

        JLabel tableTitle = new JLabel("Rincian Laporan Pemesanan");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tableTitle.setForeground(new Color(30, 41, 59));
        tableCard.add(tableTitle, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{
                        "ID Order", "Customer", "Tanggal Order",
                        "Total Harga", "Status Order", "Status Bayar",
                        "Jumlah Bayar", "Rating"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(241, 245, 249));
        table.setGridColor(BORDER_COLOR);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        tableCard.add(scroll, BorderLayout.CENTER);
        add(tableCard, BorderLayout.CENTER);

        refreshData();
    }

    public void refreshData() {
        List<model.Pemesanan> orders = Pemesanan.tampil();
        List<model.Customer> customers = Customer.tampil();
        List<model.Pembayaran> payments = Pembayaran.tampil();
        List<model.Ulasan> reviews = Ulasan.tampil();
        List<model.DetailJasa> services = DetailJasa.tampil();

        Map<Integer, String> customerNames = new HashMap<>();
        for (model.Customer c : customers) {
            customerNames.put(c.getIdCustomer(), c.getNamaCustomer());
        }

        Map<Integer, model.Pembayaran> paymentByOrder = new HashMap<>();
        long pendapatanLunas = 0;
        for (model.Pembayaran pb : payments) {
            paymentByOrder.put(pb.getIdPemesanan(), pb);
            if ("lunas".equalsIgnoreCase(pb.getStatusPembayaran())) {
                pendapatanLunas += pb.getJumlahPembayaran();
            }
        }

        Map<Integer, model.Ulasan> reviewByOrder = new HashMap<>();
        int sumRating = 0;
        for (model.Ulasan u : reviews) {
            reviewByOrder.put(u.getIdPemesanan(), u);
            sumRating += u.getRating();
        }

        NumberFormat rupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        lblTotalOrder.setText(String.valueOf(orders.size()));
        lblPendapatanLunas.setText(rupiah.format(pendapatanLunas));
        lblTotalJasa.setText(String.valueOf(services.size()));
        lblRataRating.setText(
                reviews.isEmpty() ? "-" : String.format(Locale.US, "%.1f / 5", (double) sumRating / reviews.size())
        );

        String selectedStatus = (String) cbFilterStatus.getSelectedItem();
        tableModel.setRowCount(0);

        for (model.Pemesanan p : orders) {
            if (selectedStatus != null && !"Semua".equals(selectedStatus)
                    && !selectedStatus.equalsIgnoreCase(p.getStatusPemesanan())) {
                continue;
            }
            model.Pembayaran pb = paymentByOrder.get(p.getIdPemesanan());
            model.Ulasan u = reviewByOrder.get(p.getIdPemesanan());

            tableModel.addRow(new Object[]{
                    p.getIdPemesanan(),
                    customerNames.getOrDefault(p.getIdCustomer(), "ID " + p.getIdCustomer()),
                    p.getTanggalPemesanan(),
                    p.getTotalHarga(),
                    p.getStatusPemesanan(),
                    pb != null ? pb.getStatusPembayaran() : "Belum bayar",
                    pb != null ? pb.getJumlahPembayaran() : 0,
                    u != null ? (u.getRating() + " / 5") : "-"
            });
        }
    }

    private void exportCsv() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("laporan_sekilasrv.csv"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File target = chooser.getSelectedFile();
        try (PrintWriter writer = new PrintWriter(new FileWriter(target))) {
            for (int c = 0; c < tableModel.getColumnCount(); c++) {
                writer.print(escapeCsv(tableModel.getColumnName(c)));
                writer.print(c < tableModel.getColumnCount() - 1 ? "," : "\n");
            }
            for (int r = 0; r < tableModel.getRowCount(); r++) {
                for (int c = 0; c < tableModel.getColumnCount(); c++) {
                    Object val = tableModel.getValueAt(r, c);
                    writer.print(escapeCsv(val != null ? val.toString() : ""));
                    writer.print(c < tableModel.getColumnCount() - 1 ? "," : "\n");
                }
            }
            JOptionPane.showMessageDialog(this, "Laporan berhasil diekspor ke:\n" + target.getAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengekspor CSV: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String escapeCsv(String text) {
        return "\"" + text.replace("\"", "\"\"") + "\"";
    }

    private JPanel createKpiCard(String titleText, JLabel valueLabel, Color accent) {
        JPanel card = new JPanel(new BorderLayout(4, 6));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 1, 1, 1, accent),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));

        JLabel title = new JLabel(titleText);
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(new Color(71, 85, 105));

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valueLabel.setForeground(new Color(15, 23, 42));

        card.add(title, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(105, 30));
        return btn;
    }
}
