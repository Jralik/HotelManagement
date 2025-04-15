package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.SwingConstants;

import entity.Taikhoan;

public class TrangChu {
    public static void main(String[] args) {
    	
        JFrame frame = new JFrame("Hotel Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLayout(new BorderLayout());
        frame.setUndecorated(true);
        // Sidebar panel chiếm 20% chiều rộng màn hình
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int sidebarWidth = (int) (screenSize.width * 0.15);

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(sidebarWidth, 0)); 
        sidebar.setBackground(new Color(23, 32, 42));

        // Logo and Hotel Name Panel
        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new FlowLayout(FlowLayout.CENTER)); // Căn giữa ngang
        logoPanel.setBackground(new Color(23, 32, 42));
        logoPanel.setBorder(BorderFactory.createEmptyBorder(25, 0, 0, 0)); // padding

        // Logo ảnh
        // Tính chiều rộng 60% của sidebar
        int logoWidth = (int) (sidebarWidth * 0.5);
        int logoHeight = 100;

        // Tạo logo image
        ImageIcon logoIcon = new ImageIcon("img\\logoKhachSan.png");
        Image logoImage = logoIcon.getImage().getScaledInstance(logoWidth, logoHeight, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(logoImage));

        // Tên khách sạn bên phải logo
        JPanel hotelNamePanel = new JPanel();
        hotelNamePanel.setLayout(new BoxLayout(hotelNamePanel, BoxLayout.Y_AXIS));
        hotelNamePanel.setBackground(new Color(23, 32, 42));

        JLabel hotelName1 = new JLabel("HOTELL");
        hotelName1.setFont(new Font("Arial", Font.BOLD, 20));
        hotelName1.setForeground(Color.WHITE);

        JLabel hotelName2 = new JLabel("MiLoNg");
        hotelName2.setFont(new Font("Serif", Font.BOLD, 18));
        hotelName2.setForeground(new Color(145, 117, 6));
        //hotelName2.setForeground(Color.WHITE);

        hotelNamePanel.add(hotelName1);
        hotelNamePanel.add(hotelName2);

        // Thêm logo và tên vào panel ngang
        logoPanel.add(logoLabel);
        logoPanel.add(Box.createHorizontalStrut(0)); // khoảng cách giữa ảnh và chữ
        logoPanel.add(hotelNamePanel);

        // Thêm logoPanel vào sidebar
        sidebar.add(logoPanel);


        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        TrangChu2 trangChuContent = new TrangChu2();
        contentPanel.add(trangChuContent, BorderLayout.CENTER);

        // Sidebar buttons
        JPanel menu = new JPanel();
        menu.setLayout(new GridLayout(0, 1, 0, 5));
        menu.setBackground(new Color(40, 60, 80));

        String[] menuItems = {"Trang Chủ", "Mở ca - Kết ca", "Tìm kiếm", "Quản lý đặt phòng", "Quản lý khách hàng",
                "Quản lý lưu trú", "Quản lý phòng", "Quản lý nhân viên", "Quản lý dịch vụ", "Quản lí khuyến mãi", "Thống kê"};

        for (String item : menuItems) {
            JButton button = new JButton(item);
            button.setFont(new Font("Arial", Font.PLAIN, 16));
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            button.setBackground(new Color(40, 60, 80));
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            button.setFocusPainted(false);

            addHoverEffect(button);
            addMenuAction(button, item, contentPanel, menu); // <-- truyền menu ở đây

            menu.add(button);
        }

        sidebar.add(menu);

        // User Panel at bottom

