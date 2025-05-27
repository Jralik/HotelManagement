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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.JOptionPane;

import dao.DAO_KhuyenMai;
import entity.KhuyenMai;
import overlayUI.TaoKhuyenMai;
import overlayUI.ChinhSuaKhuyenMai;

public class QuanLyKhuyenMai extends JPanel {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    private JComboBox<String> cbTrangThai;
    private JButton  btnTaoKM, btnChinhSuaKM;
    private JPanel bottomPanel;
    private DAO_KhuyenMai daoKhuyenMai;
    private List<KhuyenMai> dsKhuyenMai;
    private static QuanLyKhuyenMai instance;
    
    // Thêm các hằng số màu sắc và border
    private static final Color BUTTON_COLOR = new Color(70, 130, 180); // #4682B4
    private static final Color BUTTON_HOVER_COLOR = new Color(90, 155, 212); // #5A9BD4
    private static final Color INPUT_BORDER_OUTER = new Color(169, 169, 169); // #A9A9A9
    private static final Color INPUT_BORDER_INNER = new Color(211, 211, 211); // #D3D3D3
    private static final Border doubleBorder = BorderFactory.createCompoundBorder(
    		BorderFactory.createLineBorder(INPUT_BORDER_OUTER, 1),
            BorderFactory.createLineBorder(INPUT_BORDER_INNER, 2)
    );

    public QuanLyKhuyenMai() throws SQLException {
        daoKhuyenMai = new DAO_KhuyenMai();
        instance = this;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        initComponents();
        addEventListeners();
        loadDataToTable();
    }

    public static QuanLyKhuyenMai getInstance() {
        return instance;
    }

    private void initComponents() {
        initTopPanel();
        initCenterPanel();
        initBottomPanel();
    }

    private void initTopPanel() {
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Search components
        searchField = new JTextField("Tìm kiếm theo mã hoặc tên");
        searchField.setForeground(Color.GRAY);
        searchField.setPreferredSize(new Dimension(300, 30));
        searchField.setBorder(doubleBorder);
        searchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (searchField.getText().equals("Tìm kiếm theo mã hoặc tên")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Tìm kiếm theo mã hoặc tên");
                    searchField.setForeground(Color.GRAY);
                }
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        topPanel.add(searchField, gbc);

        

        gbc.gridx = 4;
        gbc.gridwidth = 1;

        JButton btnRefresh = new JButton("↻");
        btnRefresh.setPreferredSize(new Dimension(60, 30));
        btnRefresh.setBackground(BUTTON_COLOR);
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        btnRefresh.setBorder(doubleBorder);
        btnRefresh.addActionListener(e -> {
            try {
                refreshData();
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        });

        gbc.gridx = 5;
        topPanel.add(btnRefresh, gbc);

        // Filter components
        gbc.gridy = 1;
        gbc.gridx = 0;
        topPanel.add(new JLabel("Trạng thái:"), gbc);

        cbTrangThai = new JComboBox<>(new String[]{"Tất cả", "Đang hoạt động", "Ngừng hoạt động"});
        cbTrangThai.setPreferredSize(new Dimension(150, 25));
        cbTrangThai.addActionListener(e -> filterByStatus());

        gbc.gridx = 1;
        topPanel.add(cbTrangThai, gbc);

        Border line1 = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY);
        Border space = BorderFactory.createEmptyBorder(0, 0, 1, 0);
        Border doubleBottom = BorderFactory.createCompoundBorder(line1, BorderFactory.createCompoundBorder(space, line1));
        topPanel.setBorder(doubleBottom);

        add(topPanel, BorderLayout.NORTH);
    }

