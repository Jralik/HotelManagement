package overlayUI;

import entity.CaLam;
import entity.NhanVien;
import dao.DAO_CaLam;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MoCa extends JDialog {
    private JTextField txtTienQuy;
    private JButton btnXacNhan;
    private JButton btnMoCa;
    private JButton btnHuy;
    private boolean success = false;
    private NhanVien nhanVien;

    public MoCa(NhanVien nv) {
        this.nhanVien = nv;
        initGUI();
    }

    private void initGUI() {
    	try {
    	    ImageIcon icon = new ImageIcon("img/logoungdung.jpg");
    	    setIconImage(icon.getImage());
    	} catch (Exception e) {
    	    e.printStackTrace();
    	}

        setSize(450, 350); // Tăng kích thước để thoáng hơn
        setModal(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                xacNhanThoat();
            }
        });

        // Panel chính với viền bo góc
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100), 1, true), // Viền bo góc
                new EmptyBorder(15, 15, 15, 15)));
        mainPanel.setBackground(new Color(245, 245, 250)); // Nền xám nhạt

        // Header với gradient
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(70, 130, 180), 0, getHeight(), new Color(50, 100, 150));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(0, 60));
        JLabel lblTitle = new JLabel("MỞ CA LÀM VIỆC", SwingConstants.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.add(lblTitle, BorderLayout.CENTER);
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Body
        JPanel bodyPanel = new JPanel(new GridLayout(3, 1, 10, 15));
        bodyPanel.setBackground(new Color(245, 245, 250)); // Nền xám nhạt
        bodyPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Thông tin nhân viên
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setBackground(new Color(245, 245, 250));
        JLabel lblNhanVien = new JLabel("Nhân viên: " + nhanVien.getTenNhanVien());
        lblNhanVien.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblNhanVien.setForeground(new Color(50, 50, 50));
        JLabel lblMaNV = new JLabel("Mã NV: " + nhanVien.getMaNhanVien());
        lblMaNV.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblMaNV.setForeground(new Color(50, 50, 50));
        infoPanel.add(lblNhanVien);
        infoPanel.add(Box.createHorizontalStrut(20));
        infoPanel.add(lblMaNV);

        // Tiền quỹ
        JPanel tienQuyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tienQuyPanel.setBackground(new Color(245, 245, 250));
        JLabel lblTienQuy = new JLabel("Tiền quỹ ban đầu:");
        lblTienQuy.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTienQuy.setForeground(new Color(50, 50, 50));
        txtTienQuy = new JTextField(15);
        txtTienQuy.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtTienQuy.setToolTipText("Nhập số tiền (VND)");
        txtTienQuy.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(150, 150, 150), 1, true),
                new EmptyBorder(5, 5, 5, 5)));
        tienQuyPanel.add(lblTienQuy);
        tienQuyPanel.add(txtTienQuy);

        // Thời gian mở
        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        timePanel.setBackground(new Color(245, 245, 250));
        JLabel lblTime = new JLabel("Thời gian mở: " + LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy")));
        lblTime.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTime.setForeground(new Color(50, 50, 50));
        timePanel.add(lblTime);

        bodyPanel.add(infoPanel);
        bodyPanel.add(tienQuyPanel);
        bodyPanel.add(timePanel);

        // Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        footerPanel.setBackground(new Color(245, 245, 250));
        btnXacNhan = new JButton("Xác nhận");
        btnMoCa = new JButton("Mở Ca");
        btnHuy = new JButton("Hủy");
        btnMoCa.setEnabled(false);

        // Tùy chỉnh kiểu nút
        styleButton(btnXacNhan, new Color(70, 130, 180)); // Xanh dương
        styleButton(btnMoCa, new Color(100, 200, 150)); // Xanh lá
        styleButton(btnHuy, new Color(255, 100, 100)); // Đỏ

        btnXacNhan.addActionListener(this::xacNhanTienQuy);
        btnMoCa.addActionListener(this::thucHienMoCa);
        btnHuy.addActionListener(e -> xacNhanThoat());

        footerPanel.add(btnXacNhan);
        footerPanel.add(btnMoCa);
        footerPanel.add(btnHuy);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(bodyPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(50, 50, 50), 1, true),
                        new EmptyBorder(7, 14, 7, 14)));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
                button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
            }
        });
    }

    private void xacNhanTienQuy(ActionEvent e) {
        try {
            double tien = Double.parseDouble(txtTienQuy.getText().trim());
            if (tien < 0) throw new NumberFormatException();

            txtTienQuy.setEditable(false);
            btnXacNhan.setEnabled(false);
            btnMoCa.setEnabled(true);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập số tiền hợp lệ!",
                    "",
                    JOptionPane.ERROR_MESSAGE);
            txtTienQuy.requestFocus();
        }
    }

    private void thucHienMoCa(ActionEvent e) {
        try {
            DAO_CaLam dao = new DAO_CaLam();

            // Kiểm tra ca đang hoạt động
            if (dao.getCaLamDangHoatDong() != null) {
                throw new IllegalStateException("Đang có ca làm việc đang mở!");
            }

            // Tạo ca mới
            CaLam ca = new CaLam();
            ca.setMaCaLam(dao.generateMaCaLam());
            ca.setNhanVien(nhanVien);
            ca.setTrangThai(CaLam.DANG_HOAT_DONG);
            ca.setTienQuy(Double.parseDouble(txtTienQuy.getText().trim()));
            ca.setThoiGianMo(LocalDateTime.now());

            if (dao.themCaLam(ca)) {
                success = true;
                JOptionPane.showMessageDialog(this,
                        "Mở ca thành công!\nMã ca: " + ca.getMaCaLam(),
                        "",
                        JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi: " + ex.getMessage(),
                    "",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void xacNhanThoat() {
        UIManager.put("OptionPane.yesButtonText", "Có");
        UIManager.put("OptionPane.noButtonText", "Không");

        if (JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn hủy thao tác mở ca?",
                "",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    public boolean isSuccess() {
        return success;
    }
}