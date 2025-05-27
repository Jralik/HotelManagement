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
import java.util.List;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import dao.DAO_LoaiPhong;
import dao.DAO_Phong;
import entity.LoaiPhong;
import entity.Phong;
import overlayUI.ChinhSuaPhong;
import overlayUI.ThemPhong;

public class QuanLyPhong extends JPanel {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    private JComboBox<String> cbLoaiPhong, cbTrangThai;
    private JButton btnLoc;
    private JButton btnThemPhong;
    private JButton btnChinhSuaPhong;
    
    private DAO_Phong phongDAO;
    private DAO_LoaiPhong loaiPhongDAO;
	private JButton btnRefresh;
	
	// Thêm các hằng số màu sắc và border
    private static final Color BUTTON_COLOR = new Color(70, 130, 180); // #4682B4
    private static final Color BUTTON_HOVER_COLOR = new Color(90, 155, 212); // #5A9BD4
    private static final Color INPUT_BORDER_OUTER = new Color(169, 169, 169); // #A9A9A9
    private static final Color INPUT_BORDER_INNER = new Color(211, 211, 211); // #D3D3D3
    private static final Border doubleBorder = BorderFactory.createCompoundBorder(
    		BorderFactory.createLineBorder(INPUT_BORDER_OUTER, 1),
            BorderFactory.createLineBorder(INPUT_BORDER_INNER, 2)
    );

    public QuanLyPhong() {
        phongDAO = new DAO_Phong();
		loaiPhongDAO = new DAO_LoaiPhong();
        
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ================= TOP =================
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        // Thêm viền 2 gạch phía dưới
        Border line1 = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY);
        Border space = BorderFactory.createEmptyBorder(0, 0, 1, 0);
        Border doubleBottom = BorderFactory.createCompoundBorder(line1, BorderFactory.createCompoundBorder(space, line1));
        topPanel.setBorder(doubleBottom);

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
        JButton btnSearch = new JButton("🔍");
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
        topPanel.add(new JLabel("Loại Phòng:"), gbc);

        gbc.gridx = 1;
        cbLoaiPhong = new JComboBox<>();
        cbLoaiPhong.addItem("Tất cả");
        try {
            for (LoaiPhong lp : loaiPhongDAO.getTatCaLoaiPhong()) {
                cbLoaiPhong.addItem(lp.getTenLoaiPhong());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải loại phòng: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        cbLoaiPhong.setPreferredSize(new Dimension(170, 25));
        topPanel.add(cbLoaiPhong, gbc);

        gbc.gridx = 2;
        topPanel.add(new JLabel("Trạng thái:"), gbc);

        gbc.gridx = 3;
        cbTrangThai = new JComboBox<>(new String[]{"Tất cả", "Đang bảo trì", "Đang hoạt động"});
        cbTrangThai.setPreferredSize(new Dimension(130, 25));
        topPanel.add(cbTrangThai, gbc);
        
        gbc.gridx = 4;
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
        String[] columnNames = {"Mã phòng", "Tên phòng", "Loại phòng", "Số tầng", "Số người ở tối đa", "Trạng thái", "Giá phòng"};

        tableModel = new DefaultTableModel(columnNames, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(Color.BLACK);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setReorderingAllowed(false);
        table.setCellSelectionEnabled(true);
        table.setRowSelectionAllowed(true);
        table.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JScrollPane scrollPane = new JScrollPane(table,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
        add(scrollPane, BorderLayout.CENTER);

        // ================= BOTTOM =================
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        bottomPanel.setBackground(Color.WHITE);
        // Thêm viền 2 gạch phía trên
        Border line2 = BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY);
        Border space1 = BorderFactory.createEmptyBorder(1, 0, 0, 0);
        Border doubleTop = BorderFactory.createCompoundBorder(line2, BorderFactory.createCompoundBorder(space1, line2));
        bottomPanel.setBorder(doubleTop);
        btnThemPhong = new JButton("Thêm phòng");
        btnChinhSuaPhong = new JButton("Chỉnh sửa thông tin phòng");

        JButton[] buttons = {btnThemPhong, btnChinhSuaPhong};
        for (JButton btn : buttons) {
            Dimension size = btn.getPreferredSize();
            btn.setPreferredSize(new Dimension(size.width + 20, 40));
            btn.setBackground(new Color(70, 130, 180));
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            bottomPanel.add(btn);
        }
        add(bottomPanel, BorderLayout.SOUTH);

        // ===== Add Listeners =====
        addEventListeners();
        
        loadDataToTable();
        
        btnThemPhong.addActionListener(e -> {
            ThemPhong themPhong = new ThemPhong();
            themPhong.setVisible(true);
            themPhong.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                    loadDataToTable();
                }
            });
        });
        
