package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class ChinhSuaPhong extends JFrame {

    private JTextField maPhongField, tenPhongField;
    private JComboBox<String> floorBox, typeBox;
    private JButton saveButton, cancelButton;
    
    private static final Map<String, String> TYPE_PREFIX = Map.of(
        "Phòng Tiêu Chuẩn", "SP",
        "Phòng Cao Cấp", "SR",
        "VIP", "DR",
        "Phòng Suite", "PS"
    );

    public ChinhSuaPhong() {
        setTitle("CHỈNH SỬA THÔNG TIN PHÒNG");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setVisible(true);

        // Panel chính
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(0, 0, 600, 600);
        add(mainPanel);

        // Logo
        try {
            ImageIcon originalIcon = new ImageIcon("img\\nenMLN.png");
            Image scaledImage = originalIcon.getImage().getScaledInstance(600, 150, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            JLabel logoLabel = new JLabel(scaledIcon);
            logoLabel.setBounds(0, 0, 600, 150);
            mainPanel.add(logoLabel);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy file ảnh logo", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        // Tiêu đề
        JLabel titleLabel = new JLabel("CHỈNH SỬA THÔNG TIN PHÒNG");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(0, 160, 600, 30);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);

        // Trường "Mã phòng"
        JLabel maPhongLabel = new JLabel("Mã phòng");
        maPhongLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        maPhongLabel.setBounds(60, 200, 480, 20);
        mainPanel.add(maPhongLabel);

        maPhongField = new JTextField();
        maPhongField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        maPhongField.setBounds(60, 225, 480, 25);
        maPhongField.setEditable(false); // Không cho chỉnh sửa mã phòng
        mainPanel.add(maPhongField);

        // Trường "Tên phòng"
        JLabel tenPhongLabel = new JLabel("Tên phòng");
        tenPhongLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        tenPhongLabel.setBounds(60, 260, 480, 20);
        mainPanel.add(tenPhongLabel);

        tenPhongField = new JTextField();
        tenPhongField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        tenPhongField.setBounds(60, 285, 480, 25);
        mainPanel.add(tenPhongField);

        // Trường "Số tầng"
        JLabel floorLabel = new JLabel("Số tầng");
        floorLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        floorLabel.setBounds(60, 320, 480, 20);
        mainPanel.add(floorLabel);

        floorBox = new JComboBox<>(new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10"});
        floorBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        floorBox.setBounds(60, 345, 480, 25);
        mainPanel.add(floorBox);

        // Trường "Loại phòng"
        JLabel typeLabel = new JLabel("Loại phòng");
        typeLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        typeLabel.setBounds(60, 380, 480, 20);
        mainPanel.add(typeLabel);

        typeBox = new JComboBox<>(new String[]{"Phòng Tiêu Chuẩn", "Phòng Cao Cấp", "Phòng Hạng Sang", "Phòng Thượng Hạng"});
        typeBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        typeBox.setBounds(60, 405, 480, 25);
        mainPanel.add(typeBox);

        // Nút "Lưu"
        saveButton = new JButton("Cập nhật");
        saveButton.setBounds(170, 450, 150, 35);
        saveButton.setFont(new Font("Arial", Font.BOLD, 13));
        saveButton.setForeground(Color.WHITE);
        saveButton.setBackground(new Color(70, 130, 180)); // Màu xanh dương
        saveButton.setFocusPainted(false);
        saveButton.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 1, true));
        mainPanel.add(saveButton);

        // Nút "Hủy"
        cancelButton = new JButton("Đóng");
        cancelButton.setBounds(330, 450, 100, 35);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 13));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBackground(new Color(255, 0, 0)); // Màu đỏ
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createLineBorder(new Color(255, 0, 0), 1, true));
        mainPanel.add(cancelButton);

        // Xử lý sự kiện
        setupEventHandlers();
        
        // Load dữ liệu phòng cần chỉnh sửa (giả lập)
        loadRoomData();
    }

    private void setupEventHandlers() {
        // Sự kiện nút Lưu
        saveButton.addActionListener(e -> {
            try {
                String maPhong = maPhongField.getText().trim();
                String tenPhong = tenPhongField.getText().trim();
                String soTang = floorBox.getSelectedItem().toString();
                String loaiPhong = typeBox.getSelectedItem().toString();

                // Validate dữ liệu
                if (maPhong.isEmpty()) {
                    throw new Exception("Mã phòng không được rỗng");
                }
                if (tenPhong.isEmpty()) {
                    throw new Exception("Tên phòng không được rỗng");
                }

                // Cập nhật vào CSDL (giả lập)
                boolean result = updateRoomInDatabase(maPhong, tenPhong, soTang, loaiPhong);
                
                if (result) {
                    JOptionPane.showMessageDialog(this,
                        "Cập nhật thông tin phòng thành công!",
                        "Thành công",
                        JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Lỗi khi cập nhật thông tin phòng",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Lỗi nhập liệu",
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        // Sự kiện nút Hủy
        cancelButton.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, 
                "Bạn có chắc muốn hủy thao tác?", 
                "Xác nhận", 
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                dispose();
            }
        });
    }

    // Giả lập load dữ liệu phòng từ CSDL
    private void loadRoomData() {
        // Giả lập dữ liệu phòng cần chỉnh sửa
        maPhongField.setText("SP0101");
        tenPhongField.setText("T0101");
        floorBox.setSelectedItem("01");
        typeBox.setSelectedItem("Phòng Tiêu Chuẩn");
    }

    // Giả lập cập nhật vào CSDL
    private boolean updateRoomInDatabase(String maPhong, String tenPhong, String soTang, String loaiPhong) {
        try {
            // Giả lập kết nối CSDL
            Thread.sleep(500);
            System.out.println("Đã cập nhật: " + maPhong + " - " + tenPhong);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChinhSuaPhong());
    }
}