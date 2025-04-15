package gui;

import javax.swing.*;
import overlayUI.KhoiPhucTaiKhoan;
import java.awt.*;
import java.awt.event.*;

public class DangNhap extends JFrame {

    public DangNhap() {
        setTitle("MiLONG Hotel Login");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ========== Left Panel: Hotel Image ==========
        BackgroundPanel leftPanel = new BackgroundPanel("img/TrangChu1.jpg");
        leftPanel.setPreferredSize(new Dimension(600, 700));
        add(leftPanel, BorderLayout.WEST);

        // ========== Right Panel ==========
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(40, 60, 80));
        rightPanel.setPreferredSize(new Dimension(400, 700));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 20));

        // Logo
        JLabel logo = new JLabel(new ImageIcon("img/logoKhachSan.png"));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(logo);

        // Title
        JLabel title = new JLabel("Welcome to MiLoNg Hotel");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(0, 102, 204));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        rightPanel.add(title);

        // Username Panel
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        usernameLabel.setForeground(Color.WHITE);

        JTextField username = new JTextField();
        styleInput(username, "");

        // Dùng LayeredPane giống password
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

        // Password Panel
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        passwordLabel.setForeground(Color.WHITE);

        JPasswordField password = new JPasswordField();
        styleInput(password, "");

        // Load & scale icon
        ImageIcon eyeOnIcon = new ImageIcon(new ImageIcon("img/Eye_on.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        ImageIcon eyeOffIcon = new ImageIcon(new ImageIcon("img/Eye_off.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        JLabel eyeIcon = new JLabel(eyeOffIcon);
        eyeIcon.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Lớp chồng
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(340, 40));
        layeredPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        password.setBounds(0, 0, 340, 40);
        eyeIcon.setBounds(310, 10, 20, 20); // điều chỉnh vị trí con mắt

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

        // Login Button
        JButton loginBtn = new JButton("Login");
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

        // Forget password
        JLabel forgetLabel = new JLabel("<html><a href='#'>Forget password?</a></html>");
        forgetLabel.setForeground(new Color(0, 102, 204));
        forgetLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        forgetLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(forgetLabel);

        add(rightPanel, BorderLayout.EAST);

        // ====== Logic hiện/ẩn mật khẩu ======
        final boolean[] isVisible = {false};
        eyeIcon.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (isVisible[0]) {
                    password.setEchoChar('\u2022');
                    eyeIcon.setIcon(eyeOffIcon);
                } else {
                    password.setEchoChar((char) 0);
                    eyeIcon.setIcon(eyeOnIcon);
                }
                isVisible[0] = !isVisible[0];
            }
        });

        // ====== Hover nút Login ======
        loginBtn.addMouseListener(new MouseAdapter() {
            Color originalColor = loginBtn.getBackground();

            @Override
            public void mouseEntered(MouseEvent evt) {
                loginBtn.setBackground(new Color(60, 60, 150));
            }

            @Override
            public void mouseExited(MouseEvent evt) {
                loginBtn.setBackground(originalColor);
            }
        });

        // ====== Sự kiện đăng nhập ======
        loginBtn.addActionListener(e -> {
            dispose();
            TrangChu.main(null);
        });

        // ====== Sự kiện Quên mật khẩu ======
        forgetLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                KhoiPhucTaiKhoan quenMatKhauUI = new KhoiPhucTaiKhoan();
                quenMatKhauUI.setVisible(true);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                forgetLabel.setText("<html><a href='#' style='color:#ffcc00;'>Forget password?</a></html>");
                forgetLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                forgetLabel.setText("<html><a href='#'>Forget password?</a></html>");
            }
        });
    }

    private void styleInput(JTextField field, String placeholder) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setPreferredSize(new Dimension(300, 40));
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        field.setBackground(new Color(230, 230, 230));
        field.setForeground(Color.GRAY);
        field.setText(placeholder);
        field.setMargin(new Insets(5, 10, 5, 10));
    }

    private class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            this.backgroundImage = new ImageIcon(imagePath).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DangNhap().setVisible(true));
    }
}
