package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChinhSuaDichVu extends JFrame {

    private JTextField maDichVuField, tenDichVuField, moTaField, giaDichVuField;
    private JButton generateButton, saveButton, cancelButton;
    private int currentServiceId = 1;

    public ChinhSuaDichVu() {
        setTitle("CHỈNH SỬA DỊCH VỤ");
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
        try {
            ImageIcon originalIcon = new ImageIcon("img\\nenMLN.png");
            Image scaledImage = originalIcon.getImage().getScaledInstance(600, 180, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            JLabel logoLabel = new JLabel(scaledIcon);
            logoLabel.setBounds(0, 0, 600, 180);
            mainPanel.add(logoLabel);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy file ảnh logo", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        // Tiêu đề
        JLabel titleLabel = new JLabel("CHỈNH SỬA DỊCH VỤ");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(0, 190, 600, 30);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);

        // Trường Mã dịch vụ
        JLabel maDichVuLabel = new JLabel("Mã dịch vụ");
        maDichVuLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        maDichVuLabel.setBounds(60, 230, 480, 20);
        mainPanel.add(maDichVuLabel);

        maDichVuField = new JTextField(generateServiceCode());
        maDichVuField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        maDichVuField.setBounds(60, 255, 350, 25);
        maDichVuField.setEditable(false);
        mainPanel.add(maDichVuField);

        // Nút sinh mã
        generateButton = new JButton("Tạo mã");
        generateButton.setBounds(420, 255, 120, 25);
        generateButton.setFont(new Font("Arial", Font.BOLD, 12));
        generateButton.setForeground(Color.WHITE);
        generateButton.setBackground(new Color(70, 130, 180));
        generateButton.setFocusPainted(false);
        generateButton.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 1, true));
        mainPanel.add(generateButton);

        // Trường Tên dịch vụ
        JLabel tenDichVuLabel = new JLabel("Tên dịch vụ *");
        tenDichVuLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        tenDichVuLabel.setBounds(60, 290, 480, 20);
        mainPanel.add(tenDichVuLabel);

        tenDichVuField = new JTextField();
        tenDichVuField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        tenDichVuField.setBounds(60, 315, 480, 25);
        mainPanel.add(tenDichVuField);

        // Trường Mô tả
        JLabel moTaLabel = new JLabel("Mô tả *");
        moTaLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        moTaLabel.setBounds(60, 350, 480, 20);
        mainPanel.add(moTaLabel);

        moTaField = new JTextField();
        moTaField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        moTaField.setBounds(60, 375, 480, 25);
        mainPanel.add(moTaField);

        // Trường Giá dịch vụ
        JLabel giaDichVuLabel = new JLabel("Giá dịch vụ *");
        giaDichVuLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        giaDichVuLabel.setBounds(60, 410, 480, 20);
        mainPanel.add(giaDichVuLabel);

        giaDichVuField = new JTextField();
        giaDichVuField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        giaDichVuField.setBounds(60, 435, 480, 25);
        mainPanel.add(giaDichVuField);

        // Nút Lưu
        saveButton = new JButton("Chỉnh sửa");
        saveButton.setBounds(170, 490, 130, 35);
        saveButton.setFont(new Font("Arial", Font.BOLD, 13));
        saveButton.setForeground(Color.WHITE);
        saveButton.setBackground(new Color(150, 100, 170));
        saveButton.setFocusPainted(false);
        saveButton.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 1, true));
        mainPanel.add(saveButton);

        // Nút Hủy
        cancelButton = new JButton("Đóng");
        cancelButton.setBounds(310, 490, 130, 35);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 13));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBackground(new Color(255, 0, 0));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createLineBorder(new Color(255, 0, 0), 1, true));
        mainPanel.add(cancelButton);

        // Xử lý sự kiện
        setupEventHandlers();
    }

    private void setupEventHandlers() {
        // Sự kiện nút Tạo mã
        generateButton.addActionListener(e -> {
            currentServiceId++; // Tăng ID dịch vụ
            maDichVuField.setText(generateServiceCode()); // Tạo mã mới
        });

        // Sự kiện nút Lưu
        saveButton.addActionListener(e -> {
            try {
                String maDichVu = maDichVuField.getText().trim();
                String tenDichVu = tenDichVuField.getText().trim();
                String moTa = moTaField.getText().trim();
                String giaText = giaDichVuField.getText().trim();

                // Validate dữ liệu
                if (!maDichVu.matches("^DV\\d{3}$")) {
                    throw new Exception("Mã dịch vụ phải có dạng DV + 3 số (ví dụ: DV001)");
                }
                if (tenDichVu.isEmpty()) {
                    throw new Exception("Tên dịch vụ không được rỗng");
                }
                if (moTa.isEmpty()) {
                    throw new Exception("Mô tả không được rỗng");
                }
                if (giaText.isEmpty()) {
                    throw new Exception("Giá dịch vụ không được rỗng");
                }

                double giaDichVu;
                try {
                    giaDichVu = Double.parseDouble(giaText);
                    if (giaDichVu < 0) {
                        throw new Exception("Giá dịch vụ phải >= 0");
                    }
                } catch (NumberFormatException ex) {
                    throw new Exception("Giá dịch vụ phải là số");
                }

                // Giả lập lưu vào CSDL
                boolean result = saveServiceToDatabase(maDichVu, tenDichVu, moTa, giaDichVu);

                if (result) {
                    JOptionPane.showMessageDialog(this,
                        "Lưu dịch vụ thành công!\nMã: " + maDichVu,
                        "Thành công",
                        JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                    maDichVuField.setText(generateServiceCode());
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Lỗi khi lưu dịch vụ",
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

    // Tạo mã dịch vụ mới (DV + 3 số)
    private String generateServiceCode() {
        return "DV" + String.format("%03d", currentServiceId);
    }

    // Giả lập lưu vào CSDL
    private boolean saveServiceToDatabase(String maDichVu, String tenDichVu, String moTa, double giaDichVu) {
        try {
            // Giả lập kết nối CSDL
            Thread.sleep(500);
            System.out.println("Đã lưu: " + maDichVu + " - " + tenDichVu + " - " + giaDichVu);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void clearFields() {
        tenDichVuField.setText("");
        moTaField.setText("");
        giaDichVuField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChinhSuaDichVu());
    }
}
