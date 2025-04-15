package overlayUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;

public class DangKyDichVu extends JFrame {

    public DangKyDichVu() {
        setTitle("Đăng ký dịch vụ");
        setSize(950, 650); // Cập nhật kích thước tại đây
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        JLabel titleLabel = new JLabel("ĐĂNG KÝ DỊCH VỤ", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(300, 10, 300, 30);
        add(titleLabel);

        // Thông tin khách
        JPanel infoPanel = new JPanel(null);
        infoPanel.setBackground(Color.LIGHT_GRAY);
        infoPanel.setBounds(30, 50, 870, 250);
        add(infoPanel);

        JLabel lblThongTinKhach = new JLabel("Thông tin khách");
        lblThongTinKhach.setFont(new Font("Arial", Font.BOLD, 16));
        lblThongTinKhach.setForeground(Color.BLUE);
        lblThongTinKhach.setBounds(10, 10, 200, 25);
        infoPanel.add(lblThongTinKhach);

        int startX = 20;
        int spacing = 220;
        int iconSize = 24;
        int textfieldWidth = 150;
        int textfieldHeight = 25;
        int y = 40;

        // ==== ICONS + TEXTFIELDS ====
        // Tên khách
        ImageIcon iconTen = new ImageIcon("img\\icon.png");
        ImageIcon resizedIconTen = new ImageIcon(iconTen.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
        JLabel iconLabelTen = new JLabel(resizedIconTen);
        iconLabelTen.setBounds(startX, y, iconSize, iconSize);
        infoPanel.add(iconLabelTen);

        JTextField tfTenKhach = new JTextField("Tên khách");
        tfTenKhach.setBounds(startX + iconSize + 5, y, textfieldWidth, textfieldHeight);
        infoPanel.add(tfTenKhach);
        setupPlaceholder(tfTenKhach, "Tên khách");

        // Số điện thoại
        ImageIcon iconPhone = new ImageIcon("img\\phone.png");
        ImageIcon resizedIconPhone = new ImageIcon(iconPhone.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
        JLabel iconLabelPhone = new JLabel(resizedIconPhone);
        iconLabelPhone.setBounds(startX + spacing, y, iconSize, iconSize);
        infoPanel.add(iconLabelPhone);

        JTextField tfSoDienThoai = new JTextField("Số điện thoại");
        tfSoDienThoai.setBounds(startX + spacing + iconSize + 5, y, textfieldWidth, textfieldHeight);
        infoPanel.add(tfSoDienThoai);
        setupPlaceholder(tfSoDienThoai, "Số điện thoại");

        // Địa chỉ
        ImageIcon iconDiaChi = new ImageIcon("img\\diaChi.png");
        ImageIcon resizedIconDiaChi = new ImageIcon(iconDiaChi.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
        JLabel iconLabelDiaChi = new JLabel(resizedIconDiaChi);
        iconLabelDiaChi.setBounds(startX + spacing * 2, y, iconSize, iconSize);
        infoPanel.add(iconLabelDiaChi);

        JTextField tfDiaChi = new JTextField("Địa Chỉ");
        tfDiaChi.setBounds(startX + spacing * 2 + iconSize + 5, y, textfieldWidth, textfieldHeight);
        infoPanel.add(tfDiaChi);
        setupPlaceholder(tfDiaChi, "Địa Chỉ");

        // CMND
        ImageIcon iconCMND = new ImageIcon("img\\cmnd.png");
        ImageIcon resizedIconCMND = new ImageIcon(iconCMND.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
        JLabel iconLabelCMND = new JLabel(resizedIconCMND);
        iconLabelCMND.setBounds(startX + spacing * 3, y, iconSize, iconSize);
        infoPanel.add(iconLabelCMND);

        JTextField tfCMND = new JTextField("Số CMND");
        tfCMND.setBounds(startX + spacing * 3 + iconSize + 5, y, textfieldWidth, textfieldHeight);
        infoPanel.add(tfCMND);
        setupPlaceholder(tfCMND, "Số CMND");
        

        // Phòng đã đặt
        JLabel lblPhongDaDat = new JLabel("Phòng đã đặt");
        lblPhongDaDat.setFont(new Font("Arial", Font.BOLD, 14));
        lblPhongDaDat.setForeground(Color.BLUE);
        lblPhongDaDat.setBounds(10, 80, 200, 25);
        infoPanel.add(lblPhongDaDat);

        String[] headersPhong = {"Mã phòng", "Tên phòng", "Loại phòng", "Số người", "Ngày đến", "Ngày đi"};
        DefaultTableModel modelPhong = new DefaultTableModel(headersPhong, 0);

        // Thêm dữ liệu mẫu với các loại phòng đã liệt kê
        modelPhong.addRow(new Object[]{"PHG0201", "Phòng 1 Tầng 1", "Phòng Tiêu Chuẩn", "1", "2025-04-15", "2025-04-16"});
        modelPhong.addRow(new Object[]{"PHG0202", "Phòng 2 Tầng 1", "Phòng Cao Cấp", "2", "2025-04-17", "2025-04-19"});
        modelPhong.addRow(new Object[]{"PHG0301", "Phòng 1 Tầng 3", "Phòng Hạng Sang", "4", "", ""});
        modelPhong.addRow(new Object[]{"PHG0401", "Phòng VIP", "Phòng Thượng Hạng", "2", "2025-05-01", "2025-05-03"});
        modelPhong.addRow(new Object[]{"PHG0501", "Phòng 1 Tầng 5", "Phòng Tiêu Chuẩn", "1", "2025-06-10", "2025-06-12"});
        modelPhong.addRow(new Object[]{"PHG0502", "Phòng 2 Tầng 5", "Phòng Cao Cấp", "2", "2025-06-15", "2025-06-20"});
        modelPhong.addRow(new Object[]{"PHG0601", "Phòng 1 Tầng 6", "Phòng Hạng Sang", "4", "2025-07-01", "2025-07-03"});
        modelPhong.addRow(new Object[]{"PHG0701", "Phòng 1 Tầng 7", "Phòng Thượng Hạng", "2", "2025-07-05", "2025-07-10"});

        // Tạo bảng và cuộn bảng
        JTable tblPhong = new JTable(modelPhong);
        JScrollPane scrollPhong = new JScrollPane(tblPhong);
        scrollPhong.setBounds(10, 110, 830, 80);
        infoPanel.add(scrollPhong);


	    // ======= LABELS =======
	    // Label "Tìm kiếm"
	    JLabel lblSearch = new JLabel("Tìm kiếm");
	    lblSearch.setBounds(80, 200, 100, 20);  // Ngay trên tfSearch
	    infoPanel.add(lblSearch);
	
	    // Label "Chọn loại dịch vụ"
	    JLabel lblLoaiDichVu = new JLabel("Chọn loại dịch vụ");
	    lblLoaiDichVu.setBounds(270, 200, 150, 20);  // Ngay trên comboLoaiDichVu
	    infoPanel.add(lblLoaiDichVu);
	
	    // ======= INPUTS =======
	    // TextField "Tìm kiếm"
	    // Load ảnh và resize icon về 16x16
	    ImageIcon rawIcon = new ImageIcon("img\\kinhlup.png"); // Thay bằng ảnh của bạn
	    Image scaledImage = rawIcon.getImage().getScaledInstance(31, 31, Image.SCALE_SMOOTH);
	    ImageIcon scaledIcon = new ImageIcon(scaledImage);

	    // Tạo JLabel chứa icon đã resize
	    JLabel iconLabel = new JLabel(scaledIcon);
	    iconLabel.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6)); // Padding trái phải

	    // Tạo JTextField với placeholder
	    JTextField tfSearch = new JTextField("Tìm kiếm...");
	    tfSearch.setForeground(Color.GRAY);
	    tfSearch.setBorder(null); // Bỏ viền cũ để dùng viền panel
	    tfSearch.setPreferredSize(new Dimension(150, 25));

	    // Panel chứa cả JTextField và icon
	    JPanel searchPanel = new JPanel(new BorderLayout());
	    searchPanel.setBounds(80, 220, 180, 25);
	    searchPanel.add(tfSearch, BorderLayout.CENTER);
	    searchPanel.add(iconLabel, BorderLayout.EAST);
	    searchPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY)); // Viền đẹp
	    searchPanel.setBackground(Color.WHITE);

	    // Nền và alignment
	    iconLabel.setOpaque(false);
	    searchPanel.setOpaque(true);

	    // Thêm vào infoPanel
	    infoPanel.add(searchPanel);

	    tfSearch.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tfSearch.getText().equals("Tìm kiếm...")) {
                    tfSearch.setText(""); // Clear the placeholder text when focused
                    tfSearch.setForeground(Color.BLACK); // Change text color when typing
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (tfSearch.getText().isEmpty()) {
                    tfSearch.setText("Tìm kiếm..."); // Restore placeholder text when focus is lost and the field is empty
                    tfSearch.setForeground(Color.GRAY); // Set the placeholder color back
                }
            }
        });
	   
	
	    // ComboBox "Chọn loại dịch vụ"
	    JComboBox<String> comboLoaiDichVu = new JComboBox<>(new String[]{"Tất cả", "Dich Vu", "ComBo Dich Vu"});
	    comboLoaiDichVu.setBounds(270, 220, 150, 25);
	    infoPanel.add(comboLoaiDichVu);

	 // Label "Số lượng"
	    JLabel lblSoLuong = new JLabel("Số lượng");
	    lblSoLuong.setBounds(440, 200, 100, 20);  // Phía trên combobox
	    infoPanel.add(lblSoLuong);

	    // Create a panel to hold the combo box and buttons
	    JPanel quantityPanel = new JPanel(new BorderLayout());
	    quantityPanel.setBounds(440, 220, 120, 25); // Wider to accommodate buttons
	    infoPanel.add(quantityPanel);

	    // ComboBox "Số lượng"
	    JComboBox<Integer> comboSoLuong = new JComboBox<>();
	    for (int i = 1; i <= 10; i++) {
	        comboSoLuong.addItem(i); // Cho phép chọn từ 1 đến 10
	    }
	    quantityPanel.add(comboSoLuong, BorderLayout.CENTER);

	    // Create a panel for the + and - buttons
	    JPanel buttonPanel = new JPanel(new GridLayout(1, 2));
	    buttonPanel.setPreferredSize(new Dimension(40, 25));

	    // Minus button
	    JButton minusButton = new JButton("-");
	    minusButton.addActionListener(e -> {
	        int current = (int) comboSoLuong.getSelectedItem();
	        if (current > 1) {
	            comboSoLuong.setSelectedItem(current - 1);
	        }
	    });
	    buttonPanel.add(minusButton);

	    // Plus button
	    JButton plusButton = new JButton("+");
	    plusButton.addActionListener(e -> {
	        int current = (int) comboSoLuong.getSelectedItem();
	        if (current < 10) {
	            comboSoLuong.setSelectedItem(current + 1);
	        }
	    });
	    buttonPanel.add(plusButton);

	    quantityPanel.add(buttonPanel, BorderLayout.EAST);

	    // Style the buttons to make them smaller and more compact
	    minusButton.setMargin(new Insets(0, 0, 0, 0));
	    plusButton.setMargin(new Insets(0, 0, 0, 0));
	    minusButton.setPreferredSize(new Dimension(20, 20));
	    plusButton.setPreferredSize(new Dimension(20, 20));

	    // Optional: Style the combo box to match your theme
	    comboSoLuong.setPreferredSize(new Dimension(60, 25));
	    
	    Font buttonFont = new Font("Arial", Font.BOLD, 13);
        Color mainColor = new Color(150, 100, 170);

        // Nút Thêm dịch vụ
	    JButton btnThemDichVu = new JButton("Thêm dịch vụ");
	    btnThemDichVu.setFont(buttonFont);  // Áp dụng font giống như nút phòng
	    btnThemDichVu.setForeground(Color.WHITE);  // Màu chữ trắng
	    btnThemDichVu.setBackground(mainColor);  // Màu nền chính
	    btnThemDichVu.setFocusPainted(false);  // Không vẽ viền khi nhấn
	    btnThemDichVu.setBorder(BorderFactory.createLineBorder(mainColor, 1, true));  // Viền nút
	    btnThemDichVu.setBounds(570, 220, 130, 25);  // Vị trí vẫn giữ nguyên
	    infoPanel.add(btnThemDichVu);

	    // Nút Xóa dịch vụ
	    JButton btnXoaDichVu = new JButton("Xóa dịch vụ");
	    btnXoaDichVu.setFont(buttonFont);  // Áp dụng font giống như nút phòng
	    btnXoaDichVu.setForeground(Color.WHITE);  // Màu chữ trắng
	    btnXoaDichVu.setBackground(mainColor);  // Màu nền chính
	    btnXoaDichVu.setFocusPainted(false);  // Không vẽ viền khi nhấn
	    btnXoaDichVu.setBorder(BorderFactory.createLineBorder(mainColor, 1, true));  // Viền nút
	    btnXoaDichVu.setBounds(730, 220, 130, 25);  // Vị trí vẫn giữ nguyên
	    infoPanel.add(btnXoaDichVu);

        // Bảng các loại dịch vụ
        JLabel lblCacLoaiDichVu = new JLabel("Các loại dịch vụ");
        lblCacLoaiDichVu.setForeground(Color.BLUE);
        lblCacLoaiDichVu.setBounds(30, 310, 200, 20);
        add(lblCacLoaiDichVu);

        // Khởi tạo bảng và model
        String[] headersDichVu = {"Mã dịch vụ", "Loại dịch vụ", "Tên dịch vụ", "Giá dịch vụ"};
        DefaultTableModel modelDichVu = new DefaultTableModel(headersDichVu, 0);

        // Tạo JTable với model
        JTable tblCacDichVu = new JTable(modelDichVu);

        // Tạo JScrollPane để hiển thị bảng
        JScrollPane scrollCacDichVu = new JScrollPane(tblCacDichVu);
        scrollCacDichVu.setBounds(30, 340, 420, 120);  // Điều chỉnh kích thước bảng
        add(scrollCacDichVu);  // Thêm bảng vào giao diện

        // Thêm dữ liệu mẫu vào bảng (không có "VND")
        modelDichVu.addRow(new Object[]{"DV001", "Dich Vu", "Dich vu giat ui", "50000"});
        modelDichVu.addRow(new Object[]{"DV002", "Dich Vu", "Dich vu don phong", "30000"});
        modelDichVu.addRow(new Object[]{"DV003", "Dich Vu", "Buffet sang", "100000"});
        modelDichVu.addRow(new Object[]{"DV004", "Dich Vu", "Mat-xa thu gian", "150000"});
        modelDichVu.addRow(new Object[]{"DV005", "Dich Vu", "Dich vu xe dua don", "200000"});
        modelDichVu.addRow(new Object[]{"DV006", "Dich Vu", "Dich vu phong tap gym", "75000"});
        modelDichVu.addRow(new Object[]{"DV007", "Dich Vu", "Dich vu nha hang", "120000"});
        modelDichVu.addRow(new Object[]{"DV008", "Dich Vu", "Dich vu thue xe may", "80000"});
        modelDichVu.addRow(new Object[]{"DV009", "Dich Vu", "Dich vu thue xe o to", "250000"});
        modelDichVu.addRow(new Object[]{"DV010", "Dich Vu", "Dich vu massage chan", "60000"});
        modelDichVu.addRow(new Object[]{"CB001", "ComBo Dich Vu", "Combo giat ui va don phong", "120000"});
        modelDichVu.addRow(new Object[]{"CB002", "ComBo Dich Vu", "Combo Spa va Buffet", "180000"});
        modelDichVu.addRow(new Object[]{"CB003", "ComBo Dich Vu", "Combo phong va mat-xa", "200000"});
        modelDichVu.addRow(new Object[]{"CB004", "ComBo Dich Vu", "Combo don phong va spa", "220000"});
        modelDichVu.addRow(new Object[]{"CB005", "ComBo Dich Vu", "Combo buffet va massage", "160000"});
        modelDichVu.addRow(new Object[]{"CB006", "ComBo Dich Vu", "Combo Spa, giat ui va don phong", "250000"});
        
        // Sự kiện thay đổi giá trị của ComboBox (chọn loại dịch vụ)
        comboLoaiDichVu.addActionListener(e -> {
            String selectedLoaiDichVu = (String) comboLoaiDichVu.getSelectedItem();
            updateDichVuTable(selectedLoaiDichVu, modelDichVu);
        });
        JLabel lblTongTien = new JLabel("Tổng tiền: 0 VND");
        lblTongTien.setFont(new Font("Arial", Font.BOLD, 14));
        lblTongTien.setBounds(470, 470, 200, 25);
        add(lblTongTien);
        
        // Thêm sự kiện keyReleased vào ô tìm kiếm
        tfSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                // Lấy từ khóa tìm kiếm
                String searchTerm = tfSearch.getText().toLowerCase().trim();
                
                // Cập nhật lại bảng dịch vụ dựa trên từ khóa tìm kiếm và loại dịch vụ
                updateDichVuTableWithSearch(searchTerm, comboLoaiDichVu.getSelectedItem().toString(), modelDichVu);
            }
        });
        
        // Thay đổi phần khởi tạo bảng dịch vụ đã chọn
        String[] headersDichVuDaChon = {"Mã dịch vụ", "Tên dịch vụ", "Giá dịch vụ", "Số lượng", "Thành tiền"};
        DefaultTableModel modelDichVuDaChon = new DefaultTableModel(headersDichVuDaChon, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Chỉ cho phép chỉnh sửa cột số lượng (column 3)
                return column == 3;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                // Xác định kiểu dữ liệu cho từng cột
                switch (columnIndex) {
                    case 0: return String.class;    // Mã dịch vụ
                    case 1: return String.class;    // Tên dịch vụ
                    case 2: return String.class;    // Giá dịch vụ (đã định dạng)
                    case 3: return Integer.class;   // Số lượng
                    case 4: return String.class;    // Thành tiền (đã định dạng)
                    default: return Object.class;
                }
            }
        };

        JTable tblDichVuDaChon = new JTable(modelDichVuDaChon);
        JScrollPane scrollDichVuDaChon = new JScrollPane(tblDichVuDaChon);
        scrollDichVuDaChon.setBounds(470, 340, 420, 120);
        add(scrollDichVuDaChon);

        // Thêm TableModelListener để theo dõi thay đổi số lượng
        modelDichVuDaChon.addTableModelListener(e -> {
            if (e.getColumn() == 3) { // Chỉ xử lý khi cột số lượng thay đổi
                int row = e.getFirstRow();
                int soLuong = (int) modelDichVuDaChon.getValueAt(row, 3);
                
                // Lấy giá dịch vụ (đã được định dạng với dấu phẩy)
                String giaStr = (String) modelDichVuDaChon.getValueAt(row, 2);
                try {
                    double giaDichVu = Double.parseDouble(giaStr.replaceAll("[^\\d]", ""));
                    double thanhTien = giaDichVu * soLuong;
                    
                    // Cập nhật thành tiền
                    modelDichVuDaChon.setValueAt(new DecimalFormat("#,###").format(thanhTien), row, 4);
                    
                    // Cập nhật tổng tiền
                    updateTotalPrice(tblDichVuDaChon, lblTongTien);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Giá dịch vụ không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Lắng nghe sự kiện nhấn nút "Thêm Dịch Vụ"
        // Replace your existing "Tổng tiền" label code with this:
        // Update the btnThemDichVu action listener to call updateTotalPrice after adding a service
        // Thêm trình xử lý sự kiện cho nút "Thêm dịch vụ" để đảm bảo số lượng hợp lệ
        btnThemDichVu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = tblCacDichVu.getSelectedRow();
                if (selectedRow >= 0) {
                    String maDichVu = (String) tblCacDichVu.getValueAt(selectedRow, 0);
                    String tenDichVu = (String) tblCacDichVu.getValueAt(selectedRow, 2);
                    
                    Object priceObj = tblCacDichVu.getValueAt(selectedRow, 3);
                    double giaDichVu = 0.0;
                    if (priceObj instanceof Number) {
                        giaDichVu = ((Number) priceObj).doubleValue();
                    } else if (priceObj instanceof String) {
                        try {
                            String priceStr = ((String) priceObj).replaceAll("[^\\d]", "");
                            giaDichVu = Double.parseDouble(priceStr);
                        } catch (NumberFormatException ex) {
                            giaDichVu = 0.0;
                        }
                    }

                    int soLuong = (Integer) comboSoLuong.getSelectedItem();
                    double thanhTien = giaDichVu * soLuong;

                    DefaultTableModel model = (DefaultTableModel) tblDichVuDaChon.getModel();
                    model.addRow(new Object[]{
                        maDichVu, 
                        tenDichVu, 
                        new DecimalFormat("#,###").format(giaDichVu),
                        soLuong, 
                        new DecimalFormat("#,###").format(thanhTien)
                    });
                    
                    updateTotalPrice(tblDichVuDaChon, lblTongTien);
                }
            }
        });

        // Also add a listener for the delete button
        btnXoaDichVu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = tblDichVuDaChon.getSelectedRow();
                if (selectedRow >= 0) {
                    DefaultTableModel model = (DefaultTableModel) tblDichVuDaChon.getModel();
                    model.removeRow(selectedRow);
                    updateTotalPrice(tblDichVuDaChon, lblTongTien);
                }
            }
        });

        JButton btnDangKy = new JButton("Đăng ký dịch vụ");
        btnDangKy.setBackground(Color.GREEN);
        btnDangKy.setBounds(300, 510, 150, 30);
        add(btnDangKy);

        JButton btnHuy = new JButton("Hủy");
        btnHuy.setBackground(Color.RED);
        btnHuy.setForeground(Color.WHITE);
        btnHuy.setBounds(470, 510, 80, 30);
        add(btnHuy);
        
        btnHuy.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Kiểm tra xem có dịch vụ nào được chọn không
                DefaultTableModel modelDichVuDaChon = (DefaultTableModel) tblDichVuDaChon.getModel();
                if (modelDichVuDaChon.getRowCount() == 0) {
                    // Nếu không có dịch vụ nào được chọn, thoát giao diện
                    JOptionPane.showMessageDialog(DangKyDichVu.this, "Bạn có chắc chắn muốn thoát!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                    dispose(); // Đóng cửa sổ
                    return; // Thoát khỏi phương thức
                }

                // Xóa thông tin trong các trường nhập liệu
                tfTenKhach.setText("Tên khách");
                tfSoDienThoai.setText("Số điện thoại");
                tfDiaChi.setText("Địa Chỉ");
                tfCMND.setText("Số CMND");
                
                // Reset các bảng dịch vụ đã chọn
                modelDichVuDaChon.setRowCount(0); // Xóa tất cả các hàng trong bảng dịch vụ đã chọn
                
                // Cập nhật tổng tiền về 0
                lblTongTien.setText("Tổng tiền: 0 VND");
                
                // Hiển thị thông báo hủy
                JOptionPane.showMessageDialog(DangKyDichVu.this, "Đã hủy đăng ký dịch vụ!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        btnDangKy.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Lấy thông tin từ các trường nhập liệu
                String tenKhach = tfTenKhach.getText();
                String soDienThoai = tfSoDienThoai.getText();
                String diaChi = tfDiaChi.getText();
                String cmnd = tfCMND.getText();
                
                // Kiểm tra xem các trường thông tin có hợp lệ không
                if (tenKhach.isEmpty() || soDienThoai.isEmpty() || diaChi.isEmpty() || cmnd.isEmpty() || 
                    soDienThoai.equals("Số điện thoại") || cmnd.equals("Số CMND") || 
                    tenKhach.equals("Tên khách") || diaChi.equals("Địa Chỉ")) {
                    JOptionPane.showMessageDialog(DangKyDichVu.this, "Vui lòng điền đầy đủ thông tin!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Thực hiện đăng ký dịch vụ (có thể thêm logic lưu trữ vào cơ sở dữ liệu ở đây)

                // Hiển thị thông báo thành công
                JOptionPane.showMessageDialog(DangKyDichVu.this, "Đăng ký dịch vụ thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                
                // Có thể thêm logic để reset các trường nhập liệu nếu cần              
            }
        });
        
    }
    
    // Hàm xử lý placeholder cho từng JTextField
    private void setupPlaceholder(JTextField textField, String placeholder) {
        // Khởi tạo placeholder ban đầu
        textField.setText(placeholder);
        textField.setForeground(Color.GRAY);

        // Khi người dùng nhấn chuột: nếu là placeholder thì bôi đen
        textField.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (textField.getText().equals(placeholder)) {
                    SwingUtilities.invokeLater(textField::selectAll);
                }
            }
        });

        // Focus listener để xử lý khi vào và rời khỏi ô nhập
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                    SwingUtilities.invokeLater(textField::selectAll);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().trim().isEmpty()) {
                    textField.setText(placeholder);
                    textField.setForeground(Color.GRAY);
                }
            }
        });
    }
    
    // Hàm cập nhật bảng dịch vụ dựa trên loại dịch vụ
    private void updateDichVuTable(String loaiDichVu, DefaultTableModel modelDichVu) {
        // Làm sạch bảng trước khi thêm lại dữ liệu
        modelDichVu.setRowCount(0);

        // Dữ liệu dịch vụ mẫu
        Object[][] dichVuData = {
        		{"DV001", "Dich Vu", "Dich vu giat ui", "50000"},
                {"DV002", "Dich Vu", "Dich vu don phong", "30000"},
                {"DV003", "Dich Vu", "Buffet sang", "100000"},
                {"DV004", "Dich Vu", "Mat-xa thu gian", "150000"},
                {"DV005", "Dich Vu", "Dich vu xe dua don", "200000"},
                {"DV006", "Dich Vu", "Dich vu phong tap gym", "75000"},
                {"DV007", "Dich Vu", "Dich vu nha hang", "120000"},
                {"DV008", "Dich Vu", "Dich vu thue xe may", "80000"},
                {"DV009", "Dich Vu", "Dich vu thue xe o to", "250000"},
                {"DV010", "Dich Vu", "Dich vu massage chan", "60000"},
                {"CB001", "ComBo Dich Vu", "Combo giat ui va don phong", "120000"},
                {"CB002", "ComBo Dich Vu", "Combo Spa va Buffet", "180000"},
                {"CB003", "ComBo Dich Vu", "Combo phong va mat-xa", "200000"},
                {"CB004", "ComBo Dich Vu", "Combo don phong va spa", "220000"},
                {"CB005", "ComBo Dich Vu", "Combo buffet va massage", "160000"},
                {"CB006", "ComBo Dich Vu", "Combo Spa, giat ui va don phong", "250000"}
        };

        // Lọc dữ liệu dựa trên loại dịch vụ được chọn
        for (Object[] dichVu : dichVuData) {
            String loai = (String) dichVu[1];
            if ("Tất cả".equals(loaiDichVu) || loaiDichVu.equals(loai)) {
                modelDichVu.addRow(dichVu);  // Thêm dòng vào bảng
            }
        }
    }
    
    // Hàm cập nhật bảng dịch vụ với tìm kiếm
    private void updateDichVuTableWithSearch(String searchTerm, String loaiDichVu, DefaultTableModel modelDichVu) {
        // Làm sạch bảng trước khi thêm lại dữ liệu
        modelDichVu.setRowCount(0);

        // Dữ liệu dịch vụ mẫu
        Object[][] dichVuData = {
            {"DV001", "Dich Vu", "Dich vu giat ui", "50000"},
            {"DV002", "Dich Vu", "Dich vu don phong", "30000"},
            {"DV003", "Dich Vu", "Buffet sang", "100000"},
            {"DV004", "Dich Vu", "Mat-xa thu gian", "150000"},
            {"DV005", "Dich Vu", "Dich vu xe dua don", "200000"},
            {"DV006", "Dich Vu", "Dich vu phong tap gym", "75000"},
            {"DV007", "Dich Vu", "Dich vu nha hang", "120000"},
            {"DV008", "Dich Vu", "Dich vu thue xe may", "80000"},
            {"DV009", "Dich Vu", "Dich vu thue xe o to", "250000"},
            {"DV010", "Dich Vu", "Dich vu massage chan", "60000"},
            {"CB001", "Combo Dich Vu", "Combo giat ui va don phong", "120000"},
            {"CB002", "Combo Dich Vu", "Combo Spa va Buffet", "180000"},
            {"CB003", "Combo Dich Vu", "Combo phong va mat-xa", "200000"},
            {"CB004", "Combo Dich Vu", "Combo don phong va spa", "220000"},
            {"CB005", "Combo Dich Vu", "Combo buffet va massage", "160000"},
            {"CB006", "Combo Dich Vu", "Combo Spa, giat ui va don phong", "250000"}
        };

        // Lọc dữ liệu dựa trên loại dịch vụ và từ khóa tìm kiếm
        for (Object[] dichVu : dichVuData) {
            String loai = (String) dichVu[1];
            String tenDichVu = (String) dichVu[2];
            
            // Kiểm tra nếu từ khóa tìm kiếm có trong tên dịch vụ và loại dịch vụ phù hợp
            if ((searchTerm.isEmpty() || tenDichVu.toLowerCase().contains(searchTerm)) && 
                ("Tất cả".equals(loaiDichVu) || loaiDichVu.equals(loai))) {
                modelDichVu.addRow(dichVu);  // Thêm dòng vào bảng
            }
        }
    }

    private void updateTotalPrice(JTable tblDichVuDaChon, JLabel lblTongTien) {
        double total = 0.0;
        DefaultTableModel model = (DefaultTableModel) tblDichVuDaChon.getModel();
        
        for (int i = 0; i < model.getRowCount(); i++) {
            Object value = model.getValueAt(i, 4); // Column 4 is "Thành tiền"
            if (value instanceof Number) {
                total += ((Number) value).doubleValue();
            } else if (value instanceof String) {
                try {
                    // Handle formatted numbers like "50,000"
                    String strValue = ((String) value).replaceAll("[^\\d]", "");
                    total += Double.parseDouble(strValue);
                } catch (NumberFormatException e) {
                    // Ignore if the value can't be parsed
                }
            }
        }
        
        // Format the total with comma as thousands separator
        DecimalFormat formatter = new DecimalFormat("#,###");
        lblTongTien.setText("Tổng tiền: " + formatter.format(total) + " VND");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DangKyDichVu().setVisible(true);
        });
    }
}


