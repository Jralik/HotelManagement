package gui;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

public class TrangChu2 extends JPanel {
    private Image[] images;
    private int currentImageIndex = 0;
    private BackgroundPanel backgroundPanel;

    public TrangChu2() {
        setLayout(new BorderLayout());

        // Load các ảnh nền
        images = new Image[]{
        	new ImageIcon("img\\TrangChu1.jpg").getImage(),
            new ImageIcon("img\\TrangChu2.png").getImage()
            // Thêm nhiều ảnh hơn nếu muốn
        };

        
        

        // Panel chính với ảnh nền
        backgroundPanel = new BackgroundPanel(images[currentImageIndex]);
        backgroundPanel.setLayout(new BorderLayout());

        JLabel aboutUsText = new JLabel("About Us");
        aboutUsText.setFont(new Font("Serif", Font.BOLD, 36));
        aboutUsText.setForeground(Color.WHITE);
        aboutUsText.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 0));
        backgroundPanel.add(aboutUsText, BorderLayout.NORTH);

        add(backgroundPanel, BorderLayout.CENTER);

        // Timer để đổi ảnh mỗi 3s
        Timer timer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentImageIndex = (currentImageIndex + 1) % images.length;
                backgroundPanel.setBackgroundImage(images[currentImageIndex]);
                backgroundPanel.repaint();
            }
        });
        timer.start();
    }

    // Inner class để hiển thị ảnh nền
    class BackgroundPanel extends JPanel {
        private Image image;

        public BackgroundPanel(Image image) {
            this.image = image;
        }

        public void setBackgroundImage(Image image) {
            this.image = image;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (image != null) {
                g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }
}