        JPanel userPanel = new JPanel();
        userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.X_AXIS));
        userPanel.setBackground(new Color(23, 32, 42));

        // Icon người dùng
        ImageIcon userIcon = new ImageIcon("img\\anhdaidien.jpg");
        Image userImage = userIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel userIconLabel = new JLabel(new ImageIcon(userImage));

        // Label tên
        JLabel userLabel = new JLabel("<html>Quản Lí<br>D.XANH</html>");
        userLabel.setFont(new Font("Serif", Font.BOLD, 16));
        userLabel.setForeground(new Color(220, 20, 60));

        // Icon more (nằm lệch lên)
        ImageIcon moreIcon = new ImageIcon("img\\More.png");
        Image moreImage = moreIcon.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        JLabel moreIconLabel = new JLabel(new ImageIcon(moreImage));

        // Tạo panel dọc chứa moreIconLabel và đẩy nó lên trên
        Box moreBox = Box.createVerticalBox();
        moreBox.add(Box.createVerticalStrut(5)); // Đẩy lên bằng cách giảm strut
        moreBox.add(moreIconLabel);
        moreBox.add(Box.createVerticalGlue());

        // Thêm vào hàng ngang
        userPanel.add(Box.createHorizontalStrut(10));
        userPanel.add(userIconLabel);
        userPanel.add(Box.createHorizontalStrut(10));
        userPanel.add(userLabel);
        userPanel.add(Box.createHorizontalGlue());
        userPanel.add(moreBox);
        userPanel.add(Box.createHorizontalStrut(10));
        
        JPopupMenu userMenu = new JPopupMenu();
        JMenuItem menuThongTinNhanVien = new JMenuItem("Thông tin cá nhân");
        JMenuItem menuThongTinKhachSan = new JMenuItem("Thông tin khách sạn");
        JMenuItem menuTroGiup = new JMenuItem("Trợ giúp");
        JMenuItem menuDangXuat = new JMenuItem("Đăng xuất");

        userMenu.add(menuThongTinNhanVien);
        userMenu.add(menuThongTinKhachSan);
        userMenu.add(menuTroGiup);
        userMenu.addSeparator();
        userMenu.add(menuDangXuat);

        moreIconLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                userMenu.show(moreIconLabel, e.getX(), e.getY());
            }
        });
        moreIconLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addUserMenuActions(frame, menuThongTinNhanVien, menuThongTinKhachSan, menuTroGiup, menuDangXuat);
        sidebar.add(userPanel);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(contentPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // ============================== HÀM PHỤ ==============================

    private static JPanel createPanelForContent(String item) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(item, SwingConstants.CENTER);
        label.setFont(new Font("Times New Roman", Font.BOLD, 22));
        panel.add(label, BorderLayout.CENTER);
        panel.setBackground(new Color(23, 32, 42));
        label.setForeground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); // padding
        return panel;
    }

    private static void addHoverEffect(JButton button) {
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(100, 150, 255));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(40, 60, 80));
            }
        });
    }
    
    private static void addMenuAction(JButton button, String item, JPanel contentPanel, JPanel menuPanel) {
        button.addActionListener(e -> {
            // Đổi nội dung chính
            contentPanel.removeAll();
            if (item.equals("Trang Chủ")) {
                contentPanel.add(new TrangChu2(), BorderLayout.CENTER);
            } else if(item.equals("Mở ca - Kết ca")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
            	
                contentPanel.add(new MoCa_KetCa(), BorderLayout.CENTER);
            } else if(item.equals("Tìm kiếm")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                contentPanel.add(new TimKiem(), BorderLayout.CENTER);
            }  else if (item.equals("Quản lý đặt phòng")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                contentPanel.add(new QuanLyDatPhong(), BorderLayout.CENTER);
            } else if(item.equals("Quản lý khách hàng")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
            	contentPanel.add(new QuanLyKhachHang(), BorderLayout.CENTER);
            } else if(item.equals("Quản lý lưu trú")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
            	contentPanel.add(new QuanLyLuuTru(), BorderLayout.CENTER);
            } else if(item.equals("Quản lý phòng")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
            	contentPanel.add(new QuanLyPhong(), BorderLayout.CENTER);
            } else if(item.equals("Quản lý nhân viên")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
            	contentPanel.add(new QuanLyNhanVien(), BorderLayout.CENTER);
            } else if(item.equals("Quản lý dịch vụ")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
            	contentPanel.add(new QuanLyDichVu(), BorderLayout.CENTER);
            } else if(item.equals("Quản lí khuyến mãi")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
            	contentPanel.add(new QuanLyKhuyenMai(), BorderLayout.CENTER);
            } else if(item.equals("Thống kê")) {
            	contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
            	contentPanel.add(new ThongKe(), BorderLayout.CENTER);
            } 
            
            contentPanel.revalidate();
            contentPanel.repaint();

            // Reset màu tất cả các button trong menu
            for (Component comp : menuPanel.getComponents()) {
                if (comp instanceof JButton && comp != button) {
                    comp.setBackground(new Color(40, 60, 80)); // màu gốc
                }
            }
            
            // Đổi màu nút đang chọn
            button.setBackground(new Color(50, 100, 237)); // màu được chọn
        });
    }
    

    private static void addUserMenuActions(JFrame frame, JMenuItem menuThongTinNhanVien, JMenuItem menuThongTinKhachSan, JMenuItem menuTroGiup, JMenuItem menuDangXuat) {
    	menuThongTinNhanVien.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Thông tin cá nhân đang được cập nhật.");
        });
    	menuThongTinKhachSan.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Thông tin đang được cập nhật.");
        });

        menuTroGiup.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Chức năng đổi mật khẩu sẽ sớm có.");
        });

        menuDangXuat.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(frame, "Bạn có chắc chắn muốn đăng xuất?", "Đăng xuất", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                frame.dispose(); // Ẩn giao diện hiện tại
                new DangNhap().setVisible(true); // Hiển thị lại màn hình đăng nhập
            }
        });
    }
}
