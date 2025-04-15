package custom;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class CustomSearchBar extends JPanel {
    private JTextField txtSearch;
    private CircularButton btnSearch;
    private CircularButton btnMenu;
    private int borderRadius = 40;
    private Color backgroundColor = Color.WHITE;
    private Color borderColor = new Color(0, 0, 0, 0);
    private int borderThickness = 1;
    private int buttonSize = 40;
    private int textPadding = 5;

    public CustomSearchBar() {
        setLayout(new BorderLayout(5, 5));
        setOpaque(false);
        setBackground(backgroundColor);

        // ===== MENU BUTTON =====
        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        menuPanel.setOpaque(false);

        btnMenu = new CircularButton(loadImage("img/menuicon.jpg"));
        btnMenu.setPreferredSize(new Dimension(buttonSize, buttonSize));
        menuPanel.add(btnMenu);
        add(menuPanel, BorderLayout.WEST);

        // ===== SEARCH TEXT FIELD =====
        txtSearch = new JTextField();
        txtSearch.setToolTipText("Hinted search text");
        txtSearch.setBorder(new EmptyBorder(textPadding, textPadding, textPadding, textPadding));
        txtSearch.setBackground(backgroundColor);
        add(txtSearch, BorderLayout.CENTER);

        // ===== SEARCH BUTTON =====
        JPanel searchButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        searchButtonPanel.setOpaque(false);
        searchButtonPanel.setBorder(new EmptyBorder(0, 0, 0, 10)); // Padding right

        btnSearch = new CircularButton(loadImage("img/nuTtimkiem.png"));
        btnSearch.setPreferredSize(new Dimension(buttonSize, buttonSize));
        searchButtonPanel.add(btnSearch);
        add(searchButtonPanel, BorderLayout.EAST);
    }

    // ===== Load ảnh từ file ngoài (dùng được cả khi đóng JAR nếu sửa đường dẫn tương ứng) =====
    private Image loadImage(String path) {
        try {
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            System.err.println("Không thể load ảnh từ: " + path);
            return null;
        }
    }

    // ===== Getters =====
    public JTextField getTxtSearch() {
        return txtSearch;
    }

    public JButton getBtnSearch() {
        return btnSearch;
    }

    public JButton getBtnMenu() {
        return btnMenu;
    }

    // ===== Setters =====
    public void setBorderRadius(int borderRadius) {
        this.borderRadius = borderRadius;
        repaint();
    }

    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        setBackground(backgroundColor);
        txtSearch.setBackground(backgroundColor);
        repaint();
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }

    public void setBorderThickness(int borderThickness) {
        this.borderThickness = borderThickness;
        repaint();
    }

    public void setButtonSize(int buttonSize) {
        this.buttonSize = buttonSize;
        Dimension d = new Dimension(buttonSize, buttonSize);
        btnMenu.setPreferredSize(d);
        btnSearch.setPreferredSize(d);
        revalidate();
        repaint();
    }

    public void setTextPadding(int textPadding) {
        this.textPadding = textPadding;
        txtSearch.setBorder(new EmptyBorder(textPadding, textPadding, textPadding, textPadding));
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(borderThickness));

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), borderRadius, borderRadius);

        g2.setColor(borderColor);
        g2.drawRoundRect(0, 0, getWidth() - borderThickness, getHeight() - borderThickness, borderRadius, borderRadius);

        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    public boolean isOpaque() {
        return false;
    }
}

// ===== BUTTON HÌNH TRÒN KHÔNG VIỀN =====
class CircularButton extends JButton {
    private Image image;

    public CircularButton(Image image) {
        this.image = image;
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
    }

    private Image makeRoundedImage(Image img, int width, int height) {
        int size = Math.min(width, height);
        BufferedImage masked = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);

        Graphics2D g2 = masked.createGraphics();
        g2.setClip(new Ellipse2D.Float(0, 0, size, size));
        g2.drawImage(img, 0, 0, size, size, null);
        g2.dispose();

        return masked;
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (image != null) {
            Image rounded = makeRoundedImage(image, getWidth(), getHeight());
            g.drawImage(rounded, 0, 0, getWidth(), getHeight(), this);
        }
    }
}