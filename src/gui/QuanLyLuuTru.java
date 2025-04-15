package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;

import overlayUI.DoiPhong;
import overlayUI.GiaHanPhong;
import overlayUI.PhieuThanhToan;

import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.util.TimeZone;

public class QuanLyLuuTru extends JPanel {
    private static final long serialVersionUID = 9103144942467530604L;
    
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    private JComboBox<String> cbLoaiPhieu, cbTrangThai;
    private JDateChooser dateFrom, dateTo;
    private JButton btnLoc;
    private JButton btnRefresh; // thêm dòng này ở trên cùng
    private JComboBox<String> cbKieuLoc; // Thêm vào khai báo toàn cục
    private java.util.List<Object[]> originalData = new java.util.ArrayList<>();

	private JButton btnSearch;

	private JButton btnDoiPhong;

	private JButton btnGiaHan;

	private JButton btnCheckIn;

	private JButton btnCheckOut;

	private JButton btnThanhToan;
    
    public QuanLyLuuTru() {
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
        btnSearch = new JButton("🔍");
        btnSearch.setPreferredSize(new Dimension(60, 30));
        topPanel.add(btnSearch, gbc);

        gbc.gridx = 5;
        btnRefresh = new JButton("↻"); // gán vào biến toàn cục
        btnRefresh.setPreferredSize(new Dimension(60, 30));
        topPanel.add(btnRefresh, gbc);

        // ===== Bộ lọc =====
        gbc.gridy = 1;
        gbc.gridx = 0;
        topPanel.add(new JLabel("Loại khách:"), gbc);

        gbc.gridx = 1;
        cbLoaiPhieu = new JComboBox<>(new String[]{"Tất cả", "Khách lẻ", "Khách đoàn"});
        cbLoaiPhieu.setPreferredSize(new Dimension(130, 25));
        topPanel.add(cbLoaiPhieu, gbc);

        gbc.gridx = 2;
        topPanel.add(new JLabel("Trạng thái:"), gbc);

        gbc.gridx = 3;
        cbTrangThai = new JComboBox<>(new String[]{"Tất cả", "Đang đặt", "Check-in", "Check-out", "Đã hủy"});
        cbTrangThai.setPreferredSize(new Dimension(130, 25));
        topPanel.add(cbTrangThai, gbc);
        
        // ===== Ngày đến / Ngày đi =====
        gbc.gridy = 2;
        gbc.gridx = 0;
        topPanel.add(new JLabel("Ngày đến:"), gbc);

        gbc.gridx = 1;
        dateFrom = new JDateChooser(new Date());
        dateFrom.setPreferredSize(new Dimension(130, 25));
        topPanel.add(dateFrom, gbc);

        gbc.gridx = 2;
        topPanel.add(new JLabel("Ngày đi:"), gbc);

        gbc.gridx = 3;
        dateTo = new JDateChooser(new Date());
        dateTo.setPreferredSize(new Dimension(130, 25));
        topPanel.add(dateTo, gbc);
        dateTo.setMinSelectableDate(dateFrom.getDate());  // Thiết lập ban đầu
        
        gbc.gridx = 4;
        cbKieuLoc = new JComboBox<>(new String[]{"Cả 2", "Theo ngày đến", "Theo ngày đi"});
        cbKieuLoc.setPreferredSize(new Dimension(100, 25));
        topPanel.add(cbKieuLoc, gbc);
        
        gbc.gridx = 5;
        ImageIcon iconLoc = new ImageIcon("img//filter den.png");
        Image scaledImage = iconLoc.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
        btnLoc = new JButton(new ImageIcon(scaledImage));
        btnLoc.setPreferredSize(new Dimension(100, 25));
        btnLoc.setToolTipText("Lọc");
        topPanel.add(btnLoc, gbc);

        add(topPanel, BorderLayout.NORTH);

        // ================= CENTER =================
        String[] columnNames = {"STT", "Mã phiếu", "Loại phiếu", "Tên Khách", "Tên phòng", 
        		"Số người đang ở", "Trạng thái", "Ngày đến", "Ngày đi", "Tiền đặt cọc"};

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
        btnDoiPhong = new JButton("Đổi phòng");
        btnGiaHan = new JButton("Gia hạn phòng");
        btnCheckIn = new JButton("Check-in");
        btnCheckOut = new JButton("Check-out");
        btnThanhToan = new JButton("Thanh toán");

        JButton[] buttons = {btnDoiPhong, btnGiaHan, btnCheckIn, btnCheckOut, btnThanhToan};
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

        // ===== Load dữ liệu ban đầu =====
        loadDataToTable();

        //
        btnDoiPhong.addActionListener(e -> new DoiPhong());
        btnGiaHan.addActionListener(e -> new GiaHanPhong());
        String maHoaDon = "HD001";
        String ngayLap = "15/04/2023";
        String nhanVien = "Nguyễn Văn A";
        String khachHang = "Trần Thị B";
        String tongTien = "30.000.000";
        
        Object[][] dichVuData = {
            {"1", "Tổng thống", "12h 30/12/2025 to 12h 3/4/2025", "30.000.000", "10%", "vnd"}
        };
        btnThanhToan.addActionListener(e -> new PhieuThanhToan(maHoaDon, ngayLap, nhanVien, khachHang, 
                dichVuData, tongTien));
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
    
        dateFrom.getDateEditor().addPropertyChangeListener(e -> {
            if ("date".equals(e.getPropertyName())) {
                Date fromDate = dateFrom.getDate();
                if (fromDate != null) {
                    dateTo.setMinSelectableDate(fromDate); // Cập nhật giới hạn tối thiểu
                    Date toDate = dateTo.getDate();
                    if (toDate == null || toDate.before(fromDate)) {
                        dateTo.setDate(fromDate); // Đảm bảo ngày đi không nhỏ hơn ngày đến
                    }
                }
            }
        });

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                handleTableClick();
            }
        });
        
        btnLoc.addActionListener(e -> handleFilter());
        btnRefresh.addActionListener(e -> refreshData());
        btnSearch.addActionListener(e -> handleSearch());
        
    }

    private void handleTableClick() {
        int row = table.getSelectedRow();
        if (row != -1) {
            Object maPhieu = table.getValueAt(row, 1);
            Object loaiPhieu = table.getValueAt(row, 2);
            Object tenKhach = table.getValueAt(row, 3);
            Object tenPhong = table.getValueAt(row, 4);
            Object trangThaiPhieu = table.getValueAt(row, 5);
            Object NgayDen = table.getValueAt(row, 6);
            Object NgayDi = table.getValueAt(row, 7);
            
            Object[] phieuDatPhong = {maPhieu, loaiPhieu, tenKhach, tenPhong, trangThaiPhieu, NgayDen, NgayDi};
            
            System.out.println("Bạn đã chọn hàng: " + row);
            System.out.println("Mã phiếu: " + phieuDatPhong[0]);
        }
    }

    private void handleFilter() {
        String locLoaiPhieu = cbLoaiPhieu.getSelectedItem().toString();
        String trangThai = cbTrangThai.getSelectedItem().toString();
        String kieuLoc = cbKieuLoc.getSelectedItem().toString();

        Date ngayDenFilter = dateFrom.getDate();
        Date ngayDiFilter = dateTo.getDate();

        tableModel.setRowCount(0); // clear bảng hiện tại

        for (Object[] row : originalData) {
            String loaiPhieu = row[2].toString();
            String trangThaiRow = row[6].toString();
            String strNgayDen = row[7].toString();
            String strNgayDi = row[8].toString();

            boolean match = false;

            try {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                sdf.setTimeZone(TimeZone.getTimeZone("GMT+7"));

                Date ngayDenRow = sdf.parse(strNgayDen);
                Date ngayDiRow = sdf.parse(strNgayDi);

                // Làm tương tự với ngày lọc (lọc bỏ giờ)
                Date ngayDenFilterOnlyDate = sdf.parse(sdf.format(ngayDenFilter));
                Date ngayDiFilterOnlyDate = sdf.parse(sdf.format(ngayDiFilter));

                boolean loaiPhieuMatch = locLoaiPhieu.equals("Tất cả") || loaiPhieu.equalsIgnoreCase(locLoaiPhieu);
                boolean trangThaiMatch = trangThai.equals("Tất cả") || trangThaiRow.equalsIgnoreCase(trangThai);

                // Lọc ngày tùy theo kiểu lọc
                boolean ngayDenMatch = true;
                boolean ngayDiMatch = true;

                if (kieuLoc.equals("Cả 2")) {
                    ngayDenMatch = ngayDenFilter == null || !ngayDenRow.before(ngayDenFilterOnlyDate);
                    ngayDiMatch = ngayDiFilter == null || !ngayDiRow.after(ngayDiFilterOnlyDate);
                } else if (kieuLoc.equals("Theo ngày đến")) {
                    ngayDenMatch = ngayDenFilter == null || ngayDenRow.equals(ngayDenFilterOnlyDate);
                    ngayDiMatch = true;
                } else if (kieuLoc.equals("Theo ngày đi")) {
                    ngayDenMatch = true;
                    ngayDiMatch = ngayDiFilter == null || ngayDiRow.equals(ngayDiFilterOnlyDate);
                }

                if (loaiPhieuMatch && trangThaiMatch && ngayDenMatch && ngayDiMatch) {
                    match = true;
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }

            if (match) {
                tableModel.addRow(row);
            }
        }
    }
    
    private void handleSearch() {
        String searchText = searchField.getText().toLowerCase();
        tableModel.setRowCount(0); // clear bảng hiện tại

        for (Object[] row : originalData) {
            String maPhieu = row[1].toString().toLowerCase();
            String tenKhach = row[3].toString().toLowerCase();
            String tenPhong = row[4].toString().toLowerCase();

            if (maPhieu.contains(searchText) || tenKhach.contains(searchText) || tenPhong.contains(searchText)) {
                tableModel.addRow(row);
            }
        }
    }
	
    private void loadDataToTable() {
        tableModel.setRowCount(0);
        originalData.clear(); // reset trước khi thêm mới

        for (int i = 0; i < 50; i++) {
            String loaiPhieu = (i % 2 == 0) ? "Khách lẻ" : "Khách đoàn";
            String trangThaiRow = (i % 2 == 0) ? "Check-in" : "Đang đặt";
            String maPhieu = "MP00" + i;
            String tenKhach = "Nguyễn Văn A";
            String tenPhong = "Phòng " + i;
            int soNguoi = 2;
            String strNgayDen = (i % 2 == 0) ? "12/04/2025" : "14/04/2025";
            String strNgayDi = (i % 2 == 0) ? "15/04/2025" : "20/04/2025";

            Object[] row = new Object[]{"#" + (i + 1), maPhieu, loaiPhieu, tenKhach, tenPhong, soNguoi, trangThaiRow, strNgayDen, strNgayDi};

            originalData.add(row);
            tableModel.addRow(row);
        }
    }
    
    private void refreshData() {
        // Reset bộ lọc về mặc định
        searchField.setText("Tìm kiếm");
        searchField.setForeground(Color.GRAY);
        cbLoaiPhieu.setSelectedIndex(0);
        cbTrangThai.setSelectedIndex(0);
        dateFrom.setDate(new Date());
        dateTo.setDate(new Date());
        dateTo.setMinSelectableDate(dateFrom.getDate());
        cbKieuLoc.setSelectedIndex(0);
        // Tải lại dữ liệu vào bảng
        loadDataToTable();
        }  
}
