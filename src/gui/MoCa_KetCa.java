package gui;

import custom.CustomSearchBar;
import overlayUI.KetCa;
import overlayUI.MoCa;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MoCa_KetCa extends JPanel {
    private JDateChooser dateChooserTuNgay;
    private JDateChooser dateChooserDenNgay;
    private CustomSearchBar searchBox;
    private JTextField txtSearch;
    private JButton btnSearch;
    private JButton btnMenu;
    private JTable table;
    private DefaultTableModel tableModel; // Sử dụng DefaultTableModel để thay đổi dữ liệu bảng
    private String[][] tableData; // Lưu dữ liệu gốc để tìm kiếm

    public MoCa_KetCa() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        // Dữ liệu gốc của bảng
        tableData = new String[][]{
                {"CA001", "Nguyễn Văn A", "08:00", "16:00", ""},
                {"CA002", "Trần Thị B", "16:00", "00:00", ""},
                {"CA003", "Lê Văn C", "00:00", "08:00", ""},
                {"CA004", "Đinh Thị D", "10:00", "18:00", "Làm thêm"},
                {"CA005", "Phạm Văn E", "22:00", "06:00", "Ca đêm"}
        };

        // ===== TOP PANEL: Search Bar =====
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        topPanel.setPreferredSize(new Dimension(0, 60));

        searchBox = new CustomSearchBar();
        topPanel.add(searchBox, BorderLayout.CENTER);

        // Lấy các thành phần từ CustomSearchBar
        txtSearch = searchBox.getTxtSearch();
        btnSearch = searchBox.getBtnSearch();
        btnMenu = searchBox.getBtnMenu();
        btnMenu.setVisible(false);

        // Thêm sự kiện nhấn Enter để tìm kiếm
        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleSearch();
                }
            }
        });

        add(topPanel, BorderLayout.NORTH);

        // ===== WEST PANEL: Date Filters and Controls (Vertical, Items at Top) =====
        JPanel westPanel = new JPanel();
        westPanel.setLayout(new GridBagLayout());
        westPanel.setBackground(new Color(255, 230, 230));
        westPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        westPanel.setPreferredSize(new Dimension(200, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.weighty = 0;

        // Từ ngày
        JLabel tuNgayLabel = new JLabel("Từ ngày");
        gbc.gridx = 0;
        gbc.gridy = 0;
        westPanel.add(tuNgayLabel, gbc);

        dateChooserTuNgay = new JDateChooser();
        dateChooserTuNgay.setDateFormatString("MM/dd/yyyy");
        dateChooserTuNgay.setPreferredSize(new Dimension(150, 25));
        gbc.gridy = 1;
        westPanel.add(dateChooserTuNgay, gbc);

        // Đến ngày
        JLabel denNgayLabel = new JLabel("Đến ngày");
        gbc.gridy = 2;
        westPanel.add(denNgayLabel, gbc);

        dateChooserDenNgay = new JDateChooser();
        dateChooserDenNgay.setDateFormatString("MM/dd/yyyy");
        dateChooserDenNgay.setPreferredSize(new Dimension(150, 25));
        gbc.gridy = 3;
        westPanel.add(dateChooserDenNgay, gbc);

        // Thống kê (JComboBox)
        JLabel thongKeLabel = new JLabel("Thống kê");
        gbc.gridy = 4;
        westPanel.add(thongKeLabel, gbc);

        JComboBox<String> thongKeComboBox = new JComboBox<>(new String[]{"Tất cả", "Người hiện tại"});
        gbc.gridy = 5;
        westPanel.add(thongKeComboBox, gbc);

        // Người hiện tại (JTextField)
        JLabel nguoiHienTaiLabel = new JLabel("Người hiện tại");
        gbc.gridy = 6;
        westPanel.add(nguoiHienTaiLabel, gbc);

        JTextField nguoiHienTaiField = new JTextField("Người hiện tại");
        nguoiHienTaiField.setEditable(false);
        gbc.gridy = 7;
        westPanel.add(nguoiHienTaiField, gbc);

        // Nút Thống kê theo chỉ mục
        JButton thongKeButton = new JButton("Thống kê theo chỉ mục");
        thongKeButton.setBackground(new Color(200, 150, 200));
        gbc.gridy = 8;
        westPanel.add(thongKeButton, gbc);

        // Thêm weighty để phần còn lại của panel không kéo dãn
        gbc.gridy = 9;
        gbc.weighty = 1;
        westPanel.add(Box.createVerticalGlue(), gbc);

        add(westPanel, BorderLayout.WEST);

        // ===== CENTER PANEL: Table =====
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(new EmptyBorder(5, 5, 10, 10));

        String[] columnNames = {"Mã Ca", "Nhân viên", "Giờ bắt đầu", "Giờ kết thúc", "Ghi chú"};
        // Khởi tạo DefaultTableModel với dữ liệu ban đầu
        tableModel = new DefaultTableModel(tableData, columnNames);
        table = new JTable(tableModel);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách ca làm"));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // ===== SOUTH PANEL: Buttons =====
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        bottomPanel.setBorder(new EmptyBorder(5, 10, 10, 10));
        bottomPanel.setBackground(new Color(240, 240, 240));

        JButton moCaButton = new JButton("Mở Ca");
        JButton ketCaButton = new JButton("Kết Ca");
        ketCaButton.setBackground(new Color(150, 100, 200));

        bottomPanel.add(moCaButton);
        bottomPanel.add(ketCaButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // ===== EVENT LISTENERS =====
        moCaButton.addActionListener(e -> new MoCa().main(null));

        ketCaButton.addActionListener(e -> new KetCa().main(null));

        thongKeButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Thống kê theo chỉ mục!");
        });

        btnSearch.addActionListener(e -> handleSearch());
    }

    // Xử lý tìm kiếm và cập nhật bảng
    private void handleSearch() {
        String keyword = txtSearch.getText().trim().toLowerCase();

        // Xóa dữ liệu hiện tại trong bảng
        tableModel.setRowCount(0);

        if (keyword.isEmpty()) {
            // Nếu không có từ khóa, hiển thị lại toàn bộ dữ liệu
            for (String[] row : tableData) {
                tableModel.addRow(row);
            }
            JOptionPane.showMessageDialog(this, "Đã hiển thị lại toàn bộ dữ liệu!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Tìm kiếm và chỉ hiển thị các hàng khớp với từ khóa
        boolean found = false;
        for (String[] row : tableData) {
            if (containsKeyword(row, keyword)) {
                tableModel.addRow(row);
                found = true;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy kết quả phù hợp.", "Kết quả", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Đã hiển thị các hàng khớp với: " + keyword, "Kết quả", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Kiểm tra xem hàng có chứa từ khóa không
    private boolean containsKeyword(String[] row, String keyword) {
        for (String cell : row) {
            if (cell != null && cell.toLowerCase().contains(keyword)) {
                return true;
            }
        }
        return false;
    }
}