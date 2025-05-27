package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import dao.DAO_KhachHang;
import entity.KhachHang;
import overlayUI.ChinhSuaKhachHang;
import overlayUI.ThemKhachHang;

public class QuanLyKhachHang extends JPanel {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    private JComboBox<String> cbLoaiKhachHang;
    private JButton btnLoc;
    private JButton btnThemKhachHang;
    private JButton btnChinhSuaKhachHang;
    private JButton btnSearch;
    private java.util.List<Object[]> danhSachKhachHang = new ArrayList<>();
    private JButton btnRefresh;

    // Define color palette
    private static final Color BACKGROUND_COLOR = new Color(245, 246, 245); // #F5F6F5
    private static final Color TABLE_HEADER_COLOR = new Color(43, 58, 85); // #2B3A55
    private static final Color SELECTED_ROW_COLOR = new Color(178, 223, 219); // #B2DFDB
    private static final Color BUTTON_COLOR = new Color(70, 130, 180); // #4682B4
    private static final Color BUTTON_HOVER_COLOR = new Color(90, 155, 212); // #5A9BD4
    private static final Color TEXT_COLOR = new Color(51, 51, 51); // #333333
    private static final Color INPUT_BORDER_OUTER = new Color(169, 169, 169); // #A9A9A9
    private static final Color INPUT_BORDER_INNER = new Color(211, 211, 211); // #D3D3D3

