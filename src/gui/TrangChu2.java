package gui;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.*;

import entity.NhanVien;
import overlayUI.DatPhong;

import java.util.ArrayList;
import java.util.List;

public class TrangChu2 extends JPanel {
    private List<Image> images;
    private List<String> roomDescriptions;
    private int currentImageIndex = 0;
    private BackgroundPanel backgroundPanel;
    private JLabel hotelNameLabel;
    private JTextArea roomDescriptionArea;
    private JPanel contentPanel;
    private Timer timer;
    private List<JLabel> indicatorDots = new ArrayList<>();
    private JButton bookButton;
    private JLabel leftArrow;
    private JLabel rightArrow;

    public TrangChu2(NhanVien eNhanVien) {
        setLayout(new BorderLayout());
        setOpaque(false);

        // Khởi tạo danh sách hình ảnh và mô tả tương ứng
        initializeImagesAndDescriptions();

        // Panel chính với ảnh nền
        backgroundPanel = new BackgroundPanel(images.get(currentImageIndex));
        backgroundPanel.setLayout(new BorderLayout());
        backgroundPanel.setLayout(new OverlayLayout(backgroundPanel));

        // Tạo panel nội dung
        contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(40, 60, 60, 60));

        // Tên khách sạn
        hotelNameLabel = new JLabel("KHÁCH SẠN MILONG");
        hotelNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        hotelNameLabel.setForeground(new Color(255, 255, 255, 220));
        hotelNameLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        hotelNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        hotelNameLabel.setBorder(BorderFactory.createCompoundBorder(
            new TextShadowBorder(5, Color.BLACK),
            new EmptyBorder(5, 5, 5, 5)));

        // Mô tả phòng
        roomDescriptionArea = new JTextArea();
        roomDescriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        roomDescriptionArea.setForeground(new Color(255, 255, 255, 220));
        roomDescriptionArea.setOpaque(false);
        roomDescriptionArea.setEditable(false);
        roomDescriptionArea.setLineWrap(true);
        roomDescriptionArea.setWrapStyleWord(true);
        roomDescriptionArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        roomDescriptionArea.setText(roomDescriptions.get(currentImageIndex));

        // Panel nội dung chính
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(hotelNameLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(roomDescriptionArea);
        centerPanel.add(Box.createVerticalGlue());

        contentPanel.add(centerPanel, BorderLayout.CENTER);

        // Nút đặt phòng
        bookButton = new JButton("ĐẶT PHÒNG NGAY");
        styleButton(bookButton);
        
        // Thêm sự kiện cho nút đặt phòng
        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onBookButtonClicked(eNhanVien);
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(bookButton);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Indicator cho ảnh
        JPanel indicatorPanel = createIndicatorPanel();
        contentPanel.add(indicatorPanel, BorderLayout.NORTH);

        // Tạo mũi tên điều hướng
        createNavigationArrows();

        backgroundPanel.add(contentPanel);
        backgroundPanel.add(createOverlayPanel());
        add(backgroundPanel, BorderLayout.CENTER);

        // Timer chuyển ảnh
        startImageSliderTimer();
    }
    
    private ImageIcon makeTransparentIcon(String imagePath, int width, int height) {
        try {
        	BufferedImage originalImage = ImageIO.read(getClass().getResource(imagePath));
            BufferedImage transparentImage = new BufferedImage(
                originalImage.getWidth(), 
                originalImage.getHeight(), 
                BufferedImage.TYPE_INT_ARGB
            );

            // Lặp qua từng pixel để loại bỏ nền trắng
            for (int y = 0; y < originalImage.getHeight(); y++) {
                for (int x = 0; x < originalImage.getWidth(); x++) {
                    int pixel = originalImage.getRGB(x, y);
                    Color color = new Color(pixel, true);

                    // Nếu pixel gần với màu trắng (hoặc màu nền bạn muốn loại bỏ), đặt thành trong suốt
                    if (color.getRed() > 240 && color.getGreen() > 240 && color.getBlue() > 240) {
                        transparentImage.setRGB(x, y, 0x00000000); // Màu trong suốt
                    } else {
                        transparentImage.setRGB(x, y, pixel);
                    }
                }
            }

            // Scale hình ảnh
            Image scaledImage = transparentImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void createNavigationArrows() {
        int arrowWidth = 40;
        int arrowHeight = 40;

        // Mũi tên trái (tự động trong suốt nếu file PNG có alpha channel)
        ImageIcon leftIcon = makeTransparentIcon("/img/chuyentrang.png", arrowWidth, arrowHeight);
        leftArrow = new JLabel(leftIcon);
        leftArrow.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        leftArrow.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	navigateToNextImage();
            }
        });

