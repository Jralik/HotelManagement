package gui;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.sql.SQLException;

import javax.imageio.ImageIO;
import javax.swing.*;
import entity.NhanVien;

public class TrangChu {
    private String[] menuItems;
    private JButton currentSelectedButton = null;
    private NhanVien eNhanVien;
    private JPanel contentPanel;
    private JFrame frame;
    private JPanel menu;

    public TrangChu(NhanVien eNhanVien) {
        this.eNhanVien = eNhanVien;
        initializeUI();
    }

    private void initializeUI() {
        frame = new JFrame("Hotel Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLayout(new BorderLayout());
        frame.setUndecorated(true);
        
        // Content Panel
        contentPanel = new JPanel(new BorderLayout());
        TrangChu2 trangChu2 = new TrangChu2(eNhanVien);
        contentPanel.add(trangChu2, BorderLayout.CENTER);

        // Sidebar
        JPanel sidebar = createSidebar();
        frame.add(sidebar, BorderLayout.WEST);
        frame.add(contentPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private JPanel createSidebar() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int sidebarWidth = (int) (screenSize.width * 0.17);

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(sidebarWidth, 0));
        sidebar.setBackground(new Color(23, 32, 42));

        // Logo Panel
        sidebar.add(createLogoPanel(sidebarWidth));

        // Menu
        menu = new JPanel(new GridLayout(11, 1, 0, 5));
        menu.setBackground(new Color(40, 60, 80));

        if (eNhanVien.getLoaiNhanVien().equals("LT")) {
            menuItems = new String[]{"Trang Chủ", "Mở ca - Kết ca", "Tìm kiếm", "Quản lý đặt phòng",
                    "Quản lý khách hàng", "Quản lý lưu trú"};
        } else {
            menuItems = new String[]{"Trang Chủ", "Mở ca - Kết ca", "Tìm kiếm", "Quản lý đặt phòng",
                    "Quản lý khách hàng", "Quản lý lưu trú", "Quản lý phòng", "Quản lý nhân viên", 
                    "Quản lý dịch vụ", "Quản lí khuyến mãi", "Thống kê"};
        }

        createMenuButtons();
        sidebar.add(menu);

        // User Panel
        sidebar.add(createUserPanel());

        return sidebar;
    }

    private JPanel createLogoPanel(int sidebarWidth) {
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoPanel.setBackground(new Color(23, 32, 42));
        logoPanel.setBorder(BorderFactory.createEmptyBorder(13, 0, 0, 0));
        logoPanel.setPreferredSize(new Dimension(Integer.MAX_VALUE, 140));

        int logoWidth = (int) (sidebarWidth * 0.5);
        int logoHeight = 100;

        ImageIcon logoIcon = new ImageIcon("img/logoKhachSan.png");
        Image logoImage = logoIcon.getImage().getScaledInstance(logoWidth, logoHeight, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(logoImage));

        JPanel hotelNamePanel = new JPanel();
        hotelNamePanel.setLayout(new BoxLayout(hotelNamePanel, BoxLayout.Y_AXIS));
        hotelNamePanel.setBackground(new Color(23, 32, 42));

        JLabel hotelName1 = new JLabel("HOTEL");
        hotelName1.setFont(new Font("Arial", Font.BOLD, 22));
        hotelName1.setForeground(Color.WHITE);

        JLabel hotelName2 = new JLabel("MiLoNg");
        hotelName2.setFont(new Font("Serif", Font.BOLD, 20));
        hotelName2.setForeground(new Color(145, 117, 6));

        hotelNamePanel.add(hotelName1);
        hotelNamePanel.add(hotelName2);

        logoPanel.add(logoLabel);
        logoPanel.add(Box.createHorizontalStrut(0));
        logoPanel.add(hotelNamePanel);
        logoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        return logoPanel;
    }

    private void createMenuButtons() {
        for (String item : menuItems) {
            JButton button = new JButton(item);
            styleMenuButton(button);
            addHoverEffect(button);
            addMenuAction(button, item, eNhanVien);

            menu.add(button);
            
            // Highlight "Trang Chủ" by default with animation
            if (item.equals("Trang Chủ")) {
                animateButtonSelection(button);
                currentSelectedButton = button;
            }
        }
    }

    private void styleMenuButton(JButton button) {
        button.setFont(new Font("Arial", Font.PLAIN, 17));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBackground(new Color(40, 60, 80));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        button.setFocusPainted(false);
        button.setIcon(getMenuIcon(button.getText()));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setIconTextGap(10);
    }

    private JPanel createUserPanel() {
        JPanel userPanel = new JPanel();
        userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.X_AXIS));
        userPanel.setBackground(new Color(23, 32, 42));
        userPanel.setPreferredSize(new Dimension(Integer.MAX_VALUE, 100));

