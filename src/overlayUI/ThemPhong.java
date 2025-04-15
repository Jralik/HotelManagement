package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class ThemPhong extends JFrame {

    private JTextField maPhongField, tenPhongField;
    private JComboBox<String> floorBox, typeBox;
    private JButton generateButton;
    
    // Map lưu trữ số thứ tự tiếp theo cho mỗi loại phòng+tầng
    private Map<String, Integer> roomCounter = new HashMap<>();
    private static final Map<String, String> TYPE_PREFIX = Map.of(
        "Phòng Tiêu Chuẩn", "SP",
        "Phòng Cao Cấp", "SR",
        "VIP", "DR",
        "Phòng Suite", "PS"
    );

    public ThemPhong() {
        setTitle("Thêm phòng");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setVisible(true);

        // Panel chính
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(0, 0, 600, 700);
        add(mainPanel);

        // Logo
        ImageIcon originalIcon = new ImageIcon("img\\nenMLN.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(600, 180, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel logoLabel = new JLabel(scaledIcon);
        logoLabel.setBounds(0, 0, 600, 180);
        mainPanel.add(logoLabel);

        // Tiêu đề
        JLabel titleLabel = new JLabel("THÊM PHÒNG");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(0, 190, 600, 30);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);

        // Trường "Mã phòng"
        JLabel maPhongLabel = new JLabel("Mã phòng");
        maPhongLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        maPhongLabel.setBounds(60, 230, 480, 20);
        mainPanel.add(maPhongLabel);

        maPhongField = new JTextField();
        maPhongField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        maPhongField.setBounds(60, 255, 350, 25);
        maPhongField.setEditable(false); // Không cho chỉnh sửa trực tiếp
        mainPanel.add(maPhongField);

        // Nút sinh mã
        generateButton = new JButton("Tạo mã");
        generateButton.setBounds(420, 255, 120, 25);
        generateButton.setFont(new Font("Arial", Font.BOLD, 12));
        generateButton.setForeground(Color.WHITE);
        generateButton.setBackground(new Color(70, 130, 180)); // Màu xanh dương
        generateButton.setFocusPainted(false);
        generateButton.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 1, true));
        mainPanel.add(generateButton);

        // Trường "Tên phòng"
        JLabel tenPhongLabel = new JLabel("Tên phòng)");
        tenPhongLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        tenPhongLabel.setBounds(60, 290, 480, 20);
        mainPanel.add(tenPhongLabel);

        tenPhongField = new JTextField();
        tenPhongField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        tenPhongField.setBounds(60, 315, 480, 25);
        tenPhongField.setEditable(false); // Tự động sinh từ mã phòng
        mainPanel.add(tenPhongField);

        // Trường "Số tầng"
        JLabel floorLabel = new JLabel("Số tầng ");
        floorLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        floorLabel.setBounds(60, 350, 480, 20);
        mainPanel.add(floorLabel);

        floorBox = new JComboBox<>(new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10"});
        floorBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        floorBox.setBounds(60, 375, 480, 25);
        mainPanel.add(floorBox);

        // Trường "Loại phòng"
        JLabel typeLabel = new JLabel("Loại phòng ");
        typeLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        typeLabel.setBounds(60, 410, 480, 20);
        mainPanel.add(typeLabel);

        typeBox = new JComboBox<>(new String[]{"Phòng Tiêu Chuẩn", "Phòng Cao Cấp", "Phòng Hạng Sang", "Phòng Thượng Hạng"});
        typeBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        typeBox.setBounds(60, 435, 480, 25);
        mainPanel.add(typeBox);

        // Nút "Thêm phòng"
        JButton addButton = new JButton("Thêm phòng");
        addButton.setBounds(170, 550, 130, 35);
        addButton.setFont(new Font("Arial", Font.BOLD, 13));
        addButton.setForeground(Color.WHITE);
        addButton.setBackground(new Color(150, 100, 170));
        mainPanel.add(addButton);

        // Nút "Đóng"
        JButton closeButton = new JButton("Đóng");
        closeButton.setBounds(310, 550, 130, 35);
        closeButton.setFont(new Font("Arial", Font.BOLD, 13));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBackground(new Color(255, 0, 0));
        mainPanel.add(closeButton);

        // ========= XỬ LÝ SỰ KIỆN ========= //

        // Sự kiện khi thay đổi loại phòng hoặc tầng
        ActionListener generateListener = e -> generateRoomCode();
        typeBox.addActionListener(generateListener);
        floorBox.addActionListener(generateListener);

        // Sự kiện nút tạo mã
        generateButton.addActionListener(e -> generateRoomCode());

        // Sự kiện nút thêm phòng
        addButton.addActionListener(e -> {
            String maPhong = maPhongField.getText().trim();
            String tenPhong = tenPhongField.getText().trim();

            if (!validateRoomCode(maPhong)) {
                JOptionPane.showMessageDialog(this, 
                    "Mã phòng không hợp lệ!\nĐịnh dạng: 2 chữ + 2 số tầng + 2 số",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!tenPhong.matches("^T\\d{4}$")) {
                JOptionPane.showMessageDialog(this,
                    "Tên phòng phải bắt đầu bằng T và 4 số cuối mã phòng",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Thêm vào CSDL (giả lập)
            boolean result = addRoomToDatabase(maPhong, tenPhong, 
                floorBox.getSelectedItem().toString(), 
                typeBox.getSelectedItem().toString());
            
            if (result) {
                JOptionPane.showMessageDialog(this,
                    "Thêm phòng thành công!\nMã: " + maPhong + "\nTên: " + tenPhong,
                    "Thành công", JOptionPane.INFORMATION_MESSAGE);
                generateRoomCode(); // Tạo mã mới
            } else {
                JOptionPane.showMessageDialog(this,
                    "Lỗi khi thêm phòng! Mã phòng có thể đã tồn tại.",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Sự kiện nút đóng
        closeButton.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, 
                "Bạn có chắc muốn đóng?", "Xác nhận", 
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        // Tạo mã ban đầu
        generateRoomCode();
    }

    // Tạo mã phòng theo quy tắc
    private void generateRoomCode() {
        String type = typeBox.getSelectedItem().toString();
        String floor = floorBox.getSelectedItem().toString();
        String prefix = TYPE_PREFIX.get(type);
        
        if (prefix == null) {
            JOptionPane.showMessageDialog(this, 
                "Loại phòng không hợp lệ", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Tạo key để lưu số thứ tự
        String key = type + "-" + floor;
        int nextNumber = roomCounter.getOrDefault(key, 1);
        
        // Định dạng mã phòng: 2 chữ + 2 số tầng + 2 số thứ tự
        String maPhong = prefix + floor + String.format("%02d", nextNumber);
        maPhongField.setText(maPhong);
        
        // Tạo tên phòng: T + 4 số cuối mã
        tenPhongField.setText("T" + maPhong.substring(2));
        
        // Tăng số thứ tự cho lần sau
        roomCounter.put(key, nextNumber + 1);
    }

    // Validate mã phòng
    private boolean validateRoomCode(String code) {
        return code.matches("^(SP|SR|DR|PS)\\d{4}$");
    }

    // Giả lập thêm vào CSDL
    private boolean addRoomToDatabase(String maPhong, String tenPhong, String soTang, String loaiPhong) {
        try {
            // Giả lập kết nối CSDL
            Thread.sleep(500);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ThemPhong());
    }
}
