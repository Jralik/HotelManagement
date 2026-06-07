package gui;

import javax.swing.*;
import dao.DAO_NhanVien;
import dao.DAO_TaiKhoan;
import entity.NhanVien;
import entity.TaiKhoan;
import overlayUI.KhoiPhucTaiKhoan;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.sql.SQLException;

public class DangNhap extends JFrame {
    // Các thành phần giao diện
    private JPasswordField password; // Ô nhập mật khẩu
    private JTextField username;     // Ô nhập tên đăng nhập
    
    // Màu sắc cho placeholder và text nhập liệu
    private final Color PLACEHOLDER_COLOR = new Color(150, 150, 150);
    private final Color INPUT_COLOR = Color.BLACK;
    
    // Biến kiểm tra trạng thái placeholder
    private boolean isUsernamePlaceholder = true;
    private boolean isPasswordPlaceholder = true;
    
    public static boolean daKhoiDong = false;

    public DangNhap() {
        // Thiết lập cơ bản cho frame 
        setTitle("");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Hiển thị giữa màn hình
        setLayout(new BorderLayout()); // Sử dụng BorderLayout
        setResizable(false);

        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/img/logoungdung.jpg"));
            setIconImage(icon.getImage());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ========== Panel bên trái: Hình ảnh khách sạn ==========
        BackgroundPanel leftPanel = new BackgroundPanel(getClass().getResource("/img/TrangChu1.jpg"));
        leftPanel.setPreferredSize(new Dimension(600, 700));
        add(leftPanel, BorderLayout.WEST);

        // ========== Panel bên phải: Form đăng nhập ==========
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(40, 60, 80)); // Màu nền xanh đậm
        rightPanel.setPreferredSize(new Dimension(400, 700));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 20));

        // Logo khách sạn
        JLabel logo = new JLabel(new ImageIcon(getClass().getResource("/img/logoKhachSan.png")));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(logo);

        // Tiêu đề
        JLabel title = new JLabel("Khách Sạn MiLoNg Hotel");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(new Color(0, 102, 204)); // Màu xanh dương
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        rightPanel.add(title);

        // ===== Panel tên đăng nhập =====
        JLabel usernameLabel = new JLabel("Tên đăng nhập:");
        usernameLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        usernameLabel.setForeground(Color.WHITE);

        username = new JTextField();
        setupUsernameField(""); // Thiết lập placeholder cho username

        JLayeredPane usernameLayeredPane = new JLayeredPane();
        usernameLayeredPane.setPreferredSize(new Dimension(340, 40));
        usernameLayeredPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        username.setBounds(0, 0, 340, 40);
        usernameLayeredPane.add(username, JLayeredPane.DEFAULT_LAYER);

        JPanel usernamePanel = new JPanel();
        usernamePanel.setLayout(new BoxLayout(usernamePanel, BoxLayout.Y_AXIS));
        usernamePanel.setBackground(new Color(40, 60, 80));
        usernamePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        usernamePanel.add(usernameLabel);
        usernamePanel.add(Box.createVerticalStrut(5));
        usernamePanel.add(usernameLayeredPane);
        rightPanel.add(usernamePanel);
        rightPanel.add(Box.createVerticalStrut(10));

        // ===== Panel mật khẩu =====
        JLabel passwordLabel = new JLabel("Mật khẩu:");
        passwordLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        passwordLabel.setForeground(Color.WHITE);

        password = new JPasswordField();
        setupPasswordField(""); // Thiết lập placeholder cho password

        // Icon hiển thị/ẩn mật khẩu
        ImageIcon eyeOnIcon = new ImageIcon(new ImageIcon(getClass().getResource("/img/Eye_on.png")).getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        ImageIcon eyeOffIcon = new ImageIcon(new ImageIcon(getClass().getResource("/img/Eye_off.png")).getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        JLabel eyeIcon = new JLabel(eyeOffIcon);
        eyeIcon.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Hiệu ứng con trỏ

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(340, 40));
        layeredPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        password.setBounds(0, 0, 340, 40);
        eyeIcon.setBounds(310, 10, 20, 20);

        layeredPane.add(password, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(eyeIcon, JLayeredPane.PALETTE_LAYER);

        JPanel passwordPanel = new JPanel();
        passwordPanel.setLayout(new BoxLayout(passwordPanel, BoxLayout.Y_AXIS));
        passwordPanel.setBackground(new Color(40, 60, 80));
        passwordPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordPanel.add(passwordLabel);
        passwordPanel.add(Box.createVerticalStrut(5));
        passwordPanel.add(layeredPane);
        rightPanel.add(passwordPanel);
        rightPanel.add(Box.createVerticalStrut(15));

        // ===== Nút đăng nhập =====
        JButton loginBtn = new JButton("Đăng Nhập");
        loginBtn.setPreferredSize(new Dimension(100, 40));
        loginBtn.setMaximumSize(new Dimension(175, 40));
        loginBtn.setBackground(Color.BLACK);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(loginBtn);

        // ===== Link quên mật khẩu =====
        JLabel forgetLabel = new JLabel("<html><a style='color:white;href='#'>Quên mật khẩu?</a></html>");
        forgetLabel.setForeground(new Color(255, 255, 255));
        forgetLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        forgetLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(forgetLabel);

        add(rightPanel, BorderLayout.EAST);

        // ===== Sự kiện hiển thị/ẩn mật khẩu =====
        final boolean[] isVisible = {false};
        eyeIcon.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Nếu đang là placeholder, loại bỏ placeholder trước
                if (isPasswordPlaceholder) {
                    password.setText("");                      // Xóa placeholder
                    password.setForeground(INPUT_COLOR);       // Đổi màu chữ
                    isPasswordPlaceholder = false;
                }

                if (isVisible[0]) {
                    password.setEchoChar('\u2022'); // Ký tự bullet
                    eyeIcon.setIcon(eyeOffIcon);
                } else {
                    password.setEchoChar((char) 0); // Hiển thị plain text
                    eyeIcon.setIcon(eyeOnIcon);
                }
                isVisible[0] = !isVisible[0];
            }
        });

        // ===== Sự kiện đăng nhập =====
        loginBtn.addActionListener(e -> xuLyLogin());
        username.addActionListener(e -> xuLyLogin()); // Enter trên ô username
        password.addActionListener(e -> xuLyLogin()); // Enter trên ô password

        // ===== Sự kiện quên mật khẩu =====
        forgetLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new KhoiPhucTaiKhoan().setVisible(true); // Mở form khôi phục mật khẩu
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                forgetLabel.setText("<html><a href='#' style='color:white;style='color:#ffcc00;'>Quên mật khẩu?</a></html>");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                forgetLabel.setText("<html><a style='color:yellow;href='#'>Quên mật khẩu?</a></html>");
            }
        });
    }

    // Thiết lập placeholder cho ô username
    private void setupUsernameField(String placeholder) {
        username.setForeground(PLACEHOLDER_COLOR);
        username.setText(placeholder);
        
        username.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (isUsernamePlaceholder) {
                    username.setText("");
                    username.setForeground(INPUT_COLOR);
                    isUsernamePlaceholder = false;
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (username.getText().isEmpty()) {
                    username.setForeground(PLACEHOLDER_COLOR);
                    username.setText(placeholder);
                    isUsernamePlaceholder = true;
                }
            }
        });
    }

    // Thiết lập placeholder cho ô password
    private void setupPasswordField(String placeholder) {
        password.setEchoChar((char) 0); // Hiển thị plain text khi là placeholder
        password.setForeground(PLACEHOLDER_COLOR);
        password.setText(placeholder);
        
        password.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (isPasswordPlaceholder) {
                    password.setText("");
                    password.setEchoChar('\u2022'); // Chuyển sang ký tự bullet
                    password.setForeground(INPUT_COLOR);
                    isPasswordPlaceholder = false;
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (password.getPassword().length == 0) {
                    password.setEchoChar((char) 0);
                    password.setForeground(PLACEHOLDER_COLOR);
                    password.setText(placeholder);
                    isPasswordPlaceholder = true;
                }
            }
        });
    }

    // Xử lý đăng nhập
    private void xuLyLogin() {
        String usernameText = username.getText().trim();
        String passwordText = new String(password.getPassword()).trim();
        UIManager.put("OptionPane.okButtonText", "Xác nhận");
        
        try {
            // Kiểm tra dữ liệu nhập
            if (usernameText.isEmpty() || passwordText.isEmpty()) {
                throw new IllegalArgumentException("Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu");
            }

            // Xác thực tài khoản
            DAO_TaiKhoan taiKhoanDAO = new DAO_TaiKhoan();
            TaiKhoan taiKhoan = taiKhoanDAO.kiemTraDangNhap(usernameText, passwordText);
            
            if (taiKhoan != null) {
                // Lấy thông tin nhân viên
                DAO_NhanVien nhanVienDAO = new DAO_NhanVien();
                NhanVien nhanVien = nhanVienDAO.getNhanVienTheoIdTaiKhoan(taiKhoan.getIdTaiKhoan());
                
                // Kiểm tra trạng thái nhân viên
                if (!nhanVien.getTrangThai().equalsIgnoreCase("Đang làm")) {
                    throw new Exception("Tài khoản thuộc về nhân viên này đã nghỉ làm!");
                }
                else if (nhanVien != null) {
                    new TrangChu(nhanVien); 
                    dispose(); 
                } else {
                	try {
                        // Giả lập lỗi đăng nhập sai
                        throw new Exception("Không tìm thấy thông tin nhân viên");
                    } catch (Exception e) {
                        // Hiển thị hộp thoại với tiêu đề trống (không có chữ "Lỗi")
                        JOptionPane.showMessageDialog(null, e.getMessage(), "", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
            	try {
                    // Giả lập lỗi đăng nhập sai
                    throw new Exception("Tên đăng nhập hoặc mật khẩu không đúng");
                } catch (Exception e) {
                    // Hiển thị hộp thoại với tiêu đề trống (không có chữ "Lỗi")
                    JOptionPane.showMessageDialog(null, e.getMessage(), "", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, 
                "Lỗi kết nối cơ sở dữ liệu: " + ex.getMessage(), 
                "", 
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(), 
                "Lỗi", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    // Lớp nội bộ cho panel hình nền
    private class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        public BackgroundPanel(URL url) {
            this.backgroundImage = new ImageIcon(url).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }

    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoadDataScreen().startLoading());
        daKhoiDong = true;
    }
}