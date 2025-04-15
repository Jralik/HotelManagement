package overlayUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class KetCa {
    public static void main(String[] args) {
        // Tạo JFrame chính
        JFrame frame = new JFrame("Kết Ca");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setResizable(false); // Không cho phép mở rộng màn hình
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Panel phía trên chứa tiêu đề, hình đại diện và thông tin nhân viên
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(new Color(200, 200, 220)); // Màu nền giống hình
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tiêu đề
        JLabel titleLabel = new JLabel("Kết Ca", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE); // Màu chữ trắng
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        topPanel.add(titleLabel);

        // Hình đại diện (hình tròn)
        try {
            BufferedImage avatarImage = ImageIO.read(new File("img\\anhdaidien.jpg"));
            int size = 80;
            BufferedImage circularImage = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = circularImage.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Ellipse2D.Double shape = new Ellipse2D.Double(0, 0, size, size);
            g2.setClip(shape);
            g2.drawImage(avatarImage, 0, 0, size, size, null);
            g2.dispose();

            JLabel avatarLabel = new JLabel(new ImageIcon(circularImage));
            avatarLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            topPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Khoảng cách giữa tiêu đề và ảnh
            topPanel.add(avatarLabel);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Thông tin nhân viên
        JLabel positionLabel = new JLabel("Chức vụ: Nhân Viên");
        positionLabel.setForeground(Color.WHITE); // Màu chữ trắng
        JLabel nameLabel = new JLabel("Tên Nhân Viên: Em D.xanh");
        nameLabel.setForeground(Color.WHITE); // Màu chữ trắng
        JLabel timeLabel = new JLabel("Thời Gian: 12h00 1/1/2025");
        timeLabel.setForeground(Color.WHITE); // Màu chữ trắng

        positionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        topPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Khoảng cách giữa ảnh và thông tin
        topPanel.add(positionLabel);
        topPanel.add(nameLabel);
        topPanel.add(timeLabel);

        // Panel chứa ô nhập liệu và nút xác nhận
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(new Color(200, 200, 220)); // Màu nền giống hình
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel valueLabel = new JLabel("Tiền Tại Quầy:");
        valueLabel.setForeground(Color.BLACK); // Màu chữ trắng
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(valueLabel, gbc);

        JTextField valueField = new JTextField(15);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        inputPanel.add(valueField, gbc);

        JButton confirmButton = new JButton("Xác nhận");
        confirmButton.setBackground(new Color(100, 50, 150)); // Màu tím của nút
        confirmButton.setForeground(Color.WHITE); // Màu chữ trắng
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(confirmButton, gbc);

        topPanel.add(inputPanel);

        // Bảng hiển thị thông tin phòng
        String[] columnNames = {"Loại", "Số lượng"};
        Object[][] data = {
                {"Phòng Trống", "1"},
                {"Phòng đang dùng", "1"},
                {"Phòng đang đặt", "1"},
                {"Phòng lỗi", "1"},
                {"Doanh Thu", "10000000"}
        };

        DefaultTableModel tableModel = new DefaultTableModel(data, columnNames);

        JTable table = new JTable(tableModel);

        table.getTableHeader().setBackground(Color.DARK_GRAY); // Màu nền tiêu đề bảng
        table.getTableHeader().setForeground(Color.WHITE);     // Màu chữ tiêu đề bảng
        table.setBackground(Color.BLACK);                     // Màu nền bảng
        table.setForeground(Color.WHITE);                     // Màu chữ bảng

        JScrollPane tableScrollPane = new JScrollPane(table);

        // Panel chứa các nút "Kết Ca" và "Đóng"
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 100, 5)); // Khoảng cách giữa các nút

        JButton openButton = new JButton("Kết Ca");
        openButton.setBackground(Color.GREEN); // Nút màu xanh lá cây
        Dimension buttonSize = new Dimension(120, 30); // Kích thước nút
        openButton.setPreferredSize(buttonSize);

        JButton closeButton = new JButton("Đóng");
        closeButton.setBackground(Color.RED); // Nút màu đỏ
        closeButton.setPreferredSize(buttonSize);

        buttonPanel.add(openButton);
        buttonPanel.add(closeButton);

        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Thêm một đường viền màu đỏ phía trên buttonPanel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.setBorder(BorderFactory.createMatteBorder(2, 0, 0, 0, Color.RED));

        // Thêm các thành phần vào JFrame
        frame.add(topPanel, BorderLayout.NORTH);

        frame.add(tableScrollPane, BorderLayout.CENTER);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Hiển thị giao diện
        frame.setVisible(true);
    }
}
