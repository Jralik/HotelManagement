package overlayUI;

import dao.DAO_CaLam;
import dao.DAO_Phong;
import entity.CaLam;
import entity.NhanVien;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import javax.imageio.ImageIO;

public class KetCa extends JDialog {
    private JTextField tienQuyField;
    private JButton xacNhanButton;
    private JButton ketCaButton;
    private JButton dongButton;
    private boolean success = false;
    private NhanVien nhanVien;
    private CaLam caLam;
    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");

    public KetCa(NhanVien nhanVien, CaLam caLam) {
        this.nhanVien = nhanVien;
        this.caLam = caLam;
        initializeUI();
    }

    private void initializeUI() {
    	try {
    	    ImageIcon icon = new ImageIcon("img/logoungdung.jpg");
    	    setIconImage(icon.getImage());
    	} catch (Exception e) {
    	    e.printStackTrace();
    	}

        setModal(true);
        setSize(500, 550); // Giảm chiều cao
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(createTopPanel(), BorderLayout.NORTH);

        // Gộp input panel + table panel
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(245, 245, 250)); // Nền xám nhạt
        centerPanel.add(createInputPanel(), BorderLayout.NORTH);
        centerPanel.add(createTableScrollPane(), BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel() {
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
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        topPanel.setPreferredSize(new Dimension(0, 150)); // Giảm chiều cao

        JLabel titleLabel = new JLabel("KẾT CA LÀM VIỆC");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel avatarLabel = createRoundAvatar("img/avatar.png", 60); // Giảm kích thước avatar

        JLabel infoLabel = new JLabel(nhanVien.getTenNhanVien() + " (" + nhanVien.getMaNhanVien() + ")");
        JLabel timeLabel = new JLabel(dtf.format(LocalDateTime.now()));

        infoLabel.setForeground(Color.WHITE);
        timeLabel.setForeground(Color.WHITE);
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        timeLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));

        topPanel.add(titleLabel);
        topPanel.add(Box.createVerticalStrut(8));
        topPanel.add(avatarLabel);
        topPanel.add(Box.createVerticalStrut(8));
        topPanel.add(infoLabel);
        topPanel.add(timeLabel);

