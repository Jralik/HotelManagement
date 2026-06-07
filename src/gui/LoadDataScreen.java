package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;

public class LoadDataScreen extends JFrame {
    private JProgressBar progressBar;
    private JLabel imageLabel;
    private Timer timer;
    private int progress = 0;

    class ArrowProgressBar extends JProgressBar {
        public ArrowProgressBar() {
            super(0, 100);
            setStringPainted(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int arc = height / 2;

            // Nền trong suốt
            g2.setColor(new Color(255, 255, 255, 50));
            g2.fillRoundRect(0, 0, width, height, arc, arc);

            double progressRatio = getPercentComplete();
            int filledWidth = (int) (width * progressRatio);

            // Màu chính cho thanh tiến trình
            Color baseColor = new Color(0, 102, 204);
            GradientPaint gradient = new GradientPaint(
                0, 0, baseColor.brighter(),
                filledWidth, height, baseColor.darker()
            );

            // Vẽ hình mũi tên
            Path2D path = new Path2D.Double();
            path.moveTo(0, 0);
            path.lineTo(filledWidth - height / 2, 0);
            path.lineTo(filledWidth, height / 2);
            path.lineTo(filledWidth - height / 2, height);
            path.lineTo(0, height);
            path.closePath();

            g2.setPaint(gradient);
            g2.fill(path);

            // Viền thanh tiến trình
            g2.setColor(new Color(255, 255, 255, 120));
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(path);

            // Hiển thị phần trăm đơn giản
            FontMetrics fm = g2.getFontMetrics();
            String text = String.format("%d%%", getValue());
            int textWidth = fm.stringWidth(text);
            int x = (width - textWidth) / 2;
            int y = ((height - fm.getHeight()) / 2) + fm.getAscent();

            g2.setFont(getFont().deriveFont(Font.BOLD));

            // Thay đổi màu chữ dựa trên giá trị tiến trình
            if (getValue() < 50) {
                g2.setColor(Color.BLACK);
            } else {
                g2.setColor(Color.WHITE);
            }

            g2.drawString(text, x, y);

            g2.dispose();
        }
    }

    public LoadDataScreen() {
        setTitle("Loading Screen");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        setLayout(new BorderLayout());

        // Cập nhật icon cho JFrame
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/img/logoungdung.jpg"));
            setIconImage(icon.getImage());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Panel chính với màu nền cố định
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(40, 60, 80));
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 80), 2));

        // Panel hình ảnh
        JPanel imagePanel = new JPanel(new GridBagLayout());
        imagePanel.setOpaque(false);

        try {
            ImageIcon originalIcon = new ImageIcon(getClass().getResource("/img/logoKhachSan.png"));
            Image scaledImage = originalIcon.getImage().getScaledInstance(300, 150, Image.SCALE_SMOOTH);
            imageLabel = new JLabel(new ImageIcon(scaledImage));
        } catch (Exception e) {
            imageLabel = new JLabel("HỆ THỐNG QUẢN LÝ KHÁCH SẠN");
            imageLabel.setFont(new Font("Arial", Font.BOLD, 18));
            imageLabel.setForeground(Color.WHITE);
        }
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imagePanel.add(imageLabel);

        // Panel thanh tiến trình
        JPanel progressPanel = new JPanel();
        progressPanel.setLayout(new BoxLayout(progressPanel, BoxLayout.Y_AXIS));
        progressPanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 20, 30));
        progressPanel.setOpaque(false);

        progressBar = new ArrowProgressBar();
        progressBar.setPreferredSize(new Dimension(350, 25));
        progressBar.setMaximumSize(new Dimension(350, 25));
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        progressBar.setBackground(new Color(255, 255, 255, 50));
        progressBar.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 80), 1));

        progressPanel.add(Box.createVerticalStrut(10));
        progressPanel.add(progressBar);

        mainPanel.add(imagePanel, BorderLayout.CENTER);
        mainPanel.add(progressPanel, BorderLayout.SOUTH);
        add(mainPanel);

        // Timer cập nhật tiến trình
        timer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                progress = Math.min(progress + 1, 100);
                progressBar.setValue(progress);

                if (progress >= 100) {
                    timer.stop();
                    dispose();
                    SwingUtilities.invokeLater(() -> new DangNhap().setVisible(true));
                }
            }
        });
    }

    public void startLoading() {
        timer.start();
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoadDataScreen().startLoading());
    }
}
