package gui;

import custom.CustomSearchBar;
import dao.DAO_CaLam;
import dao.DAO_NhanVien;
import entity.CaLam;
import entity.NhanVien;
import overlayUI.KetCa;
import overlayUI.MoCa;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.text.DecimalFormat;

public class MoCa_KetCa extends JPanel {
    private JDateChooser dateChooserTuNgay;
    private JDateChooser dateChooserDenNgay;
    private CustomSearchBar searchBox;
    private JTextField txtSearch;
    private JButton btnSearch;
    private JButton btnMenu;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> thongKeComboBox;
    private JTextField nguoiHienTaiField;
    private DAO_CaLam daoCaLam;
    private DAO_NhanVien daoNhanVien;
    private NhanVien nhanVienHienTai;
    private JComboBox<String> statusComboBox;
    private JButton moCaButton; 

    public MoCa_KetCa(NhanVien nhanVien) {
        this.nhanVienHienTai = nhanVien;
        this.daoCaLam = new DAO_CaLam();
        this.daoNhanVien = new DAO_NhanVien();
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));

        // ===== TOP PANEL: Search Bar và Bộ lọc =====
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(new Color(30, 30, 45));
        topPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        topPanel.setPreferredSize(new Dimension(0, 80));

        // Search Box
        searchBox = new CustomSearchBar();
        searchBox.setBackground(new Color(255, 255, 255));
        searchBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(),
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.BLACK),
                    new EmptyBorder(5, 10, 5, 10)
                )
        ));
        topPanel.add(searchBox, BorderLayout.CENTER);

        // ComboBox lọc trạng thái
        statusComboBox = new JComboBox<>(new String[]{"Tất cả", "Đang mở", "Đã đóng"});
        statusComboBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        statusComboBox.setBackground(Color.WHITE);
        statusComboBox.setPreferredSize(new Dimension(150, 40));
        styleComboBox(statusComboBox);
        topPanel.add(statusComboBox, BorderLayout.EAST);

        txtSearch = searchBox.getTxtSearch();
        btnSearch = searchBox.getBtnSearch();
        btnMenu = searchBox.getBtnMenu();
        btnMenu.setVisible(false);

        txtSearch.setFont(new Font("SansSerif", Font.PLAIN, 14));
        styleButton(btnSearch, new Color(100, 150, 255));
        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    loadDataToTable();
                }
            }
        });

        add(topPanel, BorderLayout.NORTH);

        // ===== WEST PANEL: Filter =====
        JPanel westPanel = new JPanel(new GridBagLayout());
        westPanel.setBackground(new Color(255, 245, 245));
        westPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        westPanel.setPreferredSize(new Dimension(250, 0));
        westPanel.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 0, 1, new Color(80, 80, 80)),
                BorderFactory.createCompoundBorder(
                    new EmptyBorder(0, 0, 0, 1),
                    new MatteBorder(0, 0, 0, 1, new Color(50, 50, 50))
                )
        ));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;

        JLabel boLocLabel = new JLabel("Bộ Lọc");
        boLocLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        boLocLabel.setForeground(new Color(50, 50, 50));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        westPanel.add(boLocLabel, gbc);

        // Từ ngày
        gbc.gridy++;
        JLabel tuNgayLabel = new JLabel("Từ ngày");
        tuNgayLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        westPanel.add(tuNgayLabel, gbc);
        dateChooserTuNgay = new JDateChooser();
        dateChooserTuNgay.setDateFormatString("dd/MM/yyyy");
        dateChooserTuNgay.setFont(new Font("SansSerif", Font.PLAIN, 14));
        styleDateChooser(dateChooserTuNgay);
        gbc.gridy++;
        westPanel.add(dateChooserTuNgay, gbc);

        // Đến ngày
        gbc.gridy++;
        JLabel denNgayLabel = new JLabel("Đến ngày");
        denNgayLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        westPanel.add(denNgayLabel, gbc);
        dateChooserDenNgay = new JDateChooser();
        dateChooserDenNgay.setDateFormatString("dd/MM/yyyy");
        dateChooserDenNgay.setFont(new Font("SansSerif", Font.PLAIN, 14));
        styleDateChooser(dateChooserDenNgay);
        gbc.gridy++;
        westPanel.add(dateChooserDenNgay, gbc);

        dateChooserTuNgay.getDateEditor().addPropertyChangeListener(evt -> {
            if ("date".equals(evt.getPropertyName())) {
                Date tuNgay = dateChooserTuNgay.getDate();
                if (tuNgay != null) {
                    dateChooserDenNgay.setMinSelectableDate(tuNgay);
                    Date denNgay = dateChooserDenNgay.getDate();
                    if (denNgay != null && denNgay.before(tuNgay)) {
                        dateChooserDenNgay.setDate(null);
                    }
                }
            }
        });

        dateChooserDenNgay.getDateEditor().addPropertyChangeListener(evt -> {
            if ("date".equals(evt.getPropertyName())) {
                Date denNgay = dateChooserDenNgay.getDate();
                if (denNgay != null) {
                    dateChooserTuNgay.setMaxSelectableDate(denNgay);
                    Date tuNgay = dateChooserTuNgay.getDate();
                    if (tuNgay != null && tuNgay.after(denNgay)) {
                        dateChooserTuNgay.setDate(null);
                    }
                }
            }
        });

        // Nút Reset thời gian
        JButton resetNgayButton = new JButton("Reset Thời Gian");
        styleButton(resetNgayButton, new Color(200, 200, 200));
        resetNgayButton.setForeground(Color.BLACK);
        gbc.gridy++;
        westPanel.add(resetNgayButton, gbc);

        resetNgayButton.addActionListener(e -> {
            dateChooserTuNgay.setDate(null);
            dateChooserDenNgay.setDate(null);
        });

        // Thống kê
        gbc.gridy++;
        JLabel thongKeLabel = new JLabel("Thống Kê");
        thongKeLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        westPanel.add(thongKeLabel, gbc);
        thongKeComboBox = new JComboBox<>(new String[]{"Tất cả", "Theo nhân viên"});
        thongKeComboBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        styleComboBox(thongKeComboBox);
        gbc.gridy++;
        westPanel.add(thongKeComboBox, gbc);

        // Người hiện tại
        gbc.gridy++;
        JLabel nguoiHienTaiLabel = new JLabel("Người hiện tại");
        nguoiHienTaiLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        westPanel.add(nguoiHienTaiLabel, gbc);
        nguoiHienTaiField = new JTextField();
        nguoiHienTaiField.setEditable(false);
        nguoiHienTaiField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        nguoiHienTaiField.setBackground(Color.WHITE);
        nguoiHienTaiField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        gbc.gridy++;
        westPanel.add(nguoiHienTaiField, gbc);

        thongKeComboBox.addActionListener(e -> {
            if (thongKeComboBox.getSelectedIndex() == 1) {
                nguoiHienTaiField.setText(nhanVienHienTai.getTenNhanVien());
            } else {
                nguoiHienTaiField.setText("Tất cả");
            }
        });

        thongKeComboBox.setSelectedIndex(1);
        nguoiHienTaiField.setText(nhanVienHienTai.getTenNhanVien());

        // Nút tìm kiếm
        JButton thongKeButton = new JButton("Tìm Kiếm");
        styleButton(thongKeButton, new Color(100, 150, 255));
        gbc.gridy++;
        westPanel.add(thongKeButton, gbc);

        gbc.gridy++;
        gbc.weighty = 1;
        westPanel.add(Box.createVerticalGlue(), gbc);

        add(westPanel, BorderLayout.WEST);

        // ===== CENTER PANEL: Table =====
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        tableModel = new DefaultTableModel(
                new String[]{"Mã Ca", "Nhân viên", "Giờ bắt đầu", "Giờ kết thúc", "Tiền quỹ", "Trạng thái"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(40);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(30, 30, 45));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(200, 200, 200)); // Set grid color for better visibility
        table.setShowVerticalLines(true); // Enable vertical grid lines
        table.setShowHorizontalLines(true); // Enable horizontal grid lines
        table.setIntercellSpacing(new Dimension(1, 1)); // Add spacing to make grid lines visible
        table.setSelectionBackground(new Color(100, 150, 255, 50));
        table.setSelectionForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                "Danh Sách Ca Làm",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("SansSerif", Font.BOLD, 16)));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // ===== SOUTH PANEL: Buttons =====
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        bottomPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        bottomPanel.setBackground(new Color(220, 220, 230));
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(2, 0, 0, 0, new Color(80, 80, 80)),
                BorderFactory.createCompoundBorder(
                    new EmptyBorder(1, 0, 0, 0),
                    BorderFactory.createCompoundBorder(
                        new MatteBorder(1, 0, 0, 0, new Color(50, 50, 50)),
                        new EmptyBorder(10, 10, 10, 10)
                    )
                )
        ));

        moCaButton = new JButton("Mở Ca"); // Initialize moCaButton
        JButton ketCaButton = new JButton("Kết Ca");
        styleButton(moCaButton, new Color(100, 200, 150));
        styleButton(ketCaButton, new Color(255, 100, 100));

        bottomPanel.add(moCaButton);
        bottomPanel.add(ketCaButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // ===== EVENTS =====
        moCaButton.addActionListener(e -> {
            try {
                CaLam ca = daoCaLam.getCaLamDangHoatDong();
                if (ca != null) {
                    JOptionPane.showMessageDialog(this, "Đã có ca đang mở! Vui lòng kết ca trước khi mở ca mới.", "", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                MoCa dialog = new MoCa(nhanVienHienTai);
                dialog.setVisible(true);
                if (dialog.isSuccess()) loadDataToTable();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi mở ca: " + ex.getMessage(), "", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        ketCaButton.addActionListener(e -> {
            try {
                CaLam ca = daoCaLam.getCaLamDangHoatDong();
                if (ca != null) {
                    KetCa dialog = new KetCa(nhanVienHienTai, ca);
                    dialog.setVisible(true);
                    if (dialog.isSuccess()) loadDataToTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Không có ca nào đang hoạt động!", "", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi kiểm tra ca: " + ex.getMessage(), "", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        thongKeButton.addActionListener(e -> loadDataToTable());
        btnSearch.addActionListener(e -> loadDataToTable());
        statusComboBox.addActionListener(e -> loadDataToTable());

        loadDataToTable();

        SwingUtilities.invokeLater(() -> {
            JTextField tuNgayField = ((JTextField) dateChooserTuNgay.getDateEditor().getUiComponent());
            tuNgayField.addFocusListener(new java.awt.event.FocusAdapter() {
                public void focusGained(java.awt.event.FocusEvent evt) {
                    tuNgayField.selectAll();
                }
            });

            JTextField denNgayField = ((JTextField) dateChooserDenNgay.getDateEditor().getUiComponent());
            denNgayField.addFocusListener(new java.awt.event.FocusAdapter() {
                public void focusGained(java.awt.event.FocusEvent evt) {
                    denNgayField.selectAll();
                }
            });
        });
    }

    private void loadDataToTable() {
        try {
            tableModel.setRowCount(0);
            List<CaLam> dsCaLam = daoCaLam.getTatCaCaLam();

            Date tuNgay = dateChooserTuNgay.getDate();
            Date denNgay = dateChooserDenNgay.getDate();
            boolean locTheoNhanVien = thongKeComboBox.getSelectedIndex() == 1;
            String selectedStatus = (String) statusComboBox.getSelectedItem();
            String keyword = txtSearch.getText().trim().toLowerCase();

            SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat sdfDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            DecimalFormat decimalFormat = new DecimalFormat("#,###"); // Format numbers with commas, no scientific notation

            for (CaLam ca : dsCaLam) {
                boolean match = true;

                // Lọc theo nhân viên
                if (locTheoNhanVien && !ca.getNhanVien().getMaNhanVien().equals(nhanVienHienTai.getMaNhanVien())) {
                    match = false;
                }

                // Lọc ngày
                Date thoiGianMo = java.sql.Timestamp.valueOf(ca.getThoiGianMo());
                if (tuNgay != null && thoiGianMo.before(tuNgay)) match = false;
                if (denNgay != null && thoiGianMo.after(denNgay)) match = false;

                // Lọc trạng thái
                if (!selectedStatus.equals("Tất cả")) {
                    String trangThai = ca.getTrangThai();
                    if (selectedStatus.equals("Đang mở") && !trangThai.equals("Đang mở")) {
                        match = false;
                    }
                    if (selectedStatus.equals("Đã đóng") && !trangThai.equals("Đã đóng")) {
                        match = false;
                    }
                }

                // Lọc từ khóa
                boolean keywordMatch = keyword.isEmpty();
                if (!keyword.isEmpty()) {
                    String rowData = (ca.getMaCaLam() + " " + ca.getNhanVien().getTenNhanVien() + " " 
                                    + ca.getThoiGianMo() + " " + (ca.getThoiGianKet() != null ? ca.getThoiGianKet() : "") 
                                    + " " + ca.getTienQuy() + " " + ca.getTrangThai()).toLowerCase();
                    keywordMatch = rowData.contains(keyword);
                }

                if (match && keywordMatch) {
                    String gioBatDau = sdfDateTime.format(thoiGianMo);
                    String gioKetThuc = ca.getThoiGianKet() != null ? sdfDateTime.format(java.sql.Timestamp.valueOf(ca.getThoiGianKet())) : "";
                    // Format Tiền quỹ to avoid scientific notation
                    String tienQuy = decimalFormat.format(ca.getTienQuy());

                    tableModel.addRow(new Object[]{
                        ca.getMaCaLam(),
                        ca.getNhanVien().getTenNhanVien(),
                        gioBatDau,
                        gioKetThuc,
                        tienQuy, // Use formatted value
                        ca.getTrangThai()
                    });
                }
            }

            // Update "Mở Ca" button state
            CaLam activeCa = daoCaLam.getCaLamDangHoatDong();
            moCaButton.setEnabled(activeCa == null); // Disable button if there is an active shift

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu: " + ex.getMessage(), "", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.isEnabled()) { // Only apply hover effect if button is enabled
                    button.setBackground(bgColor.brighter());
                    button.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(new Color(50, 50, 50), 1),
                            BorderFactory.createEmptyBorder(9, 19, 9, 19)));
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (button.isEnabled()) { // Only reset if button is enabled
                    button.setBackground(bgColor);
                    button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
                }
            }
        });
    }

    private void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));
        comboBox.setBackground(Color.WHITE);
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleDateChooser(JDateChooser dateChooser) {
        dateChooser.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));
        dateChooser.setBackground(Color.WHITE);
        JTextField editor = ((JTextField) dateChooser.getDateEditor().getUiComponent());
        editor.setBorder(null);
        editor.setBackground(Color.WHITE);
    }
}