    private void initCenterPanel() {
    	
        String[] columnNames = {"STT", "Mã khuyến mãi", "Tên khuyến mãi", "Trạng thái", "Giảm giá", "Mô tả"};

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(35); // Chiều cao mặc định, sẽ được điều chỉnh động
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(Color.BLACK);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        //table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Tắt tự động điều chỉnh kích thước cột
        // Đặt chiều rộng cho từng cột
        TableColumn column;
        column = table.getColumnModel().getColumn(0); // STT
        column.setPreferredWidth(100);
        column = table.getColumnModel().getColumn(1); // Mã khuyến mãi
        column.setPreferredWidth(150);
        column = table.getColumnModel().getColumn(2); // Tên khuyến mãi
        column.setPreferredWidth(200);
        column = table.getColumnModel().getColumn(3); // Trạng thái
        column.setPreferredWidth(200);
        column = table.getColumnModel().getColumn(4); // Giảm giá
        column.setPreferredWidth(90);
        column = table.getColumnModel().getColumn(5); // Mô tả
        column.setPreferredWidth(400); // Tăng chiều rộng cột Mô tả để lấp đầy không gian

        // Tính toán chiều rộng tổng của các cột
        int totalWidth = 100 + 150 + 150 + 100 + 90 + 400; // Tổng chiều rộng của tất cả cột
        table.setPreferredScrollableViewportSize(new Dimension(totalWidth, table.getRowHeight() * 5)); // Đặt kích thước tối thiểu

        // Custom renderer cho cột STT (căn giữa)
        table.getColumnModel().getColumn(0).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                   boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(JLabel.CENTER);
                return this;
            }
        });

        // Custom renderer cho cột Mô tả (hiển thị đầy đủ, tự động xuống dòng)
        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            private JTextArea textArea = new JTextArea();

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                   boolean isSelected, boolean hasFocus, int row, int column) {
                textArea.setText(value != null ? value.toString() : "");
                textArea.setWrapStyleWord(true); // Xuống dòng theo từ
                textArea.setLineWrap(true); // Tự động xuống dòng
                textArea.setFont(table.getFont()); // Giữ font giống bảng
                textArea.setBackground(isSelected ? table.getSelectionBackground() : table.getBackground());
                textArea.setForeground(isSelected ? table.getSelectionForeground() : table.getForeground());
                textArea.setBorder(null);

                // Điều chỉnh chiều cao hàng dựa trên nội dung
                int width = table.getColumnModel().getColumn(column).getWidth();
                textArea.setSize(width, Integer.MAX_VALUE);
                int rowHeight = textArea.getPreferredSize().height + 10; // Thêm padding
                if (table.getRowHeight(row) != rowHeight) {
                    table.setRowHeight(row, rowHeight);
                }

                return textArea;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initBottomPanel() {
        bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        btnTaoKM = createActionButton("Tạo khuyến mãi", new Color(70, 130, 180));
        btnChinhSuaKM = createActionButton("Chỉnh sửa", new Color(70, 130, 180));

        bottomPanel.add(btnTaoKM);
        bottomPanel.add(btnChinhSuaKM);
        
        Border line2 = BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY);
        Border space1 = BorderFactory.createEmptyBorder(1, 0, 0, 0);
        Border doubleTop = BorderFactory.createCompoundBorder(line2, BorderFactory.createCompoundBorder(space1, line2));
        bottomPanel.setBorder(doubleTop);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JButton createActionButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(150, 40));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        return btn;
    }

    private void addEventListeners() {
        // Sự kiện click đúp trên bảng
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    try {
                        openEditDialog();
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }
                }
            }
        });

        // Sự kiện nút tạo khuyến mãi
        btnTaoKM.addActionListener(e -> {
            TaoKhuyenMai dialog = new TaoKhuyenMai(QuanLyKhuyenMai.this);
            dialog.setVisible(true);
            if (dialog.isSaved()) {
                try {
                    refreshData();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
        });

        // Sự kiện nút chỉnh sửa
        btnChinhSuaKM.addActionListener(e -> {
            try {
                openEditDialog();
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        });

        // Sự kiện nhập từ khóa tìm kiếm
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                searchKhuyenMai();
            }
        });
    }

    private void openEditDialog() throws SQLException {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            showWarningMessage("Vui lòng chọn khuyến mãi cần chỉnh sửa");
            return;
        }

        String maKM = table.getValueAt(selectedRow, 1).toString();
        String tenKM = table.getValueAt(selectedRow, 2).toString();
        String giamGia = table.getValueAt(selectedRow, 4).toString().replace("%", "");
        String trangThai = table.getValueAt(selectedRow, 3).toString();
        String moTa = table.getValueAt(selectedRow, 5).toString();

        ChinhSuaKhuyenMai dialog = new ChinhSuaKhuyenMai(QuanLyKhuyenMai.this);
        dialog.setKhuyenMaiInfo(maKM, tenKM, giamGia, trangThai, moTa);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            refreshData();
        }
    }

    private void loadDataToTable() throws SQLException {
        tableModel.setRowCount(0);
        dsKhuyenMai = daoKhuyenMai.getAllKhuyenMai();
        updateTableData(dsKhuyenMai);
    }

    private void updateTableData(List<KhuyenMai> dsKhuyenMai) {
        tableModel.setRowCount(0);
        int stt = 1;
        for (KhuyenMai km : dsKhuyenMai) {
            tableModel.addRow(new Object[]{
                stt++,
                km.getMaKhuyenMai(),
                km.getTenKhuyenMai(),
                km.getTrangThai(),
                km.getGiamGia() + "%",
                km.getMoTa()
            });
        }
    }

    public void refreshTableData() throws SQLException {
        SwingUtilities.invokeLater(() -> {
            try {
                loadDataToTable();
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this,
                    "Lỗi khi tải dữ liệu: " + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void refreshData() throws SQLException {
        searchField.setText("Tìm kiếm theo mã hoặc tên");
        searchField.setForeground(Color.GRAY);
        cbTrangThai.setSelectedItem("Tất cả");
        loadDataToTable();
    }

    private void searchKhuyenMai() {
        String keyword = searchField.getText().trim();
        try {
            List<KhuyenMai> dsTimKiem;
            if (keyword.isEmpty() || keyword.equals("Tìm kiếm theo mã hoặc tên")) {
                dsTimKiem = daoKhuyenMai.getAllKhuyenMai();
            } else {
                dsTimKiem = daoKhuyenMai.timKhuyenMaiTheoMaHoacTen(keyword);
            }
            
            String status = (String) cbTrangThai.getSelectedItem();
            if (!status.equalsIgnoreCase("Tất cả")) {
                dsTimKiem.removeIf(km -> !km.getTrangThai().equals(status));
            }
            
            updateTableData(dsTimKiem);
        } catch (SQLException e) {
            e.printStackTrace();
            showWarningMessage("Lỗi khi tìm kiếm: " + e.getMessage());
        }
    }

    private void filterByStatus() {
        String status = (String) cbTrangThai.getSelectedItem();
        try {
            List<KhuyenMai> dsLoc = daoKhuyenMai.locKhuyenMaiTheoTrangThai(status);
            updateTableData(dsLoc);
        } catch (SQLException e) {
            e.printStackTrace();
            showWarningMessage("Lỗi khi lọc: " + e.getMessage());
        }
    }

    private void applyFilters() {
        String keyword = searchField.getText().trim();
        String status = (String) cbTrangThai.getSelectedItem();
        
        try {
            List<KhuyenMai> dsKhuyenMai;
            
            if (keyword.isEmpty() || keyword.equals("Tìm kiếm theo mã hoặc tên")) {
                dsKhuyenMai = daoKhuyenMai.locKhuyenMaiTheoTrangThai(status);
            } else {
                dsKhuyenMai = daoKhuyenMai.timKhuyenMaiTheoMaHoacTen(keyword);
                if (!status.equalsIgnoreCase("Tất cả")) {
                    dsKhuyenMai.removeIf(km -> !km.getTrangThai().equals(status));
                }
            }
            
            updateTableData(dsKhuyenMai);
        } catch (SQLException e) {
            e.printStackTrace();
            showWarningMessage("Lỗi khi áp dụng bộ lọc: " + e.getMessage());
        }
    }

    private void showWarningMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Cảnh báo", JOptionPane.WARNING_MESSAGE);
    }

    private void showSuccessMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Thành công", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showInfoMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Thông tin", JOptionPane.INFORMATION_MESSAGE);
    }
}