package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.sql.*;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import connectDB.ConnectDB;

public class KhoiPhucTaiKhoan extends JFrame {
    private JTextField maNVField, sdtField, emailField;

    public KhoiPhucTaiKhoan() {
        setTitle("");
        setSize(500, 370);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Tạo icon trống để xóa icon mặc định
        BufferedImage blankImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        setIconImage(blankImage);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        mainPanel.setBackground(new Color(40, 60, 80));

        JLabel title = new JLabel("Khôi phục tài khoản");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(20));

        mainPanel.add(createLabeledField("Mã nhân viên:", maNVField = new JTextField()));
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(createLabeledField("Số điện thoại:", sdtField = new JTextField()));
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(createLabeledField("Email:", emailField = new JTextField()));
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

        recoverBtn.addActionListener(e -> {
            // Hiệu ứng: đổi màu nền khi nhấn
            Color originalColor = recoverBtn.getBackground();
            recoverBtn.setBackground(new Color(0, 153, 255)); // Màu sáng hơn

            // Tạo hiệu ứng delay đổi màu lại
            Timer timer = new Timer(150, evt -> recoverBtn.setBackground(originalColor));
            timer.setRepeats(false); // chỉ chạy 1 lần
            timer.start();

            // Bắt đầu xử lý như cũ
            String maNV = maNVField.getText().trim();
            String sdt = sdtField.getText().trim();
            String email = emailField.getText().trim();

            if (maNV.isEmpty() || sdt.isEmpty() || email.isEmpty()) {
                JOptionPane.showOptionDialog(
                    this,
                    "Vui lòng nhập đầy đủ thông tin!",
                    "",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.WARNING_MESSAGE,
                    null,
                    new Object[]{"Xác nhận"},
                    "Xác nhận"
                );
                return;
            }

            try {
                String accountId = getAccountIdFromNhanVien(maNV, sdt, email);
                if (accountId != null) {
                    String password = getPasswordFromDatabase(accountId);
                    if (password != null) {
                        sendPasswordEmail(email, maNV, password);
                    } else {
                        JOptionPane.showMessageDialog(this, "Không tìm thấy mật khẩu cho tài khoản này!", "", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                	JOptionPane.showOptionDialog(
                		    this,
                		    "Không tìm thấy tài khoản phù hợp với thông tin đã nhập!",
                		    "", // tiêu đề
                		    JOptionPane.DEFAULT_OPTION,
                		    JOptionPane.ERROR_MESSAGE,
                		    null,
                		    new Object[]{"Xác nhận"}, // Tùy chỉnh nút
                		    "Xác nhận" // nút mặc định được chọn
                		);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi truy vấn cơ sở dữ liệu: " + ex.getMessage(), "", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
    }

    private String getAccountIdFromNhanVien(String maNV, String sdt, String email) throws SQLException {
        Connection con = ConnectDB.getConnection();
        String query = "SELECT taiKhoan FROM NhanVien WHERE maNhanVien = ? AND sdt = ? AND email = ?";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setString(1, maNV);
            stmt.setString(2, sdt);
            stmt.setString(3, email);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("taiKhoan");
            }
        }
        return null;
    }

    private String getPasswordFromDatabase(String accountId) throws SQLException {
        Connection con = ConnectDB.getConnection();
        String query = "SELECT matKhau FROM TaiKhoan WHERE idTaiKhoan = ?";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setString(1, accountId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("matKhau");
            }
        }
        return null;
    }

    private void sendPasswordEmail(String toEmail, String employeeId, String password) {
        int confirm = JOptionPane.showOptionDialog(this,
                "Bạn có chắc chắn muốn gửi mật khẩu đến email này?",
                "",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Có", "Không"},
                "Có");

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        JDialog loadingDialog = new JDialog(this, "", true);
        loadingDialog.setSize(300, 100);
        loadingDialog.setLocationRelativeTo(this);
        loadingDialog.setLayout(new BorderLayout());
        loadingDialog.add(new JLabel("Vui lòng chờ trong khi hệ thống gửi email...", JLabel.CENTER), BorderLayout.CENTER);
        loadingDialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() {
                try {
                    String fromEmail = "nguyenvannguyen2552004@gmail.com";
                    String appPassword = "aqbfzvvasbabxroy";

                    Properties props = new Properties();
                    props.put("mail.smtp.auth", "true");
                    props.put("mail.smtp.starttls.enable", "true");
                    props.put("mail.smtp.host", "smtp.gmail.com");
                    props.put("mail.smtp.port", "587");

                    Session session = Session.getInstance(props, new Authenticator() {
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(fromEmail, appPassword);
                        }
                    });

                    Message message = new MimeMessage(session);
                    message.setFrom(new InternetAddress(fromEmail));
                    message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
                    message.setSubject("Khôi phục mật khẩu - Mã nhân viên: " + employeeId);

                    String emailContent = "Xin chào,\n\n"
                            + "Bạn đã yêu cầu khôi phục mật khẩu cho tài khoản của mình.\n"
                            + "Dưới đây là thông tin mật khẩu của bạn:\n\n"
                            + "Mã nhân viên: " + employeeId + "\n"
                            + "Mật khẩu: " + password + "\n\n"
                            + "Vui lòng đăng nhập và thay đổi mật khẩu ngay sau khi nhận được email này.\n\n"
                            + "Trân trọng,\n"
                            + "Bộ phận hỗ trợ nhé";

                    message.setText(emailContent);
                    Transport.send(message);
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            }

            @Override
            protected void done() {
                loadingDialog.dispose();
                try {
                    boolean success = get();
                    if (success) {
                        int option = JOptionPane.showOptionDialog(
                                KhoiPhucTaiKhoan.this,
                                "Gửi email thành công! Mật khẩu đã được gửi đến email của bạn.",
                                "",
                                JOptionPane.DEFAULT_OPTION,
                                JOptionPane.INFORMATION_MESSAGE,
                                null,
                                new Object[]{"Hoàn thành"},
                                "Hoàn thành");

                        if (option == 0) {
                            dispose();
                        }
                    } else {
                        JOptionPane.showMessageDialog(KhoiPhucTaiKhoan.this,
                                "Gửi email thất bại! Vui lòng kiểm tra lại thông tin hoặc kết nối mạng.",
                                "",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(KhoiPhucTaiKhoan.this,
                            "Đã xảy ra lỗi khi gửi email: " + e.getMessage(),
                            "",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        };

        worker.execute();
        loadingDialog.setVisible(true);
    }

    private JPanel createLabeledField(String labelText, JTextField textField) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(40, 60, 80)); // cập nhật màu nền

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setForeground(Color.WHITE); // đổi màu chữ để nổi bật trên nền tối
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        textField.setPreferredSize(new Dimension(300, 30));
        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        textField.setBackground(Color.WHITE);
        textField.setForeground(Color.BLACK);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(textField);

        return panel;
    }

    public static void main(String[] args) {
        if (!gui.DangNhap.daKhoiDong) {
            JOptionPane.showOptionDialog(
                null,
                "Vui lòng mở màn hình đăng nhập trước!",
                "",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.WARNING_MESSAGE,
                null,
                new Object[]{"Xác nhận"},
                "Xác nhận"
            );
            return;
        }

        SwingUtilities.invokeLater(() -> {
            new KhoiPhucTaiKhoan().setVisible(true);
        });
    }

}
