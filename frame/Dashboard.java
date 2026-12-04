package frame;

import controller.Customer;
import controller.DetailJasa;
import controller.DetailPemesanan;
import controller.Editor;
import controller.KategoriJasa;
import controller.Pembayaran;
import controller.Pemesanan;
import controller.Ulasan;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Jendela utama Dashboard aplikasi SekilaSrv yang menghubungkan
 * halaman Ringkasan, MasterData, Transaksi, dan Laporan.
 */
public class Dashboard extends JFrame {

    private static final Color SIDEBAR_BG = new Color(15, 23, 42);
    private static final Color SIDEBAR_ACTIVE = new Color(37, 99, 235);
    private static final Color SIDEBAR_IDLE = new Color(30, 41, 59);
    private static final Color PAGE_BG = new Color(245, 247, 250);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final Map<String, JButton> navButtons = new LinkedHashMap<>();

    private final MasterData masterDataPanel = new MasterData();
    private final Transaksi transaksiPanel = new Transaksi();
    private final Laporan laporanPanel = new Laporan();

    private JLabel lblCountKategori;
    private JLabel lblCountEditor;
    private JLabel lblCountCustomer;
    private JLabel lblCountJasa;
    private JLabel lblCountPemesanan;
    private JLabel lblCountDetailPemesanan;
    private JLabel lblCountPembayaran;
    private JLabel lblCountUlasan;