        return topPanel;
    }

    private JLabel createRoundAvatar(String imagePath, int size) {
        try {
            BufferedImage original = ImageIO.read(new File(imagePath));
            BufferedImage rounded = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = rounded.createGraphics();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.fill(new Ellipse2D.Double(0, 0, size, size));
            g2.setComposite(AlphaComposite.SrcAtop);
            g2.drawImage(original.getScaledInstance(size, size, Image.SCALE_SMOOTH), 0, 0, null);
            g2.dispose();

            return new JLabel(new ImageIcon(rounded));
        } catch (IOException e) {
            return new JLabel(new ImageIcon());
        }
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(150, 150, 150), 1, true), 
                "Thông tin quỹ", 
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
                javax.swing.border.TitledBorder.DEFAULT_POSITION, 
                new Font("Segoe UI", Font.BOLD, 14)));
        panel.setBackground(new Color(245, 245, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel lblTienQuy = new JLabel("Tiền mặt tồn quỹ:");
        lblTienQuy.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblTienQuy.setForeground(new Color(50, 50, 50));
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblTienQuy, gbc);

        tienQuyField = new JTextField(15);
        tienQuyField.setText("");
        tienQuyField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tienQuyField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(150, 150, 150), 1, true),
                new EmptyBorder(5, 5, 5, 5)));
        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(tienQuyField, gbc);

        xacNhanButton = new JButton("Xác thực");
        styleButton(xacNhanButton, new Color(70, 130, 180), Color.WHITE, 14); // Xanh dương
        gbc.gridx = 2;
        gbc.gridy = 0;
        panel.add(xacNhanButton, gbc);

        xacNhanButton.addActionListener(e -> handleXacNhan());

        return panel;
    }

    private void handleXacNhan() {
        try {
            String input = tienQuyField.getText().replaceAll("[^\\d]", "");
            if (input.isEmpty()) throw new NumberFormatException();

            double tienQuy = Double.parseDouble(input);
            if (tienQuy <= 0) throw new NumberFormatException();

            tienQuyField.setText(String.format("%,.0f", tienQuy));
            tienQuyField.setEditable(false);
            xacNhanButton.setEnabled(false);
            ketCaButton.setEnabled(true);
            tienQuyField.setBackground(new Color(220, 255, 220)); // Xanh lá nhạt
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập số tiền hợp lệ! (VD: 1000000)",
                    "",
                    JOptionPane.ERROR_MESSAGE);
            tienQuyField.selectAll();
            tienQuyField.requestFocus();
        }
    }

    private JScrollPane createTableScrollPane() {
        String[] columns = {"TRẠNG THÁI PHÒNG", "SỐ LƯỢNG"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try {
            Map<String, Integer> stats = new DAO_Phong().thongKePhongTheoTrangThai();
            addTableRow(model, "Phòng trống", stats.getOrDefault("Đang hoạt động", 0));
            addTableRow(model, "Phòng đang sử dụng", stats.getOrDefault("Đang ở", 0));
            addTableRow(model, "Phòng đã đặt trước", stats.getOrDefault("Đã đặt", 0));
            addTableRow(model, "Phòng bảo trì", stats.getOrDefault("Bảo trì", 0));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi tải thống kê phòng: " + ex.getMessage(),
                    "",
                    JOptionPane.ERROR_MESSAGE);
        }

        JTable table = new JTable(model);
        table.setRowHeight(25); // Giảm chiều cao hàng
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(70, 130, 180));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(200, 200, 200));
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setBackground(new Color(245, 245, 250));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(150, 150, 150), 1, true),
                "Thống kê phòng",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 14)));
        return scrollPane;
    }

    private void addTableRow(DefaultTableModel model, String status, int count) {
        model.addRow(new Object[]{status, String.format("%,d phòng", count)});
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBackground(new Color(245, 245, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        ketCaButton = new JButton("KẾT CA");
        ketCaButton.setEnabled(false);
        styleButton(ketCaButton, new Color(100, 200, 150), Color.WHITE, 14); // Xanh lá

        dongButton = new JButton("ĐÓNG");
        styleButton(dongButton, new Color(255, 100, 100), Color.WHITE, 14); // Đỏ

        ketCaButton.addActionListener(e -> handleKetCa());
        dongButton.addActionListener(e -> dispose());

        panel.add(ketCaButton);
        panel.add(dongButton);
        return panel;
    }

    private void styleButton(JButton button, Color bgColor, Color fgColor, int fontSize) {
        button.setPreferredSize(new Dimension(120, 35)); // Giảm chiều cao nút
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, fontSize));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(50, 50, 50), 1, true),
                        new EmptyBorder(4, 14, 4, 14)));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
                button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
            }
        });
    }

    private void handleKetCa() {
        try {
            caLam.setTrangThai(CaLam.DA_KET_THUC);
            caLam.setTienQuy(Double.parseDouble(tienQuyField.getText().replaceAll(",", "")));
            caLam.setThoiGianKet(LocalDateTime.now());

            if (new DAO_CaLam().capNhatCaLam(caLam)) {
                success = true;
                showSuccessMessage();
                dispose();
            } else {
                throw new SQLException("Cập nhật CSDL thất bại");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi khi kết ca: " + ex.getMessage(),
                    "",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showSuccessMessage() {
        String message = String.format(
                "<html><center>Kết ca thành công!<br>"
                        + "<b>Mã ca:</b> %s<br>"
                        + "<b>Thời gian:</b> %s - %s<br>"
                        + "<b>Tổng quỹ:</b> %s VND</center></html>",
                caLam.getMaCaLam(),
                caLam.getThoiGianMo().format(dtf),
                LocalDateTime.now().format(dtf),
                String.format("%,.0f", caLam.getTienQuy())
        );

        JLabel label = new JLabel(message);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JOptionPane.showMessageDialog(this, label, "", JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean isSuccess() {
        return success;
    }
}