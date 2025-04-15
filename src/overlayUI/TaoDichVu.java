package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class TaoDichVu extends JFrame {

    private JTextField maDichVuTextField, tenDichVuTextField, giaDichVuTextField;
    private JTextArea moTaTextArea;
    private JButton taoButton, dongButton;
    private JLabel imageLabel;
    private JComboBox<String> comboBoxCombo;

    public TaoDichVu() {
        setTitle("Tạo Dịch Vụ");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 650);
        setLayout(null);
        setResizable(false);
        setUndecorated(true); // Loại bỏ thanh tiêu đề
        setVisible(true);

        // Màu nền
        Color backgroundColor = new Color(240, 240, 240);
        getContentPane().setBackground(backgroundColor);

        // Thêm hình ảnh logo
        try {
            File imageFile = new File("img/logodau.jpg");
            Image image = ImageIO.read(imageFile).getScaledInstance(400, 120, Image.SCALE_SMOOTH);
            ImageIcon imageIcon = new ImageIcon(image);
            imageLabel = new JLabel(imageIcon);
            imageLabel.setBounds(0, 0, 400, 120);
            add(imageLabel);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh logo", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        // Label tiêu đề
        JLabel titleLabel = new JLabel("TẠO DỊCH VỤ");
        titleLabel.setBounds(130, 130, 150, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel);

        // Mã Dịch Vụ (tự động phát sinh nhưng hiển thị trong ô input)
        JLabel maDichVuLabel = new JLabel("Mã Dịch Vụ:");
        maDichVuLabel.setBounds(20, 160, 350, 20);
        add(maDichVuLabel);
        
        maDichVuTextField = new JTextField(generateMaDichVu());
        maDichVuTextField.setBounds(20, 180, 350, 25);
        maDichVuTextField.setEditable(false); // Không cho chỉnh sửa
        maDichVuTextField.setBackground(Color.WHITE);
        add(maDichVuTextField);

        // Tên Dịch Vụ
        JLabel tenDichVuLabel = new JLabel("Tên Dịch Vụ (bắt buộc):");
        tenDichVuLabel.setBounds(20, 210, 350, 20);
        add(tenDichVuLabel);
        tenDichVuTextField = new JTextField();
        tenDichVuTextField.setBounds(20, 230, 350, 25);
        add(tenDichVuTextField);

        // Giá Dịch Vụ
        JLabel giaDichVuLabel = new JLabel("Giá Dịch Vụ (>= 0):");
        giaDichVuLabel.setBounds(20, 260, 350, 20);
        add(giaDichVuLabel);
        giaDichVuTextField = new JTextField();
        giaDichVuTextField.setBounds(20, 280, 350, 25);
        add(giaDichVuTextField);

        // Mô Tả
        JLabel moTaLabel = new JLabel("Mô Tả (bắt buộc):");
        moTaLabel.setBounds(20, 310, 350, 20);
        add(moTaLabel);
        moTaTextArea = new JTextArea();
        moTaTextArea.setLineWrap(true);
        moTaTextArea.setWrapStyleWord(true);
        JScrollPane moTaScrollPane = new JScrollPane(moTaTextArea);
        moTaScrollPane.setBounds(20, 330, 350, 80);
        add(moTaScrollPane);

        // Combo Dịch Vụ
        JLabel comboLabel = new JLabel("Combo Dịch Vụ (nếu có):");
        comboLabel.setBounds(20, 420, 350, 20);
        add(comboLabel);
        
        // Giả lập danh sách combo dịch vụ
        String[] comboOptions = {"Không có", "Combo 1 - Giảm 10%", "Combo 2 - Giảm 20%", "Combo 3 - Giảm 30%"};
        comboBoxCombo = new JComboBox<>(comboOptions);
        comboBoxCombo.setBounds(20, 440, 350, 25);
        add(comboBoxCombo);

        // Button Tạo
        taoButton = new JButton("Tạo Dịch Vụ");
        taoButton.setBounds(50, 490, 140, 40);
        taoButton.setBackground(new Color(50, 205, 50)); // Màu xanh lá
        taoButton.setForeground(Color.WHITE);
        taoButton.setFont(new Font("Arial", Font.BOLD, 14));
        taoButton.setFocusPainted(false);
        add(taoButton);

        // Button Đóng
        dongButton = new JButton("Đóng");
        dongButton.setBounds(210, 490, 140, 40);
        dongButton.setBackground(new Color(255, 0, 0)); // Màu đỏ
        dongButton.setForeground(Color.WHITE);
        dongButton.setFont(new Font("Arial", Font.BOLD, 14));
        dongButton.setFocusPainted(false);
        add(dongButton);

        // Xử lý sự kiện
        dongButton.addActionListener(e -> dispose());

        taoButton.addActionListener(e -> {
            try {
                String maDV = maDichVuTextField.getText();
                String tenDV = tenDichVuTextField.getText().trim();
                String giaDVText = giaDichVuTextField.getText().trim();
                String moTa = moTaTextArea.getText().trim();
                String combo = (String) comboBoxCombo.getSelectedItem();

                // Validate dữ liệu
                if (tenDV.isEmpty()) {
                    throw new Exception("Tên dịch vụ không được để trống");
                }
                
                if (moTa.isEmpty()) {
                    throw new Exception("Mô tả không được để trống");
                }
                
                if (giaDVText.isEmpty()) {
                    throw new Exception("Giá dịch vụ không được để trống");
                }
                
                double giaDV;
                try {
                    giaDV = Double.parseDouble(giaDVText);
                    if (giaDV < 0) {
                        throw new Exception("Giá dịch vụ phải >= 0");
                    }
                } catch (NumberFormatException ex) {
                    throw new Exception("Giá dịch vụ phải là số");
                }

                // Hiển thị thông báo thành công
                JOptionPane.showMessageDialog(this, 
                    "Tạo dịch vụ thành công!\n" +
                    "Mã DV: " + maDV + "\n" +
                    "Tên DV: " + tenDV + "\n" +
                    "Giá: " + giaDV + "\n" +
                    "Mô tả: " + moTa + "\n" +
                    "Combo: " + combo, 
                    "Thành công", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Reset form và tạo mã mới
                resetForm();
                maDichVuTextField.setText(generateMaDichVu());
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        setLocationRelativeTo(null);
        
    }

    private String generateMaDichVu() {
        // Giả lập tạo mã dịch vụ DV + 3 số (trong thực tế nên lấy từ database)
        int stt = (int)(Math.random() * 900) + 100; // Random từ 100-999
        return "DV" + stt;
    }

    private void resetForm() {
        tenDichVuTextField.setText("");
        giaDichVuTextField.setText("");
        moTaTextArea.setText("");
        comboBoxCombo.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaoDichVu());
    }
}