    public Dashboard() {
        setTitle("SekilaSrv - Dashboard Manajemen Jasa Editing");
        Rectangle bounds = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        setSize(Math.min(1160, bounds.width - 20), Math.min(680, bounds.height - 20));
        setMinimumSize(new Dimension(880, 520));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        contentPanel.add(createOverviewPanel(), "Dashboard");
        contentPanel.add(masterDataPanel, "Master Data");
        contentPanel.add(transaksiPanel, "Transaksi");
        contentPanel.add(laporanPanel, "Laporan");

        add(createSidebar(), BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        navigateTo("Dashboard");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(215, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(18, 14, 18, 14));

        JLabel brand = new JLabel("SekilaSrv");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(LEFT_ALIGNMENT);

        JLabel brandSub = new JLabel("Sistem Jasa Editing");
        brandSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        brandSub.setForeground(new Color(148, 163, 184));
        brandSub.setAlignmentX(LEFT_ALIGNMENT);

        sidebar.add(brand);
        sidebar.add(Box.createRigidArea(new Dimension(0, 4)));
        sidebar.add(brandSub);
        sidebar.add(Box.createRigidArea(new Dimension(0, 22)));

        addSidebarButton(sidebar, "Dashboard");
        addSidebarButton(sidebar, "Master Data");
        addSidebarButton(sidebar, "Transaksi");
        addSidebarButton(sidebar, "Laporan");

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("Database Terhubung");
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(new Color(74, 222, 128));
        footer.setAlignmentX(LEFT_ALIGNMENT);
        sidebar.add(footer);

        return sidebar;
    }

    private void addSidebarButton(JPanel sidebar, String key) {
        JButton btn = new JButton(key);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(SIDEBAR_IDLE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setAlignmentX(LEFT_ALIGNMENT);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> navigateTo(key));

        navButtons.put(key, btn);
        sidebar.add(btn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
    }

    private JPanel createOverviewPanel() {
        JPanel page = new JPanel(new BorderLayout(16, 16));
        page.setBackground(PAGE_BG);
        page.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);

        JPanel titleBox = new JPanel();
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.setOpaque(false);

        JLabel title = new JLabel("Dashboard Utama SekilaSrv");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(15, 23, 42));

        JLabel subtitle = new JLabel("Ringkasan jumlah data dari Controller -> Service -> Database");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 116, 139));

        titleBox.add(title);
        titleBox.add(Box.createRigidArea(new Dimension(0, 4)));
        titleBox.add(subtitle);

        JButton btnRefresh = new JButton("Refresh Data");
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setBackground(SIDEBAR_ACTIVE);
        btnRefresh.setOpaque(true);
        btnRefresh.setBorderPainted(false);
        btnRefresh.setFocusPainted(false);
        btnRefresh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRefresh.setPreferredSize(new Dimension(140, 36));
        btnRefresh.addActionListener(e -> refreshOverviewCounts());

        topRow.add(titleBox, BorderLayout.WEST);
        topRow.add(btnRefresh, BorderLayout.EAST);
        page.add(topRow, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 4, 14, 14));
        grid.setOpaque(false);

        lblCountKategori = new JLabel("0");
        lblCountEditor = new JLabel("0");
        lblCountCustomer = new JLabel("0");
        lblCountJasa = new JLabel("0");
        lblCountPemesanan = new JLabel("0");
        lblCountDetailPemesanan = new JLabel("0");
        lblCountPembayaran = new JLabel("0");
        lblCountUlasan = new JLabel("0");

        grid.add(createStatCard("Kategori Jasa", lblCountKategori, new Color(37, 99, 235), "Master Data"));
        grid.add(createStatCard("Editor", lblCountEditor, new Color(124, 58, 237), "Master Data"));
        grid.add(createStatCard("Customer", lblCountCustomer, new Color(16, 185, 129), "Master Data"));
        grid.add(createStatCard("Detail Jasa", lblCountJasa, new Color(245, 158, 11), "Master Data"));
        grid.add(createStatCard("Pemesanan", lblCountPemesanan, new Color(239, 68, 68), "Transaksi"));
        grid.add(createStatCard("Detail Pemesanan", lblCountDetailPemesanan, new Color(14, 165, 233), "Transaksi"));
        grid.add(createStatCard("Pembayaran", lblCountPembayaran, new Color(22, 163, 74), "Transaksi"));
        grid.add(createStatCard("Ulasan", lblCountUlasan, new Color(217, 70, 239), "Transaksi"));

        page.add(grid, BorderLayout.CENTER);
        return page;
    }

    private JPanel createStatCard(String labelText, JLabel valueLabel, Color accent, String targetSection) {
        JPanel card = new JPanel(new BorderLayout(8, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 1, 1, 1, accent),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        JLabel title = new JLabel(labelText);
        title.setFont(new Font("Segoe UI", Font.BOLD, 14));
        title.setForeground(new Color(51, 65, 85));

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(new Color(15, 23, 42));

        JButton btnOpen = new JButton("Kelola ->");
        btnOpen.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnOpen.setForeground(accent);
        btnOpen.setBackground(new Color(248, 250, 252));
        btnOpen.setOpaque(true);
        btnOpen.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));
        btnOpen.setFocusPainted(false);
        btnOpen.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnOpen.setPreferredSize(new Dimension(0, 30));
        btnOpen.addActionListener(e -> navigateTo(targetSection));

        card.add(title, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(btnOpen, BorderLayout.SOUTH);
        return card;
    }

    private void refreshOverviewCounts() {
        lblCountKategori.setText(String.valueOf(KategoriJasa.tampil().size()));
        lblCountEditor.setText(String.valueOf(Editor.tampil().size()));
        lblCountCustomer.setText(String.valueOf(Customer.tampil().size()));
        lblCountJasa.setText(String.valueOf(DetailJasa.tampil().size()));
        lblCountPemesanan.setText(String.valueOf(Pemesanan.tampil().size()));
        lblCountDetailPemesanan.setText(String.valueOf(DetailPemesanan.tampil().size()));
        lblCountPembayaran.setText(String.valueOf(Pembayaran.tampil().size()));
        lblCountUlasan.setText(String.valueOf(Ulasan.tampil().size()));
    }

    private void navigateTo(String key) {
        for (Map.Entry<String, JButton> entry : navButtons.entrySet()) {
            boolean active = entry.getKey().equals(key);
            entry.getValue().setBackground(active ? SIDEBAR_ACTIVE : SIDEBAR_IDLE);
        }

        switch (key) {
            case "Dashboard" -> refreshOverviewCounts();
            case "Master Data" -> masterDataPanel.refreshData();
            case "Transaksi" -> transaksiPanel.refreshData();
            case "Laporan" -> laporanPanel.refreshData();
            default -> {
            }
        }
        cardLayout.show(contentPanel, key);
    }
}
