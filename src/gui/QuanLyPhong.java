package gui;

import java.awt.BorderLayout;
import java.awt.Color;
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

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.table.DefaultTableModel;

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

    public QuanLyPhong() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ================= TOP =================
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Search =====
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 4;
        searchField = new JTextField("Tìm kiếm");
        searchField.setForeground(Color.GRAY);
        searchField.setPreferredSize(new Dimension(300, 30));
        topPanel.add(searchField, gbc);

        gbc.gridx = 4;
        gbc.gridwidth = 1;
        JButton btnSearch = new JButton("🔍");
        btnSearch.setPreferredSize(new Dimension(60, 30));
        topPanel.add(btnSearch, gbc);

        gbc.gridx = 5;
        JButton btnRefresh = new JButton("↻");
        btnRefresh.setPreferredSize(new Dimension(60, 30));
        topPanel.add(btnRefresh, gbc);

        // ===== Bộ lọc =====
        gbc.gridy = 1;
        gbc.gridx = 0;
        topPanel.add(new JLabel("Loại Phòng:"), gbc);

        gbc.gridx = 1;
        cbLoaiPhong = new JComboBox<>(new String[]{"Tất cả", "Tiêu chuẩn 1 giường đơn", "Tiêu chuẩn 2 giường đơn", "Tiêu chuẩn 1 giường đôi"
        		, "Cao cấp 1 giường đơn", "Cao cấp 2 giường đơn", "Cao cấp 1 giường đôi", "Hạng sang giường Queen", "Hạng sang giường King", "Thượng hạng"});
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
        btnLoc.setPreferredSize(new Dimension(40, 25));
        btnLoc.setToolTipText("Lọc");
        topPanel.add(btnLoc, gbc);

        add(topPanel, BorderLayout.NORTH);

        // ================= CENTER =================
        String[] columnNames = {"Mã phòng", "Tên phòng", "Loại phòng", "số tầng", "Số người ở tối đa", "Trạng thái", "Giá phòng"};

        tableModel = new DefaultTableModel(columnNames, 20) {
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
        table.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        table.getColumnModel().getColumn(0).setPreferredWidth(30);

        JScrollPane scrollPane = new JScrollPane(table,
        	    JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
        	    JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
        add(scrollPane, BorderLayout.CENTER);

        // ================= BOTTOM =================
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        bottomPanel.setBackground(Color.WHITE);
        btnThemPhong = new JButton("Thêm phòng");
        btnChinhSuaPhong = new JButton("Chỉnh sửa thông tin phòng");

        JButton[] buttons = {btnThemPhong, btnChinhSuaPhong};
        for (JButton btn : buttons) {
            Dimension size = btn.getPreferredSize();
            btn.setPreferredSize(new Dimension(size.width + 20, 40));
            btn.setBackground(new Color(40, 60, 80));
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            bottomPanel.add(btn);
        }
        add(bottomPanel, BorderLayout.SOUTH);


        // ===== Add Listeners =====
        addEventListeners();
        
        loadDataToTable();
        btnThemPhong.addActionListener(e -> new ThemPhong());
        btnChinhSuaPhong.addActionListener(e -> new ChinhSuaPhong());
    }
    // =================== HÀM RIÊNG ======================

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

       
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                handleTableClick();
            }
        });

    }

    private void handleTableClick() {
        int row = table.getSelectedRow();
        if (row != -1) {
            Object maNhanVien = table.getValueAt(row, 1);
            Object loaiTenNhanVien = table.getValueAt(row, 2);

            
            Object[] NhanVien = {maNhanVien, loaiTenNhanVien};
            
            System.out.println("Bạn đã chọn hàng: " + row);
            System.out.println("Mã phiếu: " + NhanVien[0]);
        }
    }
    private void loadDataToTable() {
        tableModel.setRowCount(0);
        for (int i = 0; i < 50; i++) {
            tableModel.addRow(new Object[]{i + 1});
        }
    }
}