        // Mũi tên phải
        ImageIcon rightIcon = makeTransparentIcon("/img/chuyentrang1.png", arrowWidth, arrowHeight);
        rightArrow = new JLabel(rightIcon);
        rightArrow.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rightArrow.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	navigateToPreviousImage();
            }
        });

        // Panel chứa mũi tên (đã có sẵn nền trong suốt)
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(0, 1000, 0, 0));
        leftPanel.add(leftArrow, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 1000));
        rightPanel.add(rightArrow, BorderLayout.CENTER);

        backgroundPanel.add(leftPanel, BorderLayout.WEST);
        backgroundPanel.add(rightPanel, BorderLayout.EAST);
    }
    
    private void navigateToNextImage() {
        currentImageIndex = (currentImageIndex + 1) % images.size();
        updateImageAndDescription();
    }
    
    private void navigateToPreviousImage() {
        currentImageIndex = (currentImageIndex - 1 + images.size()) % images.size();
        updateImageAndDescription();
    }
    
    private void updateImageAndDescription() {
        backgroundPanel.setBackgroundImage(images.get(currentImageIndex));
        roomDescriptionArea.setText(roomDescriptions.get(currentImageIndex));
        updateIndicator();
        backgroundPanel.repaint();
        
        // Reset timer khi người dùng chuyển ảnh thủ công
        if (timer != null) {
            timer.restart();
        }
    }

    // Phương thức xử lý khi nhấn nút đặt phòng
    private void onBookButtonClicked(NhanVien eNhanVien) {
        // Dừng timer khi chuyển sang trang đặt phòng
        if (timer != null) {
            timer.stop();
        }
        
        // Lấy container cha (JPanel chứa TrangChu2)
        Container parentContainer = this.getParent();
        
        // Kiểm tra nếu parentContainer là JPanel và có layout là BorderLayout
        if (parentContainer instanceof JPanel) {
            JPanel contentPanel = (JPanel) parentContainer;
            
            // Xóa tất cả components hiện có
            contentPanel.removeAll();
            
            // Thêm panel QuanLyDatPhong vào center
            // Giả sử bạn có cách để lấy đối tượng NhanVien hiện tại
            // Ở đây tôi tạm thời truyền null, bạn cần thay bằng đối tượng NhanVien thực tế
            contentPanel.add(createPanelForContent("Quản Lý Đặt Phòng"), BorderLayout.NORTH);
            contentPanel.add(new QuanLyDatPhong(null), BorderLayout.CENTER);
            new DatPhong(eNhanVien);
            // Cập nhật giao diện
            contentPanel.revalidate();
            contentPanel.repaint();
        } else {
            // Trường hợp không tìm thấy contentPanel phù hợp
            JOptionPane.showMessageDialog(this, 
                "Không thể chuyển đến trang đặt phòng!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initializeImagesAndDescriptions() {
        images = new ArrayList<>();
        roomDescriptions = new ArrayList<>();

        try {
            // Load ảnh qua getResource để chạy đúng trong file .jar
            images.add(new ImageIcon(getClass().getResource("/img/TrangChu1.jpg")).getImage());
            roomDescriptions.add("HỆ THỐNG PHÒNG KHÁCH SẠN MILONG\n\n"
                    + "• 30 Phòng Tiêu Chuẩn\n"
                    + "• 18 Phòng Cao Cấp\n"
                    + "• 9 Phòng Hạng Sang\n"
                    + "• 3 Phòng Thượng Hạng\n\n"
                    + "Tất cả phòng đều được phục vụ 24/7 bởi đội ngũ nhân viên chuyên nghiệp.");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu2.png")).getImage());
            roomDescriptions.add("DỊCH VỤ THỂ THAO & GIẢI TRÍ\n\n"
                    + "• Hồ bơi ngoài trời\n"
                    + "• Phòng gym hiện đại\n"
                    + "• Sân tennis\n"
                    + "• Tour du lịch địa phương");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu3.jpg")).getImage());
            roomDescriptions.add("DỊCH VỤ KHÁCH SẠN MILONG\n\n"
                    + "• Nhà hàng phục vụ bữa sáng, trưa, chiều, tối\n"
                    + "• Spa & massage xông hơi thư giãn\n"
                    + "• Dịch vụ giặt ủi, chăm sóc thú cưng\n"
                    + "• Tổ chức tiệc, hội nghị chuyên nghiệp");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu4.jpg")).getImage());
            roomDescriptions.add("KHÔNG GIAN TIỆC & SỰ KIỆN\n\n"
                    + "Khách sạn MiLoNg cung cấp không gian tổ chức tiệc cưới, hội nghị với sức chứa lên đến 300 khách. Trang thiết bị hiện đại, dịch vụ chuyên nghiệp.");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu5.jpg")).getImage());
            roomDescriptions.add("KHÁCH SẠN MILONG - ĐẲNG CẤP QUỐC TẾ\n\n"
                    + "Phòng Thượng Hạng (100+ m²): Thiết kế xa hoa với phòng khách, bàn ăn, khu làm việc riêng. Tiện ích hiện đại gồm TV thông minh, hệ thống âm thanh vòm, bếp nhỏ và dịch vụ quản gia 24/7.");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu9.jpeg")).getImage());
            roomDescriptions.add("KHÁCH SẠN MILONG - SỰ LỰA CHỌN HOÀN HẢO\n\n"
                    + "Phòng Hạng Sang (35-50 m²): Thiết kế cao cấp với giường king-size, khu vực tiếp khách riêng, hệ thống âm thanh hiện đại. Phòng tắm sang trọng có bồn tắm, áo choàng và dép khách sạn.");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu6.jpg")).getImage());
            roomDescriptions.add("KHÁCH SẠN MILONG - TRẢI NGHIỆM ĐẲNG CẤP\n\n"
                    + "Phòng Cao Cấp (25-35 m²): Tiện nghi nâng cấp với giường chất lượng cao, TV lớn, mini-bar, ấm đun nước. Phòng tắm trang bị vòi sen hoặc bồn tắm cao cấp. Tầm nhìn đẹp ra thành phố.");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu7.jpg")).getImage());
            roomDescriptions.add("KHÁCH SẠN MILONG - 60 PHÒNG NGHỈ SANG TRỌNG\n\n"
                    + "Phòng Tiêu Chuẩn (15-25 m²): Thiết kế đơn giản với tiện nghi cơ bản gồm giường đơn/đôi, TV, tủ quần áo, bàn làm việc và phòng tắm riêng. Phù hợp cho kỳ nghỉ ngắn ngày tiết kiệm.");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu8.jpeg")).getImage());
            roomDescriptions.add("ĐỘI NGŨ NHÂN VIÊN CHUYÊN NGHIỆP\n\n"
                    + "Khách sạn được vận hành bởi đội ngũ quản lý tổng, quản lý nhân sự, quản lý buồng phòng, lễ tân, nhân viên phục vụ và bảo vệ được đào tạo bài bản.");

            images.add(new ImageIcon(getClass().getResource("/img/TrangChu10.jpeg")).getImage());
            roomDescriptions.add("TIỆN ÍCH ĐẶC BIỆT\n\n"
                    + "• Đón tiếp tại sân bay\n"
                    + "• Dịch vụ xe limousine\n"
                    + "• Hướng dẫn viên du lịch\n"
                    + "• Phòng họp công nghệ cao");

        } catch (Exception e) {
            System.err.println("Lỗi khi tải ảnh: " + e.getMessage());
        }
    }


    private void styleButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(218, 165, 32)); // Màu vàng gold
        button.setFocusPainted(false);
        button.setBorder(new RoundBorder(20, new Color(218, 165, 32)));
        button.setPreferredSize(new Dimension(250, 50));
        button.setMinimumSize(new Dimension(250, 50));
        button.setMaximumSize(new Dimension(250, 50));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(184, 134, 11)); // Màu vàng đậm hơn khi hover
                button.setBorder(new RoundBorder(20, new Color(184, 134, 11)));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(218, 165, 32));
                button.setBorder(new RoundBorder(20, new Color(218, 165, 32)));
            }
        });
    }

    private JPanel createIndicatorPanel() {
        JPanel indicatorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        indicatorPanel.setOpaque(false);
        
        for (int i = 0; i < images.size(); i++) {
            JLabel dot = new JLabel();
            dot.setPreferredSize(new Dimension(12, 12));
            dot.setOpaque(true);
            dot.setBackground(i == 0 ? new Color(218, 165, 32) : new Color(255, 255, 255, 100));
            dot.setBorder(new RoundBorder(6, dot.getBackground()));
            indicatorDots.add(dot);
            indicatorPanel.add(dot);
        }
        return indicatorPanel;
    }

    private JPanel createOverlayPanel() {
        JPanel overlay = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                int w = getWidth();
                int h = getHeight();
                
                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(0, 0, 0, 180), 
                    0, h, new Color(0, 0, 0, 80));
                
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
                g2d.dispose();
            }
        };
        overlay.setOpaque(false);
        return overlay;
    }

    private void startImageSliderTimer() {
        timer = new Timer(5000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentImageIndex = (currentImageIndex + 1) % images.size();
                backgroundPanel.setBackgroundImage(images.get(currentImageIndex));
                roomDescriptionArea.setText(roomDescriptions.get(currentImageIndex));
                updateIndicator();
                backgroundPanel.repaint();
            }
        });
        timer.start();
    }

    private void updateIndicator() {
        for (int i = 0; i < indicatorDots.size(); i++) {
            Color color = i == currentImageIndex ? new Color(218, 165, 32) : new Color(255, 255, 255, 100);
            indicatorDots.get(i).setBackground(color);
            indicatorDots.get(i).setBorder(new RoundBorder(6, color));
        }
    }

    class BackgroundPanel extends JPanel {
        private Image image;

        public BackgroundPanel(Image image) {
            this.image = image;
            setOpaque(false);
        }

        public void setBackgroundImage(Image image) {
            this.image = image;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (image != null) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.drawImage(image, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    class RoundBorder implements Border {
        private int radius;
        private Color color;

        public RoundBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(color);
            g2d.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2d.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius + 1, this.radius + 1, this.radius + 1, this.radius + 1);
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }

    class TextShadowBorder extends AbstractBorder {
        private int shadowSize;
        private Color shadowColor;

        public TextShadowBorder(int shadowSize, Color shadowColor) {
            this.shadowSize = shadowSize;
            this.shadowColor = shadowColor;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            JLabel label = (JLabel) c;
            String text = label.getText();
            Font font = label.getFont();
            
            g2.setFont(font);
            g2.setColor(shadowColor);
            for (int i = 1; i <= shadowSize; i++) {
                g2.drawString(text, x + i, y + i);
            }
            
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(shadowSize, shadowSize, shadowSize, shadowSize);
        }
    }
    private JPanel createPanelForContent(String item) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(item, SwingConstants.CENTER);
        label.setFont(new Font("Times New Roman", Font.BOLD, 22));
        panel.add(label, BorderLayout.CENTER);
        panel.setBackground(new Color(23, 32, 42));
        label.setForeground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        return panel;
    }
}