        ImageIcon userIcon = new ImageIcon("img/anhdaidien.jpg");
        Image userImage = userIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel userIconLabel = new JLabel(new ImageIcon(userImage));

        String chucVu = eNhanVien.getMaNhanVien().contains("QL") ? "Quản lý" : "Lễ tân";
        String tenNhanVien = eNhanVien.getTenNhanVien();
        JLabel userLabel = new JLabel("<html>" + chucVu + "<br>" + tenNhanVien + "</html>");
        userLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        userLabel.setForeground(new Color(220, 20, 60));

        ImageIcon moreIcon = new ImageIcon("img/More.png");
        Image moreImage = moreIcon.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        JLabel moreIconLabel = new JLabel(new ImageIcon(moreImage));

        Box moreBox = Box.createVerticalBox();
        moreBox.add(Box.createVerticalStrut(5));
        moreBox.add(moreIconLabel);
        moreBox.add(Box.createVerticalGlue());

        userPanel.add(Box.createHorizontalStrut(10));
        userPanel.add(userIconLabel);
        userPanel.add(Box.createHorizontalStrut(10));
        userPanel.add(userLabel);
        userPanel.add(Box.createHorizontalGlue());
        moreBox.add(Box.createHorizontalStrut(10));

        JPopupMenu userMenu = createUserPopupMenu();
        moreIconLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                userMenu.show(moreIconLabel, e.getX(), e.getY());
            }
        });
        moreIconLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        userPanel.add(moreBox);
        return userPanel;
    }

    private JPopupMenu createUserPopupMenu() {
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

        addUserMenuActions(menuThongTinNhanVien, menuThongTinKhachSan, menuTroGiup, menuDangXuat);
        return userMenu;
    }

    private void addUserMenuActions(JMenuItem menuThongTinNhanVien, JMenuItem menuThongTinKhachSan, 
                                   JMenuItem menuTroGiup, JMenuItem menuDangXuat) {
        menuThongTinNhanVien.addActionListener(e -> showEmployeeInfo());
        menuThongTinKhachSan.addActionListener(e -> showHotelInfo());
        menuTroGiup.addActionListener(e -> showHelpInfo());
        menuDangXuat.addActionListener(e -> logout());
    }

    private void showEmployeeInfo() {
        JPanel infoPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        infoPanel.add(new JLabel("Mã nhân viên:"));
        infoPanel.add(new JLabel(eNhanVien.getMaNhanVien()));
        
        infoPanel.add(new JLabel("Tên nhân viên:"));
        infoPanel.add(new JLabel(eNhanVien.getTenNhanVien()));
        
        infoPanel.add(new JLabel("Loại nhân viên:"));
        infoPanel.add(new JLabel(eNhanVien.getLoaiNhanVien()));
        
        infoPanel.add(new JLabel("Ngày vào làm:"));
        infoPanel.add(new JLabel(eNhanVien.getNgayVaoLam().toString()));
        
        infoPanel.add(new JLabel("Số điện thoại:"));
        infoPanel.add(new JLabel(eNhanVien.getsDT()));
        
        infoPanel.add(new JLabel("Email:"));
        infoPanel.add(new JLabel(eNhanVien.getEmail()));
        
        infoPanel.add(new JLabel("Trạng thái:"));
        infoPanel.add(new JLabel(eNhanVien.getTrangThai()));
        
        JOptionPane.showMessageDialog(frame, infoPanel, "", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showHotelInfo() {
        Object[] options = {"Có", "Không"};
        int response = JOptionPane.showOptionDialog(
                frame,
                "Bạn có muốn mở trang giới thiệu khách sạn không?",
                "Mở trang web",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (response == JOptionPane.YES_OPTION) {
            try {
                Desktop.getDesktop().browse(new URI("http://nguyenvannguyen.x10.mx/index.html"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    private void showHelpInfo() {
        Object[] options = {"Có", "Không"};
        int response = JOptionPane.showOptionDialog(
                frame,
                "Bạn có muốn mở trang web trợ giúp không?",
                "Trợ giúp",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (response == JOptionPane.YES_OPTION) {
            try {
                Desktop.getDesktop().browse(new URI("http://nguyenvannguyen.x10.mx/TroGiup.html"));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame,
                        "Không thể mở trình duyệt. Vui lòng truy cập thủ công:\nhttp://nguyenvannguyen.x10.mx/TroGiup.html",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }



    private void logout() {
        Object[] options = {"Có", "Không"};
        int confirm = JOptionPane.showOptionDialog(frame, 
                "Bạn có chắc chắn muốn đăng xuất?", 
                "",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
        
        if (confirm == JOptionPane.YES_OPTION) {
            frame.dispose();
            new DangNhap().setVisible(true);
        }
    }

    private ImageIcon getMenuIcon(String menuItem) {
        String iconPath = switch (menuItem) {
            case "Trang Chủ" -> "img/home.jpeg";
            case "Mở ca - Kết ca" -> "img/shift.jpeg";
            case "Tìm kiếm" -> "img/search.jpeg";
            case "Quản lý đặt phòng" -> "img/booking.jpeg";
            case "Quản lý khách hàng" -> "img/customer.jpeg";
            case "Quản lý lưu trú" -> "img/stay.jpeg";
            case "Quản lý phòng" -> "img/room.jpeg";
            case "Quản lý nhân viên" -> "img/staff.jpeg";
            case "Quản lý dịch vụ" -> "img/service.jpeg";
            case "Quản lí khuyến mãi" -> "img/promotion.jpeg";
            case "Thống kê" -> "img/statistic.jpeg";
            default -> "img/default.jpeg";
        };

        try {
            BufferedImage original = ImageIO.read(new File(iconPath));
            BufferedImage processed = new BufferedImage(
                    original.getWidth(), original.getHeight(), BufferedImage.TYPE_INT_ARGB);

            for (int y = 0; y < original.getHeight(); y++) {
                for (int x = 0; x < original.getWidth(); x++) {
                    int rgba = original.getRGB(x, y);
                    Color color = new Color(rgba, true);
                    if (color.getRed() > 240 && color.getGreen() > 240 && color.getBlue() > 240) {
                        processed.setRGB(x, y, 0x00FFFFFF);
                    } else {
                        processed.setRGB(x, y, rgba);
                    }
                }
            }

            Image scaled = processed.getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void addHoverEffect(JButton button) {
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button != currentSelectedButton) {
                    button.setBackground(new Color(100, 150, 255));
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (button != currentSelectedButton) {
                    button.setBackground(new Color(40, 60, 80));
                }
            }
        });
    }

    private void addMenuAction(JButton button, String item, NhanVien eNhanVien) {
        button.addActionListener(e -> {
            contentPanel.removeAll();
            
            switch (item) {
                case "Trang Chủ":
                    contentPanel.add(new TrangChu2(eNhanVien), BorderLayout.CENTER);
                    break;
                case "Mở ca - Kết ca":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new MoCa_KetCa(eNhanVien), BorderLayout.CENTER);
                    break;
                case "Tìm kiếm":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new TimKiem(), BorderLayout.CENTER);
                    break;
                case "Quản lý đặt phòng":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new QuanLyDatPhong(eNhanVien), BorderLayout.CENTER);
                    break;
                case "Quản lý khách hàng":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new QuanLyKhachHang(), BorderLayout.CENTER);
                    break;
                case "Quản lý lưu trú":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new QuanLyLuuTru(eNhanVien), BorderLayout.CENTER);
                    break;
                case "Quản lý phòng":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new QuanLyPhong(), BorderLayout.CENTER);
                    break;
                case "Quản lý nhân viên":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new QuanLyNhanVien(), BorderLayout.CENTER);
                    break;
                case "Quản lý dịch vụ":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new QuanLyDichVu(), BorderLayout.CENTER);
                    break;
                case "Quản lí khuyến mãi":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
				try {
					contentPanel.add(new QuanLyKhuyenMai(), BorderLayout.CENTER);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
                    break;
                case "Thống kê":
                    contentPanel.add(createPanelForContent(item), BorderLayout.NORTH);
                    contentPanel.add(new ThongKe(), BorderLayout.CENTER);
                    break;
            }

            contentPanel.revalidate();
            contentPanel.repaint();

            if (currentSelectedButton != null) {
                animateButtonDeselection(currentSelectedButton);
            }
            animateButtonSelection(button);
            currentSelectedButton = button;
        });
    }

    private JPanel createPanelForContent(String item) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(item, SwingConstants.CENTER);
        label.setFont(new Font("Times New Roman", Font.BOLD, 22));
        panel.add(label, BorderLayout.CENTER);
        panel.setBackground(new Color(63, 72, 140));
        label.setForeground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        return panel;
    }

    private void animateButtonSelection(JButton button) {
        Timer timer = new Timer(10, new ActionListener() {
            private int r = 40, g = 60, b = 80;
            private final int targetR = 50, targetG = 100, targetB = 237;
            
            @Override
            public void actionPerformed(ActionEvent e) {
                if (r < targetR) r += 2;
                if (g < targetG) g += 4;
                if (b < targetB) b += 5;
                
                button.setBackground(new Color(Math.min(r, targetR), Math.min(g, targetG), Math.min(b, targetB)));
                
                if (r >= targetR && g >= targetG && b >= targetB) {
                    ((Timer)e.getSource()).stop();
                }
            }
        });
        timer.start();
    }

    private void animateButtonDeselection(JButton button) {
        Timer timer = new Timer(10, new ActionListener() {
            private int r = 50, g = 100, b = 237;
            private final int targetR = 40, targetG = 60, targetB = 80;
            
            @Override
            public void actionPerformed(ActionEvent e) {
                if (r > targetR) r -= 2;
                if (g > targetG) g -= 4;
                if (b > targetB) b -= 5;
                
                button.setBackground(new Color(Math.max(r, targetR), Math.max(g, targetG), Math.max(b, targetB)));
                
                if (r <= targetR && g <= targetG && b <= targetB) {
                    ((Timer)e.getSource()).stop();
                }
            }
        });
        timer.start();
    }

    public void navigateToBooking() {
        for (Component comp : menu.getComponents()) {
            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                if (button.getText().equals("Quản lý đặt phòng")) {
                    contentPanel.removeAll();
                    contentPanel.add(createPanelForContent("Quản lý đặt phòng"), BorderLayout.NORTH);
                    contentPanel.add(new QuanLyDatPhong(eNhanVien), BorderLayout.CENTER);
                    contentPanel.revalidate();
                    contentPanel.repaint();
                    
                    if (currentSelectedButton != null) {
                        animateButtonDeselection(currentSelectedButton);
                    }
                    animateButtonSelection(button);
                    currentSelectedButton = button;
                    break;
                }
            }
        }
    }
}