    public QuanLyKhachHang() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        // Create double border for table and inputs
        Border doubleBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(INPUT_BORDER_OUTER, 1),
            BorderFactory.createLineBorder(INPUT_BORDER_INNER, 2)
        );

        // ================= TOP =================
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(BACKGROUND_COLOR);

        // Thêm viền 2 gạch phía dưới
        Border line1 = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY);
        Border space = BorderFactory.createEmptyBorder(0, 0, 1, 0);
        Border doubleBottom = BorderFactory.createCompoundBorder(line1, BorderFactory.createCompoundBorder(space, line1));
        topPanel.setBorder(doubleBottom);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        

        // ===== Search =====
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 4;
        searchField = new JTextField("Tìm kiếm");
        searchField.setForeground(Color.GRAY);
        searchField.setPreferredSize(new Dimension(300, 30));
        searchField.setBorder(doubleBorder);
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));
        topPanel.add(searchField, gbc);

        gbc.gridx = 4;
        gbc.gridwidth = 1;
        btnSearch = new JButton("🔍");
        btnSearch.setPreferredSize(new Dimension(60, 30));
        btnSearch.setBackground(BUTTON_COLOR);
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        btnSearch.setBorder(doubleBorder);
        topPanel.add(btnSearch, gbc);

        gbc.gridx = 5;
        btnRefresh = new JButton("↻");
        btnRefresh.setPreferredSize(new Dimension(60, 30));
        btnRefresh.setBackground(BUTTON_COLOR);
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        btnRefresh.setBorder(doubleBorder);
        topPanel.add(btnRefresh, gbc);

        // ===== Bộ lọc =====
        gbc.gridy = 1;
        gbc.gridx = 0;
        JLabel loaiKhachHangLabel = new JLabel("Loại Khách hàng");
        loaiKhachHangLabel.setForeground(TEXT_COLOR);
        loaiKhachHangLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        topPanel.add(loaiKhachHangLabel, gbc);

        gbc.gridx = 1;
        cbLoaiKhachHang = new JComboBox<>(new String[]{"Tất cả", "Khách trong nước", "Khách nước ngoài"});
        cbLoaiKhachHang.setPreferredSize(new Dimension(130, 30));
        cbLoaiKhachHang.setBackground(Color.WHITE);
        cbLoaiKhachHang.setForeground(TEXT_COLOR);
        cbLoaiKhachHang.setBorder(doubleBorder);
        cbLoaiKhachHang.setFont(new Font("Arial", Font.PLAIN, 13));
        topPanel.add(cbLoaiKhachHang, gbc);

        gbc.gridx = 2;
        ImageIcon iconLoc = new ImageIcon("img//filter den.png");
        Image scaledImage = iconLoc.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
        btnLoc = new JButton(new ImageIcon(scaledImage));
        btnLoc.setPreferredSize(new Dimension(40, 30));
        btnLoc.setBackground(BUTTON_COLOR);
        btnLoc.setForeground(Color.WHITE);
        btnLoc.setFocusPainted(false);
        btnLoc.setBorder(doubleBorder);
        btnLoc.setToolTipText("Lọc");
        topPanel.add(btnLoc, gbc);

        add(topPanel, BorderLayout.NORTH);

        // ================= CENTER =================
        String[] columnNames = {"STT", "Mã khách hàng", "Tên khách hàng", "Địa chỉ", "Số điện thoại", "Số CCCD/Visa"};

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(35);

        // Font chữ rõ ràng, dễ đọc
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        // Header đậm hơn
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(50, 50, 50)); // Màu nền header đậm hơn
        table.getTableHeader().setForeground(Color.WHITE);

        // Không cho phép kéo cột
        table.getTableHeader().setReorderingAllowed(false);

        // Tùy chỉnh chọn dòng
        table.setSelectionBackground(new Color(200, 200, 255)); // Màu nền khi chọn
        table.setSelectionForeground(Color.BLACK);              // Màu chữ khi chọn

        // Cho phép chọn dòng, không chọn cột
        table.setRowSelectionAllowed(true);
        table.setColumnSelectionAllowed(false);

        // Cột đầu tiên rộng hơn một chút
        table.getColumnModel().getColumn(0).setPreferredWidth(40);


        // Apply custom renderer for table
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                          boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (table.getSelectedRow() == row) {
                    c.setBackground(SELECTED_ROW_COLOR);
                    c.setForeground(TEXT_COLOR);
                } else {
                    c.setBackground(Color.WHITE);
                    c.setForeground(TEXT_COLOR);
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
        add(scrollPane, BorderLayout.CENTER);

        // ================= BOTTOM =================
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        bottomPanel.setBackground(BACKGROUND_COLOR);

        // Thêm viền 2 gạch phía trên
        Border line2 = BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY);
        Border space1 = BorderFactory.createEmptyBorder(1, 0, 0, 0);
        Border doubleTop = BorderFactory.createCompoundBorder(line2, BorderFactory.createCompoundBorder(space1, line2));
        bottomPanel.setBorder(doubleTop);

        btnThemKhachHang = new JButton("Thêm khách Hàng");
        btnChinhSuaKhachHang = new JButton("Chỉnh sửa khách hàng");

        JButton[] buttons = {btnThemKhachHang, btnChinhSuaKhachHang};
        for (JButton btn : buttons) {
            Dimension size = btn.getPreferredSize();
            btn.setPreferredSize(new Dimension(size.width + 20, 40));
            btn.setBackground(BUTTON_COLOR);
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(doubleBorder);
            // Add hover effect
            btn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(BUTTON_HOVER_COLOR);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(BUTTON_COLOR);
                }
            });
            bottomPanel.add(btn);
        }
        add(bottomPanel, BorderLayout.SOUTH);

        // ===== Add Listeners =====
        addEventListeners();
        loadDataToTable();
    }

    // =================== HÀM RIÊNG ======================

    private void addEventListeners() {
        searchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (searchField.getText().equals("Tìm kiếm")) {
                    searchField.setText("");
                    searchField.setForeground(TEXT_COLOR);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Tìm kiếm");
                    searchField.setForeground(Color.GRAY);
                }
            }
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleTableClick();
            }
        });

        btnThemKhachHang.addActionListener(e -> {
            JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(QuanLyKhachHang.this);
            boolean result = ThemKhachHang.showDialog(parentFrame);
            if (result) {
                loadDataToTable();
            }
        });

        btnChinhSuaKhachHang.addActionListener(e -> {
            xuLyChinhSua();
        });

        btnRefresh.addActionListener(e -> {
            try {
                handleRefresh();
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        });

        btnSearch.addActionListener(e -> handleSearch());
        btnLoc.addActionListener(e -> handleFilter());
    }

    private void xuLyChinhSua() {
        String maKhachHang = handleTableClick();
        if (maKhachHang != null) {
            JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(QuanLyKhachHang.this);
            ChinhSuaKhachHang dialog = new ChinhSuaKhachHang(parentFrame, maKhachHang);
            dialog.setVisible(true);
            if (dialog.isSuccess()) {
                loadDataToTable();
            }
        } else {
            JOptionPane.showMessageDialog(QuanLyKhachHang.this,
                    "Hãy nhấp chọn khách hàng trước!",
                    "",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void handleSearch() {
        String tuKhoa = searchField.getText().trim().toLowerCase();
        try {
            if (tuKhoa.isEmpty() || tuKhoa.equalsIgnoreCase("tìm kiếm")) {
                searchField.requestFocus();
                JOptionPane.showMessageDialog(QuanLyKhachHang.this,
                        "Hãy nhập từ khóa để tìm kiếm!",
                        "",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            tableModel.setRowCount(0); // Clear current table
            for (Object[] row : danhSachKhachHang) {
                // Extract fields for searching
                String maKH = row[1].toString().toLowerCase(); // Mã khách hàng
                String diaChi = row[3].toString().toLowerCase(); // Địa chỉ
                String sdt = row[4].toString().toLowerCase(); // Số điện thoại
                String cccdVisa = row[5].toString().toLowerCase(); // Số CCCD/Visa

                // Check if any field contains the search keyword
                if (maKH.contains(tuKhoa) || 
                    diaChi.contains(tuKhoa) || 
                    sdt.contains(tuKhoa) || 
                    cccdVisa.contains(tuKhoa)) {
                    tableModel.addRow(row);
                }
            }

            // Show message if no results found
            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(QuanLyKhachHang.this,
                        "Không tìm thấy khách hàng phù hợp với từ khóa: " + searchField.getText(),
                        "",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(QuanLyKhachHang.this,
                    "Lỗi khi thực hiện tìm kiếm: " + ex.getMessage(),
                    "",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleFilter() {
        if (danhSachKhachHang.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Không có dữ liệu khách hàng để lọc",
                    "",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int selectedIndex = cbLoaiKhachHang.getSelectedIndex();
        tableModel.setRowCount(0);
        int count = 0;

        for (Object[] row : danhSachKhachHang) {
            String soCMND_Visa = row[5].toString();

            switch (selectedIndex) {
                case 0: // Tất cả
                    tableModel.addRow(row);
                    count++;
                    break;
                case 1: // Khách trong nước
                    if (soCMND_Visa.matches("\\d{12}")) {
                        tableModel.addRow(row);
                        count++;
                    }
                    break;
                case 2: // Khách nước ngoài
                    if (!soCMND_Visa.matches("\\d{12}")) {
                        tableModel.addRow(row);
                        count++;
                    }
                    break;
            }
        }

        if (count == 0) {
            JOptionPane.showMessageDialog(this,
                    "Không tìm thấy khách hàng nào phù hợp",
                    "",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleRefresh() throws SQLException {
        searchField.setText("Tìm kiếm");
        searchField.setForeground(Color.GRAY);
        cbLoaiKhachHang.setSelectedIndex(0);
        loadDataToTable();
    }

    private String handleTableClick() {
        int row = table.getSelectedRow();
        if (row != -1) {
            return table.getValueAt(row, 1).toString().trim();
        }
        return null;
    }

    public void loadDataToTable() {
        tableModel.setRowCount(0);
        danhSachKhachHang.clear();

        ArrayList<KhachHang> dsKH;
        try {
            dsKH = DAO_KhachHang.getDanhSachKhachHang();
            if (dsKH == null || dsKH.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không có dữ liệu khách hàng", "", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int stt = 1;
            for (KhachHang kh : dsKH) {
                Object[] row = {
                        stt++,
                        kh.getMaKhachHang(),
                        kh.getTenKhachHang(),
                        kh.getDiaChi(),
                        kh.getSoDienThoai(),
                        kh.getSoCMND_Visa()
                };
                danhSachKhachHang.add(row);
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Lỗi khi tải dữ liệu: " + e.getMessage(),
                    "",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}