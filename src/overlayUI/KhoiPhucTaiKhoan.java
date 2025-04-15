package overlayUI;

import javax.swing.*;
import java.awt.*;

public class KhoiPhucTaiKhoan extends JFrame {
	// Khai báo các field ở class-level
	private JTextField maNVField, sdtField, emailField, idField;
	
    public KhoiPhucTaiKhoan() {
        setTitle("Khôi phục tài khoản");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        mainPanel.setBackground(new Color(240, 248, 255)); // light background

        JLabel title = new JLabel("Khôi phục tài khoản");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0, 102, 204));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(20));

        maNVField = createInputField("Mã nhân viên:");
        sdtField = createInputField("Số điện thoại:");
        emailField = createInputField("Email:");
        idField = createInputField("ID tài khoản:");

        mainPanel.add(createLabeledField("Mã nhân viên:", maNVField = new JTextField()));
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(createLabeledField("Số điện thoại:", sdtField = new JTextField()));
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(createLabeledField("Email:", emailField = new JTextField()));
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(createLabeledField("ID Tài khoản:", idField = new JTextField()));
        mainPanel.add(Box.createVerticalStrut(20));

        JButton recoverBtn = new JButton("Khôi phục");
        recoverBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        recoverBtn.setBackground(new Color(0, 102, 204));
        recoverBtn.setForeground(Color.WHITE);
        recoverBtn.setFocusPainted(false);
        recoverBtn.setFont(new Font("Arial", Font.BOLD, 14));
        recoverBtn.setPreferredSize(new Dimension(150, 40));
        mainPanel.add(recoverBtn);

        add(mainPanel, BorderLayout.CENTER);

        // Sự kiện click
        recoverBtn.addActionListener(e -> {
            String maNV = maNVField.getText().trim();
            String sdt = sdtField.getText().trim();
            String email = emailField.getText().trim();
            String id = idField.getText().trim();

            if (maNV.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập mã nhân viên!", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
                maNVField.requestFocus();
            } else if (sdt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại!", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
                sdtField.requestFocus();
            } else if (email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập email!", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
                emailField.requestFocus();
            } else if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập ID tài khoản!", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
                idField.requestFocus();
            } else {
                // Nếu đầy đủ
                JOptionPane.showMessageDialog(this, "Tài khoản đã được gửi về email!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                dispose(); // đóng cửa sổ sau khi gửi
            }
        });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new KhoiPhucTaiKhoan().setVisible(true);
        });
    }
    
    // các hàm phụ 
    
    
    private JPanel createLabeledField(String labelText, JTextField textField) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 248, 255));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        textField.setPreferredSize(new Dimension(300, 30));
        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(textField);

        return panel;
    }
    
    private JTextField createInputField(String labelText) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField textField = new JTextField();
        textField.setPreferredSize(new Dimension(300, 30));
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.add(label, BorderLayout.NORTH);
        panel.add(textField, BorderLayout.CENTER);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Gói panel vào Box để đặt vào main layout
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBackground(new Color(240, 248, 255));
        wrapper.add(panel);
        return textField;
    }
}
