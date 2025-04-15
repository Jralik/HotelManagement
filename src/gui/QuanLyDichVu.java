package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import overlayUI.TaoComBo;
import overlayUI.TaoDichVu;
import overlayUI.ChinhSuaDichVu;

public class QuanLyDichVu extends JPanel {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    private JComboBox<String> cbLoaiDichVu, cbTrangThai;
    private JButton btnLoc, btnSearch, btnRefresh;
    private JButton btnTaoDichVu, btnTaoCombo, btnChinhSua;

    public QuanLyDichVu() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        add(initTopPanel(), BorderLayout.NORTH);
        add(initTablePanel(), BorderLayout.CENTER);
        add(initBottomPanel(), BorderLayout.SOUTH);

        addEventListeners();
        loadDataToTable();
    }

    // ==================== INIT UI ====================
    private JPanel initTopPanel() {
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Search field
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 4;
        searchField = new JTextField("Tìm kiếm");
        searchField.setForeground(Color.GRAY);
        searchField.setPreferredSize(new Dimension(300, 30));
        topPanel.add(searchField, gbc);

        // Buttons
        gbc.gridwidth = 1;
        gbc.gridx = 4;
        btnSearch = new JButton("🔍");
        btnSearch.setPreferredSize(new Dimension(60, 30));
        topPanel.add(btnSearch, gbc);

        gbc.gridx = 5;
        btnRefresh = new JButton("↻");
        btnRefresh.setPreferredSize(new Dimension(60, 30));
        topPanel.add(btnRefresh, gbc);

        // Filters
        gbc.gridy = 1;
        gbc.gridx = 0;
        topPanel.add(new JLabel("Combo dịch vụ:"), gbc);

        gbc.gridx = 1;
        cbLoaiDichVu = new JComboBox<>(new String[]{"Tất cả", "Ăn uống", "Giải trí", "Vệ sinh"});
        cbLoaiDichVu.setPreferredSize(new Dimension(130, 25));
        topPanel.add(cbLoaiDichVu, gbc);

        gbc.gridx = 2;
        topPanel.add(new JLabel("Trạng thái:"), gbc);

        gbc.gridx = 3;
        cbTrangThai = new JComboBox<>(new String[]{"Tất cả", "Đang hoạt động", "Không còn hoạt động"});
        cbTrangThai.setPreferredSize(new Dimension(130, 25));
        topPanel.add(cbTrangThai, gbc);

        gbc.gridx = 4;
        btnLoc = new JButton(new ImageIcon(new ImageIcon("img//filter den.png")
                .getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT)));
        btnLoc.setPreferredSize(new Dimension(40, 25));
        btnLoc.setToolTipText("Lọc");
        topPanel.add(btnLoc, gbc);

        return topPanel;
    }

    private JScrollPane initTablePanel() {
        String[] columnNames = {"STT", "Mã dịch vụ", "Tên dịch vụ", "Tên combo", "Trạng thái", "Giá dịch vụ", "Mô tả"};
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
        table.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        table.getColumnModel().getColumn(0).setPreferredWidth(30);

        JScrollPane scrollPane = new JScrollPane(table,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
        return scrollPane;
    }

    private JPanel initBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        bottomPanel.setBackground(Color.WHITE);

        btnTaoDichVu = createStyledButton("Tạo dịch vụ");
        btnTaoCombo = createStyledButton("Tạo combo");
        btnChinhSua = createStyledButton("Chỉnh sửa dịch vụ");

        bottomPanel.add(btnTaoDichVu);
        bottomPanel.add(btnTaoCombo);
        bottomPanel.add(btnChinhSua);

        return bottomPanel;
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        Dimension size = btn.getPreferredSize();
        btn.setPreferredSize(new Dimension(new Dimension(size.width + 20, 40)));
        btn.setBackground(new Color(40, 60, 80));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        return btn;
    }

    // ==================== EVENTS ====================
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

        // Mở giao diện tương ứng khi click nút
        btnTaoDichVu.addActionListener(e -> new TaoDichVu());
        btnTaoCombo.addActionListener(e -> new TaoComBo());
        btnChinhSua.addActionListener(e -> new ChinhSuaDichVu());
    }


    private void handleTableClick() {
        int row = table.getSelectedRow();
        if (row != -1) {
            Object maDichVu = table.getValueAt(row, 1);
            Object tenDichVu = table.getValueAt(row, 2);
            System.out.println("Bạn đã chọn hàng: " + row);
            System.out.println("Mã dịch vụ: " + maDichVu + ", Tên dịch vụ: " + tenDichVu);
        }
    }

    private void loadDataToTable() {
        tableModel.setRowCount(0);
        for (int i = 0; i < 50; i++) {
            tableModel.addRow(new Object[]{
                    i + 1, "DV" + i, "Dịch vụ " + i, "Combo " + (i % 3),
                    i % 2 == 0 ? "Đang hoạt động" : "Không còn hoạt động",
                    (i + 1) * 10000, "Mô tả dịch vụ " + i
            });
        }
    }
}