        btnChinhSuaPhong.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng cần chỉnh sửa", "", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String maPhong = table.getValueAt(selectedRow, 0).toString();
            try {
                Phong phong = phongDAO.timPhongTheoMa(maPhong);
                if (phong != null) {
                    ChinhSuaPhong chinhSua = new ChinhSuaPhong(phong);
                    chinhSua.setVisible(true);
                    chinhSua.addWindowListener(new java.awt.event.WindowAdapter() {
                        @Override
                        public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                            loadDataToTable();
                        }
                    });
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi tải thông tin phòng: " + ex.getMessage(), "", JOptionPane.ERROR_MESSAGE);
            }
        });
        setupTableRowHighlighting();
    }

    private void addEventListeners() {
        searchField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (searchField.getText().equals("Tìm kiếm")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Tìm kiếm");
                    searchField.setForeground(Color.GRAY);
                }
            }
        });

        btnLoc.addActionListener(e -> {
            String loaiPhong = cbLoaiPhong.getSelectedItem().toString();
            String trangThai = cbTrangThai.getSelectedItem().toString();
            String keyword = searchField.getText().equals("Tìm kiếm") ? "" : searchField.getText();
            
            try {
                List<Phong> dsPhong = phongDAO.getTatCaPhong();
                List<Phong> filtered = new ArrayList<>();
                
                for (Phong p : dsPhong) {
                    boolean matchLoai = loaiPhong.equals("Tất cả") || 
                                      p.getLoaiPhong().getTenLoaiPhong().equals(loaiPhong);
                    
                    boolean matchTrangThai = trangThai.equals("Tất cả") || 
                                           (trangThai.equals("Đang bảo trì") && p.getTrangThai().equals("Bảo trì")) || 
                                           (trangThai.equals("Đang hoạt động") && !p.getTrangThai().equals("Bảo trì"));
                    
                    boolean matchSearch = keyword.isEmpty() || 
                                        p.getMaPhong().contains(keyword) || 
                                        p.getTenPhong().contains(keyword);
                    
                    if (matchLoai && matchTrangThai && matchSearch) {
                        filtered.add(p);
                    }
                }
                
                updateTableData(filtered);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi lọc phòng: " + ex.getMessage(), "", JOptionPane.ERROR_MESSAGE);
            }
        });
        
//        AbstractButton btnRefresh = null;
//		btnRefresh.addActionListener(e -> loadDataToTable());
    }
    
    private void setupTableRowHighlighting() {
        // Set up row selection mode
        table.setRowSelectionAllowed(true);
        table.setColumnSelectionAllowed(false); // Disable column selection to focus on rows

        // Add ListSelectionListener to handle row selection
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) { // Prevent multiple triggers during selection
                table.repaint(); // Repaint the table to apply the highlight
            }
        });

        // Set a custom renderer to highlight the selected row
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                          boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                // Highlight the entire row if it is selected
                if (table.getSelectedRow() == row) {
                    c.setBackground(new Color(184, 207, 229)); // Light blue highlight for selected row
                    c.setForeground(Color.BLACK);
                } else {
                    c.setBackground(table.getBackground()); // Default background
                    c.setForeground(table.getForeground()); // Default foreground
                }

                return c;
            }
        });
    }

    private void loadDataToTable() {
        try {
            List<Phong> dsPhong = phongDAO.getTatCaPhong();
            updateTableData(dsPhong);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu phòng: " + e.getMessage(), "", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateTableData(List<Phong> dsPhong) {
        tableModel.setRowCount(0);
        for (Phong p : dsPhong) {
            LoaiPhong lp = p.getLoaiPhong();
            tableModel.addRow(new Object[]{
                p.getMaPhong(),
                p.getTenPhong(),
                lp.getTenLoaiPhong(),
                p.getSoTang(),
                lp.getSoNguoiO(),
                p.getTrangThai(),
                String.format("%,.0f VNĐ", lp.getGiaPhong())
            });
        }
    }
}