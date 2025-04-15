package overlayUI;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import java.util.concurrent.atomic.AtomicInteger;

public class TaoComBo extends JFrame {

    private JTextField maComboField, giaTienField;
    private JTextArea moTaArea;
    private JComboBox<String> trangThaiBox, loaiComboBox;
    private JTable table;
    private JLabel tongTienLabel;
    private DefaultTableModel tableModel;
    private JButton btnThemDV, btnXoaDV, btnTao, btnDong, generateButton;

    private static final AtomicInteger counter = new AtomicInteger(1);
    private static final DecimalFormat currencyFormat = new DecimalFormat("#,###.##");

    // Màu sắc mới
    private final Color MAIN_COLOR = new Color(150, 100, 170);
    private final Color SECONDARY_COLOR = new Color(180, 140, 200);
    private final Color DANGER_COLOR = new Color(200, 80, 80);
    private final Color SUCCESS_COLOR = new Color(80, 160, 80);
    private final Color BLACK_COLOR = new Color(0, 0, 0);
    private final Color CUSTOM_BLUE_COLOR = new Color(70, 130, 180);

    public TaoComBo() {
        setTitle("Tạo Combo Dịch Vụ");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setVisible(true);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(0, 0, 600, 700);
        add(mainPanel);

        // Logo
        ImageIcon logoIcon = new ImageIcon("img\\nenMLN.png");
        Image scaled = logoIcon.getImage().getScaledInstance(600, 120, Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(scaled);
        JLabel logo = new JLabel(logoIcon);
        logo.setBounds(0, 0, 600, 120);
        mainPanel.add(logo);

        // Tiêu đề
        JLabel title = new JLabel("TẠO COMBO DỊCH VỤ");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(BLACK_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(0, 125, 600, 25);
        mainPanel.add(title);

        // Mã Combo
        JLabel maLabel = new JLabel("Mã Combo");
        maLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        maLabel.setForeground(BLACK_COLOR);
        maLabel.setBounds(30, 155, 540, 20);
        mainPanel.add(maLabel);

        maComboField = new JTextField();
        maComboField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        maComboField.setBounds(30, 180, 400, 25);
        maComboField.setEditable(false);
        mainPanel.add(maComboField);

        generateButton = createStyledButton("Tạo mã", CUSTOM_BLUE_COLOR);
        generateButton.setBounds(440, 180, 130, 25);
        generateButton.setFont(new Font("Arial", Font.BOLD, 12));
        mainPanel.add(generateButton);

        // Loại combo
        JLabel loaiComboLabel = new JLabel("Loại Combo");
        loaiComboLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        loaiComboLabel.setForeground(BLACK_COLOR);
        loaiComboLabel.setBounds(30, 210, 540, 20);
        mainPanel.add(loaiComboLabel);

        loaiComboBox = new JComboBox<>(new String[]{"Combo Thường", "Combo Đặc biệt", "Combo VIP"});
        loaiComboBox.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        loaiComboBox.setBounds(30, 235, 540, 25);
        mainPanel.add(loaiComboBox);

        // Mô tả
        JLabel moTaLabel = new JLabel("Mô tả chi tiết");
        moTaLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        moTaLabel.setForeground(BLACK_COLOR);
        moTaLabel.setBounds(30, 265, 540, 20);
        mainPanel.add(moTaLabel);

        moTaArea = new JTextArea();
        moTaArea.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        moTaArea.setLineWrap(true);
        JScrollPane moTaScroll = new JScrollPane(moTaArea);
        moTaScroll.setBounds(30, 290, 540, 60);
        mainPanel.add(moTaScroll);
        
        JPopupMenu moTaRightClickMenu = new JPopupMenu();
        String[] moTaMau = {
            "Combo thư giãn cuối tuần với massage và xông hơi.",
            "Gói chăm sóc da đặc biệt dành cho khách hàng VIP.",
            "Combo tiết kiệm với nhiều dịch vụ cơ bản.",
            "Dịch vụ chăm sóc toàn diện cho cơ thể.",
            "Combo tắm trắng và làm đẹp da cao cấp."
        };

        for (String moTa : moTaMau) {
            JMenuItem item = new JMenuItem(moTa);
            item.addActionListener(e -> moTaArea.setText(moTa));
            moTaRightClickMenu.add(item);
        }
        moTaArea.setComponentPopupMenu(moTaRightClickMenu); // Chuột phải hiển thị menu này
        JPopupMenu moTaTypingSuggestions = new JPopupMenu();

        moTaArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = moTaArea.getText();
                String[] words = text.split("\\s+");
                String lastWord = words.length > 0 ? words[words.length - 1] : "";

                moTaTypingSuggestions.setVisible(false);
                moTaTypingSuggestions.removeAll();

                if (lastWord.length() >= 2) {
                    for (String suggestion : moTaMau) {
                        if (suggestion.toLowerCase().contains(lastWord.toLowerCase())) {
                            JMenuItem item = new JMenuItem(suggestion);
                            item.addActionListener(ae -> {
                                moTaArea.setText(suggestion);
                                moTaArea.requestFocus();
                                moTaTypingSuggestions.setVisible(false);
                            });
                            moTaTypingSuggestions.add(item);
                        }
                    }

                    if (moTaTypingSuggestions.getComponentCount() > 0) {
                        try {
                            Rectangle caretCoords = moTaArea.modelToView(moTaArea.getCaretPosition());
                            moTaTypingSuggestions.show(moTaArea, caretCoords.x, caretCoords.y + 20);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }
            }
        });

        // Bảng dịch vụ trong combo
        JLabel dvLabel = new JLabel("Danh sách dịch vụ trong combo");
        dvLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        dvLabel.setForeground(BLACK_COLOR);
        dvLabel.setBounds(30, 355, 540, 20);
        mainPanel.add(dvLabel);

        // Model cho bảng dịch vụ
        tableModel = new DefaultTableModel(new Object[]{"Mã DV", "Tên DV", "Đơn giá", "Số lượng"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3;
            }
        };
        
        table = new JTable(tableModel);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setSelectionBackground(SECONDARY_COLOR);
        
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(30, 380, 540, 100);
        mainPanel.add(tableScroll);

        // Nút thêm/xóa dịch vụ
        btnThemDV = createStyledButton("Thêm Dịch Vụ", SUCCESS_COLOR);
        btnThemDV.setBounds(30, 485, 140, 25);
        mainPanel.add(btnThemDV);

        btnXoaDV = createStyledButton("Xóa Dịch Vụ", DANGER_COLOR);
        btnXoaDV.setBounds(190, 485, 140, 25);
        mainPanel.add(btnXoaDV);

        // Tổng tiền
        tongTienLabel = new JLabel("Tổng tiền: 0 VND");
        tongTienLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        tongTienLabel.setForeground(BLACK_COLOR);
        tongTienLabel.setBounds(350, 485, 220, 25);
        mainPanel.add(tongTienLabel);

        // Trạng thái
        JLabel trangThaiLabel = new JLabel("Trạng thái");
        trangThaiLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        trangThaiLabel.setForeground(BLACK_COLOR);
        trangThaiLabel.setBounds(30, 515, 540, 20);
        mainPanel.add(trangThaiLabel);

        trangThaiBox = new JComboBox<>(new String[]{"1 - Hoạt động", "0 - Ngưng hoạt động"});
        trangThaiBox.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        trangThaiBox.setBounds(30, 540, 540, 25);
        mainPanel.add(trangThaiBox);

        // Giá tiền
        JLabel giaLabel = new JLabel("Giá bán combo (đã giảm giá nếu có)");
        giaLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        giaLabel.setForeground(BLACK_COLOR);
        giaLabel.setBounds(30, 570, 540, 20);
        mainPanel.add(giaLabel);

        giaTienField = new JTextField();
        giaTienField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        giaTienField.setBounds(30, 595, 540, 25);
        mainPanel.add(giaTienField);

        // Nút tạo combo
        btnTao = createStyledButton("Tạo Combo", MAIN_COLOR);
        btnTao.setBounds(150, 622, 120, 35);
        mainPanel.add(btnTao);

        // Nút đóng
        btnDong = createStyledButton("Đóng", DANGER_COLOR);
        btnDong.setBounds(330, 622, 120, 35);
        mainPanel.add(btnDong);

        // Xử lý sự kiện
        generateButton.addActionListener(e -> generateComboCode());
        btnTao.addActionListener(e -> handleTaoCombo());
        btnDong.addActionListener(e -> handleDong());
        btnThemDV.addActionListener(e -> themDichVu());
        btnXoaDV.addActionListener(e -> xoaDichVu());

        giaTienField.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!(Character.isDigit(c) || c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_DELETE)) {
                    e.consume();
                }
            }
        });

        loaiComboBox.addActionListener(e -> capNhatGiaTheoLoaiCombo());

        generateComboCode();
        
    }

    // Phương thức tạo nút với kiểu dáng thống nhất
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return button;
    }

    private void capNhatGiaTheoLoaiCombo() {
        String loaiCombo = (String) loaiComboBox.getSelectedItem();
        double giaCoBan = tinhTongTien();
        
        switch (loaiCombo) {
            case "Combo Thường":
                giaTienField.setText(currencyFormat.format(giaCoBan * 0.9));
                break;
            case "Combo Đặc biệt":
                giaTienField.setText(currencyFormat.format(giaCoBan * 1.0));
                break;
            case "Combo VIP":
                giaTienField.setText(currencyFormat.format(giaCoBan * 1.2));
                break;
        }
    }

    private void generateComboCode() {
        int number = counter.getAndIncrement();
        String loaiCombo = (String) loaiComboBox.getSelectedItem();
        String prefix = "";
        
        if (loaiCombo.equals("Combo Thường")) prefix = "T";
        else if (loaiCombo.equals("Combo Đặc biệt")) prefix = "D";
        else if (loaiCombo.equals("Combo VIP")) prefix = "V";
        
        String ma = String.format("CB%s%05d", prefix, number);
        maComboField.setText(ma);
    }

    private void themDichVu() {
        Object[] options = {"DV001 - Massage - 500,000", "DV002 - Xông hơi - 300,000", "DV003 - Tắm trắng - 700,000"};
        
        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Chọn dịch vụ:",
                "Thêm dịch vụ vào combo",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);
        
        if (selected != null) {
            String[] parts = selected.split(" - ");
            String maDV = parts[0];
            String tenDV = parts[1];
            String donGiaStr = parts[2].replace(",", "");
            double donGia = Double.parseDouble(donGiaStr);
            
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 0).equals(maDV)) {
                    int soLuong = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
                    tableModel.setValueAt(soLuong + 1, i, 3);
                    tinhTongTien();
                    return;
                }
            }
            
            tableModel.addRow(new Object[]{maDV, tenDV, currencyFormat.format(donGia), 1});
            tinhTongTien();
        }
    }

    private void xoaDichVu() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            tableModel.removeRow(selectedRow);
            tinhTongTien();
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn dịch vụ cần xóa", "Thông báo", JOptionPane.WARNING_MESSAGE);
        }
    }

    private double tinhTongTien() {
        double tongTien = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            try {
                String donGiaStr = tableModel.getValueAt(i, 2).toString().replace(",", "");
                double donGia = Double.parseDouble(donGiaStr);
                int soLuong = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
                tongTien += donGia * soLuong;
            } catch (Exception ex) {
                // Xử lý lỗi nếu có
            }
        }
        tongTienLabel.setText("Tổng tiền: " + currencyFormat.format(tongTien) + " đ");
        return tongTien;
    }

    private void handleTaoCombo() {
        String ma = maComboField.getText().trim();
        String loaiCombo = (String) loaiComboBox.getSelectedItem();
        String moTa = moTaArea.getText().trim();
        String giaStr = giaTienField.getText().trim().replace(",", "");
        int trangThai = trangThaiBox.getSelectedIndex();

        if (moTa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mô tả không được để trống.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            moTaArea.requestFocus();
            return;
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng thêm ít nhất một dịch vụ vào combo.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double giaTien;
        try {
            giaTien = Double.parseDouble(giaStr);
            if (giaTien <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Giá tiền phải là số > 0.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            giaTienField.requestFocus();
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Thông tin combo sẽ được tạo:\n");
        sb.append("- Mã combo: ").append(ma).append("\n");
        sb.append("- Loại combo: ").append(loaiCombo).append("\n");
        sb.append("- Mô tả: ").append(moTa).append("\n");
        sb.append("- Trạng thái: ").append(trangThaiBox.getSelectedItem()).append("\n");
        sb.append("- Giá bán: ").append(currencyFormat.format(giaTien)).append(" đ\n");
        sb.append("- Số lượng dịch vụ: ").append(tableModel.getRowCount()).append("\n");
        
        int option = JOptionPane.showConfirmDialog(this, sb.toString(), "Xác nhận tạo combo", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            JOptionPane.showMessageDialog(this, "Tạo combo thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        }
    }

    private void handleDong() {
        if (JOptionPane.showConfirmDialog(this, "Bạn có muốn đóng cửa sổ?\nMọi thay đổi chưa lưu sẽ bị mất.", 
                "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    private void resetForm() {
        generateComboCode();
        loaiComboBox.setSelectedIndex(0);
        moTaArea.setText("");
        trangThaiBox.setSelectedIndex(0);
        giaTienField.setText("");
        tableModel.setRowCount(0);
        tongTienLabel.setText("Tổng tiền: 0 đ");
    }

    public static void main(String[] args) {
    	 SwingUtilities.invokeLater(() -> new TaoComBo());
    }
}
