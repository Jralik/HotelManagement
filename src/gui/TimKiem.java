package gui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;

import custom.CustomSearchBar;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import dao.DAO_KhachHang;
import dao.DAO_Phong;
import dao.DAO_DichVu;
import dao.DAO_PhieuDatPhong;
import entity.KhachHang;
import entity.Phong;
import entity.DichVu;
import entity.PhieuDatPhong;

public class TimKiem extends JPanel {
    private JTextField txtSearch;
    private JButton btnSearch;
    private JButton btnMenu;
    private CustomSearchBar searchBox;
    private JCheckBox item1, item2, item3, item4, item5, item6;
    private JPopupMenu popupMenu;
    private DefaultListModel<String> listModel;
    private JList<String> resultList;
    private Set<String> selectedCategories;
    private ArrayList<Object> resultObjects;

    public TimKiem() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 248, 250));
        setBorder(new EmptyBorder(40, 40, 40, 40));

        // Initialize result objects list and selected categories
        resultObjects = new ArrayList<>();
        selectedCategories = new HashSet<>();

        // Top panel with modern card styling and gradient
        JPanel topPanel = new JPanel(new BorderLayout(15, 15)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Gradient background
                GradientPaint gradient = new GradientPaint(0, 0, new Color(94, 114, 228), getWidth(), getHeight(), new Color(55, 65, 81));
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                // Subtle shadow
                g2d.setColor(new Color(0, 0, 0, 50));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
            }
        };
        topPanel.setOpaque(false);
        topPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        topPanel.setPreferredSize(new Dimension(0, 90));

        // Initialize CustomSearchBar with modern styling
        searchBox = new CustomSearchBar();
        searchBox.setBorderRadius(50);
        searchBox.setBackgroundColor(new Color(255, 255, 255));
        searchBox.setBorderColor(new Color(229, 231, 235));
        searchBox.setBorderThickness(0);
        searchBox.setButtonSize(48);
        searchBox.setTextPadding(20);
        topPanel.add(searchBox, BorderLayout.CENTER);

        txtSearch = searchBox.getTxtSearch();
        btnSearch = searchBox.getBtnSearch();
        btnMenu = searchBox.getBtnMenu();

        // Customize text field with modern look and animation
        txtSearch.setFont(new Font("Inter", Font.PLAIN, 16));
        txtSearch.setForeground(new Color(17, 24, 39));
        txtSearch.setBackground(new Color(255, 255, 255));
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
            new EmptyBorder(14, 20, 14, 20)
        ));
        txtSearch.setToolTipText("Nhập từ khóa tìm kiếm...");
        txtSearch.putClientProperty("JTextField.placeholderText", "Tìm kiếm...");
        txtSearch.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                txtSearch.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(59, 130, 246), 2),
                    new EmptyBorder(13, 19, 13, 19)
                ));
                txtSearch.setBackground(new Color(250, 250, 250));
            }
            @Override
            public void focusLost(FocusEvent e) {
                txtSearch.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
                    new EmptyBorder(14, 20, 14, 20)
                ));
                txtSearch.setBackground(new Color(255, 255, 255));
            }
        });

        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleSearch();
                }
            }
        });

        // Customize btnMenu with gradient and hamburger icon
        btnMenu.setBackground(new Color(59, 130, 246));
        btnMenu.setForeground(Color.WHITE);
        btnMenu.setFocusPainted(false);
        btnMenu.setBorderPainted(false);
        btnMenu.setOpaque(false);
        btnMenu.setContentAreaFilled(false);
        btnMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnMenu.setBackground(new Color(37, 99, 235));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btnMenu.setBackground(new Color(59, 130, 246));
            }
        });
        btnMenu.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(59, 130, 246), c.getWidth(), c.getHeight(), new Color(29, 78, 216));
                g2.setPaint(gradient);
                g2.fillOval(0, 0, c.getWidth(), c.getHeight());
                // Hamburger icon
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2.5f));
                int padding = 12;
                int lineLength = c.getWidth() - 2 * padding;
                int lineSpacing = (c.getHeight() - 2 * padding - 8) / 2;
                for (int i = 0; i < 3; i++) {
                    int y = padding + i * (lineSpacing + 3);
                    g2.drawLine(padding, y, padding + lineLength, y);
                }
                g2.dispose();
            }
        });

        // Customize btnSearch with gradient and magnifying glass
        btnSearch.setBackground(new Color(59, 130, 246));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        btnSearch.setBorderPainted(false);
        btnSearch.setOpaque(false);
        btnSearch.setContentAreaFilled(false);
        btnSearch.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnSearch.setBackground(new Color(37, 99, 235));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btnSearch.setBackground(new Color(59, 130, 246));
            }
        });
        btnSearch.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(59, 130, 246), c.getWidth(), c.getHeight(), new Color(29, 78, 216));
                g2.setPaint(gradient);
                g2.fillOval(0, 0, c.getWidth(), c.getHeight());
                // Magnifying glass
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2.5f));
                int centerX = c.getWidth() / 2;
                int centerY = c.getHeight() / 2;
                int radius = c.getWidth() / 4;
                g2.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
                int handleLength = radius;
                double angle = Math.toRadians(45);
                int handleX = centerX + (int) (radius * Math.cos(angle));
                int handleY = centerY + (int) (radius * Math.sin(angle));
                g2.drawLine(handleX, handleY, handleX + handleLength, handleY + handleLength);
                g2.dispose();
            }
        });

        // Popup menu with modern styling
        item1 = createStyledCheckBox("Tìm Phòng", "Phòng");
        item2 = createStyledCheckBox("Tìm Khách Hàng", "Khách hàng");
        item3 = createStyledCheckBox("Tìm Dịch Vụ", "Dịch vụ");
        item4 = createStyledCheckBox("Tìm Phiếu Đặt Phòng", "Phiếu đặt phòng");
        item5 = createStyledCheckBox("Check-in Phiếu Đặt Phòng", "Check-in Phiếu");
        item6 = createStyledCheckBox("Check-out Phiếu Đặt Phòng", "Check-out Phiếu");

        popupMenu = new JPopupMenu();
        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 10));
        panel.setBackground(new Color(255, 255, 255));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235)),
            new EmptyBorder(20, 20, 20, 20)
        ));
        panel.add(item1);
        panel.add(item2);
        panel.add(item3);
        panel.add(item4);
        panel.add(item5);
        panel.add(item6);
        popupMenu.add(panel);

        ItemListener itemListener = e -> {
            JCheckBox source = (JCheckBox) e.getSource();
            String category = source.getActionCommand();
            if (source.isSelected()) {
                selectedCategories.add(category);
            } else {
                selectedCategories.remove(category);
            }
            loadInitialData();
        };
        item1.addItemListener(itemListener);
        item2.addItemListener(itemListener);
        item3.addItemListener(itemListener);
        item4.addItemListener(itemListener);
        item5.addItemListener(itemListener);
        item6.addItemListener(itemListener);

        btnMenu.addActionListener(e -> popupMenu.show(btnMenu, 0, btnMenu.getHeight()));
        btnSearch.addActionListener(e -> handleSearch());

        add(topPanel, BorderLayout.NORTH);

        // Result list with enhanced styling
        listModel = new DefaultListModel<>();
        resultList = new JList<>(listModel);
        resultList.setFont(new Font("Inter", Font.PLAIN, 16));
        resultList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        resultList.setCellRenderer(new CustomListCellRenderer());
        resultList.setBackground(new Color(255, 255, 255));
        resultList.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235)),
            new EmptyBorder(20, 20, 20, 20)
        ));
        Border outerBorder = BorderFactory.createLineBorder(new Color(100, 100, 100), 2); // Viền ngoài - đậm hơn
        Border innerBorder = BorderFactory.createLineBorder(new Color(200, 200, 200), 2); // Viền trong - nhạt hơn
        Border doubleLineBorder = BorderFactory.createCompoundBorder(outerBorder, innerBorder);
        Border paddingBorder = new EmptyBorder(20, 20, 20, 20); // Padding bên trong

        resultList.setBorder(BorderFactory.createCompoundBorder(doubleLineBorder, paddingBorder));

        JScrollPane scrollPane = new JScrollPane(resultList);
        scrollPane.setBorder(new EmptyBorder(15, 0, 0, 0));
        scrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI());
        scrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI());
        add(scrollPane, BorderLayout.CENTER);

        resultList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showDetail(resultList.locationToIndex(e.getPoint()));
                }
            }
        });

        resultList.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    showDetail(resultList.getSelectedIndex());
                }
            }
        });
    }

    private JCheckBox createStyledCheckBox(String text, String actionCommand) {
        JCheckBox checkBox = new JCheckBox(text);
        checkBox.setFont(new Font("Inter", Font.PLAIN, 15));
        checkBox.setBackground(new Color(255, 255, 255));
        checkBox.setFocusPainted(false);
        checkBox.setActionCommand(actionCommand);
        checkBox.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        checkBox.setForeground(new Color(17, 24, 39));
        checkBox.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                checkBox.setBackground(new Color(243, 244, 246));
                checkBox.setForeground(new Color(29, 78, 216));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                checkBox.setBackground(new Color(255, 255, 255));
                checkBox.setForeground(new Color(17, 24, 39));
            }
        });
        return checkBox;
    }

    private void loadInitialData() {
        listModel.clear();
        resultObjects.clear();

        try {
            if (selectedCategories.isEmpty()) {
                loadCategoryData("Phòng");
                loadCategoryData("Khách hàng");
                loadCategoryData("Dịch vụ");
                loadCategoryData("Phiếu đặt phòng");
                loadCategoryData("Check-in Phiếu");
                loadCategoryData("Check-out Phiếu");
            } else {
                for (String category : selectedCategories) {
                    loadCategoryData(category);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadCategoryData(String category) throws SQLException {
        switch (category) {
            case "Phòng":
                DAO_Phong phongDAO = new DAO_Phong();
                ArrayList<Phong> phongList = phongDAO.getTatCaPhong();
                for (Phong p : phongList) {
                    String display = String.format("<html><b>Phòng: %s</b> | %s | %s</html>", 
                        p.getMaPhong(), p.getTenPhong(), p.getTrangThai());
                    listModel.addElement(display);
                    resultObjects.add(p);
                }
                break;
            case "Khách hàng":
                DAO_KhachHang khachHangDAO = new DAO_KhachHang();
                ArrayList<KhachHang> khachHangList = khachHangDAO.getDanhSachKhachHang();
                for (KhachHang kh : khachHangList) {
                    String display = String.format("<html><b>Khách hàng: %s</b> | %s | %s</html>", 
                        kh.getMaKhachHang(), kh.getTenKhachHang(), kh.getSoDienThoai());
                    listModel.addElement(display);
                    resultObjects.add(kh);
                }
                break;
            case "Dịch vụ":
                DAO_DichVu dichVuDAO = new DAO_DichVu();
                ArrayList<DichVu> dichVuList = (ArrayList<DichVu>) dichVuDAO.layDanhSachTatCaDichVu();
                for (DichVu dv : dichVuList) {
                    String display = String.format("<html><b>Dịch vụ: %s</b> | %s | %.2f</html>", 
                        dv.getMaDichVu(), dv.getTenDichVu(), dv.getGiaDichVu());
                    listModel.addElement(display);
                    resultObjects.add(dv);
                }
                break;
            case "Phiếu đặt phòng":
                DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
                java.util.List<PhieuDatPhong> phieuList = phieuDatPhongDAO.getTatCaPhieuDatPhong();
                for (PhieuDatPhong p : phieuList) {
                    String display = String.format("<html><b>Phiếu: %s</b> | %s | %s</html>", 
                        p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getTrangThaiAsString());
                    listModel.addElement(display);
                    resultObjects.add(p);
                }
                break;
            case "Check-in Phiếu":
                DAO_PhieuDatPhong checkInDAO = new DAO_PhieuDatPhong();
                java.util.List<PhieuDatPhong> checkInList = checkInDAO.timPhieuDatPhongTheoTrangThai("1");
                for (PhieuDatPhong p : checkInList) {
                    String display = String.format("<html><b>Check-in Phiếu: %s</b> | %s | %s</html>", 
                        p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getNgayDat());
                    listModel.addElement(display);
                    resultObjects.add(p);
                }
                break;
            case "Check-out Phiếu":
                DAO_PhieuDatPhong checkOutDAO = new DAO_PhieuDatPhong();
                java.util.List<PhieuDatPhong> checkOutList = checkOutDAO.timPhieuDatPhongTheoTrangThai("2");
                for (PhieuDatPhong p : checkOutList) {
                    String display = String.format("<html><b>Check-out Phiếu: %s</b> | %s | %s</html>", 
                        p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getNgayDat());
                    listModel.addElement(display);
                    resultObjects.add(p);
                }
                break;
        }
    }

    private void handleSearch() {
        String keyword = txtSearch.getText().trim().toLowerCase();
        listModel.clear();
        resultObjects.clear();

        try {
            if (selectedCategories.isEmpty()) {
                searchCategory("Phòng", keyword);
                searchCategory("Khách hàng", keyword);
                searchCategory("Dịch vụ", keyword);
                searchCategory("Phiếu đặt phòng", keyword);
                searchCategory("Check-in Phiếu", keyword);
                searchCategory("Check-out Phiếu", keyword);
            } else {
                for (String category : selectedCategories) {
                    searchCategory(category, keyword);
                }
            }

            if (listModel.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy kết quả phù hợp.", "Kết quả", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tìm kiếm: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchCategory(String category, String keyword) throws SQLException {
        switch (category) {
            case "Phòng":
                DAO_Phong phongDAO = new DAO_Phong();
                ArrayList<Phong> phongList = phongDAO.getTatCaPhong();
                for (Phong p : phongList) {
                    if (keyword.isEmpty() || containsKeyword(new String[]{p.getMaPhong(), p.getTenPhong(), p.getTrangThai()}, keyword)) {
                        String display = String.format("<html><b>Phòng: %s</b> | %s | %s</html>", 
                            p.getMaPhong(), p.getTenPhong(), p.getTrangThai());
                        listModel.addElement(display);
                        resultObjects.add(p);
                    }
                }
                break;
            case "Khách hàng":
                DAO_KhachHang khachHangDAO = new DAO_KhachHang();
                ArrayList<KhachHang> khachHangList = khachHangDAO.getDanhSachKhachHang();
                for (KhachHang kh : khachHangList) {
                    if (keyword.isEmpty() || containsKeyword(new String[]{kh.getMaKhachHang(), kh.getTenKhachHang(), kh.getSoDienThoai()}, keyword)) {
                        String display = String.format("<html><b>Khách hàng: %s</b> | %s | %s</html>", 
                            kh.getMaKhachHang(), kh.getTenKhachHang(), kh.getSoDienThoai());
                        listModel.addElement(display);
                        resultObjects.add(kh);
                    }
                }
                break;
            case "Dịch vụ":
                DAO_DichVu dichVuDAO = new DAO_DichVu();
                ArrayList<DichVu> dichVuList = (ArrayList<DichVu>) dichVuDAO.layDanhSachTatCaDichVu();
                for (DichVu dv : dichVuList) {
                    if (keyword.isEmpty() || containsKeyword(new String[]{dv.getMaDichVu(), dv.getTenDichVu(), String.valueOf(dv.getGiaDichVu())}, keyword)) {
                        String display = String.format("<html><b>Dịch vụ: %s</b> | %s | %.2f</html>", 
                            dv.getMaDichVu(), dv.getTenDichVu(), dv.getGiaDichVu());
                        listModel.addElement(display);
                        resultObjects.add(dv);
                    }
                }
                break;
            case "Phiếu đặt phòng":
                DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
                java.util.List<PhieuDatPhong> phieuList = phieuDatPhongDAO.getTatCaPhieuDatPhong();
                for (PhieuDatPhong p : phieuList) {
                    if (keyword.isEmpty() || containsKeyword(new String[]{p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getTrangThaiAsString()}, keyword)) {
                        String display = String.format("<html><b>Phiếu: %s</b> | %s | %s</html>", 
                            p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getTrangThaiAsString());
                        listModel.addElement(display);
                        resultObjects.add(p);
                    }
                }
                break;
            case "Check-in Phiếu":
                DAO_PhieuDatPhong checkInDAO = new DAO_PhieuDatPhong();
                java.util.List<PhieuDatPhong> checkInList = checkInDAO.timPhieuDatPhongTheoTrangThai("1");
                for (PhieuDatPhong p : checkInList) {
                    if (keyword.isEmpty() || containsKeyword(new String[]{p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getNgayDat().toString()}, keyword)) {
                        String display = String.format("<html><b>Check-in Phiếu: %s</b> | %s | %s</html>", 
                            p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getNgayDat());
                        listModel.addElement(display);
                        resultObjects.add(p);
                    }
                }
                break;
            case "Check-out Phiếu":
                DAO_PhieuDatPhong checkOutDAO = new DAO_PhieuDatPhong();
                java.util.List<PhieuDatPhong> checkOutList = checkOutDAO.timPhieuDatPhongTheoTrangThai("2");
                for (PhieuDatPhong p : checkOutList) {
                    if (keyword.isEmpty() || containsKeyword(new String[]{p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getNgayDat().toString()}, keyword)) {
                        String display = String.format("<html><b>Check-out Phiếu: %s</b> | %s | %s</html>", 
                            p.getMaPhieuDatPhong(), p.getKhachHang().getTenKhachHang(), p.getNgayDat());
                        listModel.addElement(display);
                        resultObjects.add(p);
                    }
                }
                break;
        }
    }

    private boolean containsKeyword(String[] row, String keyword) {
        for (String cell : row) {
            if (cell != null && cell.toLowerCase().contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    private void showDetail(int index) {
        if (index < 0 || index >= listModel.getSize() || index >= resultObjects.size()) {
            return;
        }

        Object selectedObject = resultObjects.get(index);
        JDialog detailDialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Chi tiết", Dialog.ModalityType.APPLICATION_MODAL);
        detailDialog.setLayout(new BorderLayout());
        detailDialog.setSize(500, 400);
        detailDialog.setLocationRelativeTo(this);
        detailDialog.setBackground(new Color(245, 248, 250));

        JPanel contentPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(255, 255, 255), getWidth(), getHeight(), new Color(243, 244, 246));
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        contentPanel.setOpaque(false);
        contentPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Thông tin chi tiết");
        titleLabel.setFont(new Font("Inter", Font.BOLD, 22));
        titleLabel.setForeground(new Color(17, 24, 39));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        contentPanel.add(titleLabel, gbc);

        int row = 1;
        if (selectedObject instanceof Phong) {
            Phong p = (Phong) selectedObject;
            addDetailRow(contentPanel, gbc, "Mã phòng:", p.getMaPhong(), row++);
            addDetailRow(contentPanel, gbc, "Tên phòng:", p.getTenPhong(), row++);
            addDetailRow(contentPanel, gbc, "Trạng thái:", p.getTrangThai(), row++);
        } else if (selectedObject instanceof KhachHang) {
            KhachHang kh = (KhachHang) selectedObject;
            addDetailRow(contentPanel, gbc, "Mã khách hàng:", kh.getMaKhachHang(), row++);
            addDetailRow(contentPanel, gbc, "Tên khách hàng:", kh.getTenKhachHang(), row++);
            addDetailRow(contentPanel, gbc, "Số điện thoại:", kh.getSoDienThoai(), row++);
        } else if (selectedObject instanceof DichVu) {
            DichVu dv = (DichVu) selectedObject;
            addDetailRow(contentPanel, gbc, "Mã dịch vụ:", dv.getMaDichVu(), row++);
            addDetailRow(contentPanel, gbc, "Tên dịch vụ:", dv.getTenDichVu(), row++);
            addDetailRow(contentPanel, gbc, "Giá:", String.format("%.2f", dv.getGiaDichVu()), row++);
        } else if (selectedObject instanceof PhieuDatPhong) {
            PhieuDatPhong p = (PhieuDatPhong) selectedObject;
            addDetailRow(contentPanel, gbc, "Mã phiếu:", p.getMaPhieuDatPhong(), row++);
            addDetailRow(contentPanel, gbc, "Khách hàng:", p.getKhachHang().getTenKhachHang(), row++);
            addDetailRow(contentPanel, gbc, "Trạng thái:", p.getTrangThaiAsString(), row++);
            if (selectedCategories.contains("Check-in Phiếu") || selectedCategories.contains("Check-out Phiếu") || selectedCategories.size() > 1) {
                addDetailRow(contentPanel, gbc, "Ngày đặt:", p.getNgayDat().toString(), row++);
            }
        }

        JButton closeButton = new JButton("Đóng");
        closeButton.setFont(new Font("Inter", Font.BOLD, 15));
        closeButton.setBackground(new Color(59, 130, 246));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setOpaque(true);
        closeButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                closeButton.setBackground(new Color(37, 99, 235));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                closeButton.setBackground(new Color(59, 130, 246));
            }
        });
        closeButton.addActionListener(e -> detailDialog.dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(new Color(255, 255, 255));
        buttonPanel.add(closeButton);

        detailDialog.add(contentPanel, BorderLayout.CENTER);
        detailDialog.add(buttonPanel, BorderLayout.SOUTH);
        detailDialog.setVisible(true);
    }

    private void addDetailRow(JPanel panel, GridBagConstraints gbc, String labelText, String value, int row) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Inter", Font.BOLD, 15));
        label.setForeground(new Color(17, 24, 39));
        panel.add(label, gbc);

        gbc.gridx = 1;
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Inter", Font.PLAIN, 15));
        valueLabel.setForeground(new Color(75, 85, 99));
        panel.add(valueLabel, gbc);
    }

    private static class CustomListCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            c.setFont(new Font("Inter", Font.PLAIN, 16));
            if (isSelected) {
                c.setBackground(new Color(59, 130, 246));
                c.setForeground(Color.WHITE);
            } else {
                c.setBackground(index % 2 == 0 ? new Color(249, 250, 251) : new Color(255, 255, 255));
                c.setForeground(new Color(17, 24, 39));
            }
            ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
            ((JLabel) c).setOpaque(true);
            return c;
        }
    }

    private static class ModernScrollBarUI extends BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            this.thumbColor = new Color(107, 114, 128);
            this.trackColor = new Color(243, 244, 246);
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return createZeroButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return createZeroButton();
        }

        private JButton createZeroButton() {
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(0, 0));
            button.setMinimumSize(new Dimension(0, 0));
            button.setMaximumSize(new Dimension(0, 0));
            return button;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            g.setColor(trackColor);
            g.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            if (thumbBounds.isEmpty() || !scrollbar.isEnabled()) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(thumbColor);
            g2.fillRoundRect(thumbBounds.x + 4, thumbBounds.y + 4, thumbBounds.width - 8, thumbBounds.height - 8, 14, 14);
        }
    }
}