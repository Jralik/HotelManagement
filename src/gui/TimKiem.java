package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

import custom.CustomSearchBar;

public class TimKiem extends JPanel {
    private JTextField txtSearch;
    private JButton btnSearch;
    private JButton btnMenu;
    private CustomSearchBar searchBox;
    private JCheckBox item1, item2, item3, item4, item5;
    private JPopupMenu popupMenu;
    private DefaultListModel<String> listModel;
    private JList<String> resultList;

    public TimKiem() {
        setLayout(new BorderLayout());
        setBackground(Color.white);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(Color.gray);
        topPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        topPanel.setPreferredSize(new Dimension(0, 60));

        searchBox = new CustomSearchBar();
        topPanel.add(searchBox, BorderLayout.CENTER);

        txtSearch = searchBox.getTxtSearch();
        btnSearch = searchBox.getBtnSearch();
        btnMenu = searchBox.getBtnMenu();

        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleSearch();
                }
            }
        });

        item1 = new JCheckBox("Tìm Phòng");
        item2 = new JCheckBox("Tìm Khách Hàng");
        item3 = new JCheckBox("Tìm Dịch Vụ");
        item4 = new JCheckBox("Tìm Phiếu Đặt Phòng");
        item5 = new JCheckBox("Tìm Check in/out");

        popupMenu = new JPopupMenu();
        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.setBackground(Color.WHITE);
        panel.add(item1);
        panel.add(item2);
        panel.add(item3);
        panel.add(item4);
        panel.add(item5);
        popupMenu.add(panel);

        btnMenu.addActionListener(e -> popupMenu.show(btnMenu, 0, btnMenu.getHeight()));
        btnSearch.addActionListener(e -> handleSearch());

        add(topPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        resultList = new JList<>(listModel);
        resultList.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(resultList);
        scrollPane.setBorder(new EmptyBorder(0, 10, 10, 10));
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(8, Integer.MAX_VALUE));
        scrollPane.getHorizontalScrollBar().setPreferredSize(new Dimension(Integer.MAX_VALUE, 8));
        add(scrollPane, BorderLayout.CENTER);

        // Double click để xem chi tiết
        resultList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showDetail(resultList.locationToIndex(e.getPoint()));
                }
            }
        });

        // Nhấn Enter để xem chi tiết
        resultList.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    showDetail(resultList.getSelectedIndex());
                }
            }
        });
    }

    private void handleSearch() {
        String keyword = txtSearch.getText().trim().toLowerCase();
        listModel.clear();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập từ khóa tìm kiếm.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean hasSelection = item1.isSelected() || item2.isSelected() || item3.isSelected() || item4.isSelected() || item5.isSelected();

        if (!hasSelection) {
            item1.setSelected(true);
            item2.setSelected(true);
            item3.setSelected(true);
            item4.setSelected(true);
            item5.setSelected(true);
        }

        if (item1.isSelected()) {
            String[][] roomData = {
                {"Phòng 101", "VIP", "Trống"},
                {"Phòng 102", "Thường", "Đã đặt"}
            };
            for (String[] row : roomData) {
                if (containsKeyword(row, keyword)) {
                    listModel.addElement("Phòng: " + String.join(" | ", row));
                }
            }
        }

        if (item2.isSelected()) {
            String[][] customerData = {
                {"KH001", "Nguyễn Văn A", "VIP"},
                {"KH002", "Trần Thị B", "Thường"}
            };
            for (String[] row : customerData) {
                if (containsKeyword(row, keyword)) {
                    listModel.addElement("Khách hàng: " + String.join(" | ", row));
                }
            }
        }

        if (item3.isSelected()) {
            String[][] serviceData = {
                {"DV001", "Ăn uống", "100,000"},
                {"DV002", "Giặt là", "50,000"}
            };
            for (String[] row : serviceData) {
                if (containsKeyword(row, keyword)) {
                    listModel.addElement("Dịch vụ: " + String.join(" | ", row));
                }
            }
        }

        if (item4.isSelected()) {
            String[][] bookingData = {
                {"PDP001", "Phòng 101", "01/04/2025"},
                {"PDP002", "Phòng 102", "02/04/2025"}
            };
            for (String[] row : bookingData) {
                if (containsKeyword(row, keyword)) {
                    listModel.addElement("Phiếu đặt: " + String.join(" | ", row));
                }
            }
        }

        if (item5.isSelected()) {
            String[][] checkData = {
                {"KH001", "Check-in", "01/04/2025 14:00"},
                {"KH002", "Check-out", "02/04/2025 12:00"}
            };
            for (String[] row : checkData) {
                if (containsKeyword(row, keyword)) {
                    listModel.addElement("Check: " + String.join(" | ", row));
                }
            }
        }

        if (listModel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy kết quả phù hợp.", "Kết quả", JOptionPane.INFORMATION_MESSAGE);
        }

        if (!hasSelection) {
            item1.setSelected(false);
            item2.setSelected(false);
            item3.setSelected(false);
            item4.setSelected(false);
            item5.setSelected(false);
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
        if (index >= 0 && index < listModel.getSize()) {
            String selected = listModel.getElementAt(index);
            JOptionPane.showMessageDialog(
                this,
                "Thông tin chi tiết:\n" + selected,
                "Chi tiết kết quả",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}