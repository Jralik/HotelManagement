package overlayUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import dao.*;
import entity.*;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.List;

public class ChinhSuaComBo extends JFrame {

    private JTextField maComboField, tenComboField, giaTienField;
    private JTextArea moTaArea;
    private JComboBox<String> trangThaiBox;
    private JTable table;
    private JLabel tongTienLabel;
    private DefaultTableModel tableModel;
    private JButton btnThemDV, btnXoaDV, btnLuu, btnDong;

    private static final AtomicInteger counter = new AtomicInteger(1);
    private static final DecimalFormat currencyFormat = new DecimalFormat("#,###.##");

    // Màu sắc
    private final Color MAIN_COLOR = new Color(50, 205, 50);
    private final Color SECONDARY_COLOR = new Color(180, 140, 200);
    private final Color DANGER_COLOR = new Color(200, 80, 80);
    private final Color SUCCESS_COLOR = new Color(80, 160, 80);
    private final Color BLACK_COLOR = new Color(0, 0, 0);

    public ChinhSuaComBo(ComBoDichVu cb) {
        setTitle("");
        setSize(600, 730);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setVisible(true);
        try {
    	    ImageIcon icon = new ImageIcon("img/logoungdung.jpg");
    	    setIconImage(icon.getImage());
    	} catch (Exception e) {
    	    e.printStackTrace();
    	}

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(0, 0, 600, 680);
        add(mainPanel);

        // Logo
        ImageIcon logoIcon = new ImageIcon("img\\nenMLN.png");
        Image scaled = logoIcon.getImage().getScaledInstance(600, 120, Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(scaled);
        JLabel logo = new JLabel(logoIcon);
        logo.setBounds(0, 0, 600, 120);
        mainPanel.add(logo);

        // Tiêu đề
        JLabel title = new JLabel("CHỈNH SỬA COMBO DỊCH VỤ");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(BLACK_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(0, 125, 600, 25);
        mainPanel.add(title);

        // Mã Combo
        JLabel maLabel = new JLabel("Mã Combo");
        maLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        maLabel.setForeground(BLACK_COLOR);
        maLabel.setBounds(30, 155, 600, 20);
        mainPanel.add(maLabel);

        maComboField = new JTextField();
        maComboField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        maComboField.setBounds(30, 180, 540, 25);
        maComboField.setEditable(false);
        mainPanel.add(maComboField);

        // Tên Combo
        JLabel tenLabel = new JLabel("Tên Combo");
        tenLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        tenLabel.setForeground(BLACK_COLOR);
        tenLabel.setBounds(30, 210, 600, 20);
        mainPanel.add(tenLabel);

        tenComboField = new JTextField();
        tenComboField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        tenComboField.setBounds(30, 235, 540, 25);
        mainPanel.add(tenComboField);

        // Mô tả
        JLabel moTaLabel = new JLabel("Mô tả chi tiết");
        moTaLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        moTaLabel.setForeground(BLACK_COLOR);
        moTaLabel.setBounds(30, 270, 540, 20);
        mainPanel.add(moTaLabel);

        moTaArea = new JTextArea();
        moTaArea.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        moTaArea.setLineWrap(true);
        JScrollPane moTaScroll = new JScrollPane(moTaArea);
        moTaScroll.setBounds(30, 295, 540, 60);
        mainPanel.add(moTaScroll);

        // Bảng dịch vụ trong combo
        JLabel dvLabel = new JLabel("Danh sách dịch vụ trong combo");
        dvLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        dvLabel.setForeground(BLACK_COLOR);
        dvLabel.setBounds(30, 360, 540, 20);
        mainPanel.add(dvLabel);

        tableModel = new DefaultTableModel(new Object[]{"Mã DV", "Tên DV", "Đơn giá", "Số lượng"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setSelectionBackground(SECONDARY_COLOR);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(30, 380, 540, 100);
        mainPanel.add(tableScroll);

        btnThemDV = createStyledButton("Thêm Dịch Vụ", SUCCESS_COLOR);
        btnThemDV.setBounds(30, 485, 140, 25);
        mainPanel.add(btnThemDV);

        btnXoaDV = createStyledButton("Xóa Dịch Vụ", DANGER_COLOR);
        btnXoaDV.setBounds(190, 485, 140, 25);
        mainPanel.add(btnXoaDV);

        tongTienLabel = new JLabel("Tổng tiền: 0 VND");
        tongTienLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        tongTienLabel.setForeground(BLACK_COLOR);
        tongTienLabel.setBounds(350, 485, 220, 25);
        mainPanel.add(tongTienLabel);

        // Trạng thái
        JLabel trangThaiLabel = new JLabel("Trạng thái");
        trangThaiLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        trangThaiLabel.setForeground(BLACK_COLOR);
        trangThaiLabel.setBounds(30, 510, 540, 20);
        mainPanel.add(trangThaiLabel);

        trangThaiBox = new JComboBox<>(new String[]{"Hoạt động", "Không còn hoạt động"});
        trangThaiBox.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        trangThaiBox.setBounds(30, 535, 540, 25);
        mainPanel.add(trangThaiBox);

        // Giá combo
        JLabel giaLabel = new JLabel("Giá combo ");
        giaLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        giaLabel.setForeground(BLACK_COLOR);
        giaLabel.setBounds(30, 560, 540, 20);
        mainPanel.add(giaLabel);

        giaTienField = new JTextField();
        giaTienField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        giaTienField.setBounds(30, 585, 540, 25);
        mainPanel.add(giaTienField);

        // Nút lưu combo
        btnLuu = createStyledButton("Lưu Combo", MAIN_COLOR);
        btnLuu.setBounds(150, 625, 120, 35);
        mainPanel.add(btnLuu);

        // Nút đóng
        btnDong = createStyledButton("Đóng", DANGER_COLOR);
        btnDong.setBounds(330, 625, 120, 35);
        mainPanel.add(btnDong);

        // Sự kiện
        btnLuu.addActionListener(e -> handleLuuCombo());
        btnDong.addActionListener(e -> handleDong());
        btnThemDV.addActionListener(e -> themDichVu());
        btnXoaDV.addActionListener(e -> xoaDichVu());

        giaTienField.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!(Character.isDigit(c) || c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_DELETE)) {
                    e.consume();
                }
            }
        });

        fillData(cb);
        setVisible(true);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return button;
    }

    private void themDichVu() {
        DAO_DichVu daoDichVu = new DAO_DichVu();
        List<DichVu> danhSachDichVu = daoDichVu.layDanhSachTatCaDichVu();

        if (danhSachDichVu.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có dịch vụ nào để chọn.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Tạo danh sách dịch vụ dạng String để hiển thị
        String[] options = danhSachDichVu.stream()
                .map(dv -> dv.getMaDichVu() + " - " + dv.getTenDichVu() + " - " + currencyFormat.format(dv.getGiaDichVu()))
                .toArray(String[]::new);

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Chọn dịch vụ:",
                "Thêm dịch vụ vào combo",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);

        if (selected != null) {
            String[] parts = selected.split(" - ");
            String maDV = parts[0].trim();
            String tenDV = parts[1].trim();
            String donGiaStr = parts[2].replace(",", "").replace(".", "").trim();
            double donGia = Double.parseDouble(donGiaStr);

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 0).equals(maDV)) {
                    int soLuong = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
                    tableModel.setValueAt(soLuong + 1, i, 3);
                    tinhTongTien();
                    return;
                }
            }

            tableModel.addRow(new Object[]{maDV, tenDV, currencyFormat.format(donGia), 1});
            tinhTongTien();
        }
    }


    private void xoaDichVu() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            tableModel.removeRow(selectedRow);
            tinhTongTien();
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn dịch vụ cần xóa", "Thông báo", JOptionPane.WARNING_MESSAGE);
        }
    }

    private double tinhTongTien() {
        double tongTien = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            try {
                String donGiaStr = tableModel.getValueAt(i, 2).toString().replace(",", "");
                double donGia = Double.parseDouble(donGiaStr);
                int soLuong = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
                tongTien += donGia * soLuong;
            } catch (Exception ex) {
                // Bỏ qua lỗi định dạng
            }
        }
        tongTienLabel.setText("Tổng tiền: " + currencyFormat.format(tongTien) + " đ");
        return tongTien;
    }

    private void fillData(ComBoDichVu cb) {
        if (cb == null) return;

        maComboField.setText(cb.getMaComBo());
        tenComboField.setText(cb.getTenComBo());  // Thêm dòng này để hiển thị tên combo
        moTaArea.setText(cb.getMoTa());
        giaTienField.setText(String.valueOf((int) cb.getGiaTien()));
        trangThaiBox.setSelectedIndex(cb.getTrangThai() ? 0 : 1);
        List<Object[]> dsDichVu = DAO_ChiTietComBoDichVu.getDichVuTheoCombo(cb.getMaComBo());
        tableModel.setRowCount(0);

        for (Object[] row : dsDichVu) {
            String donGiaFormatted = currencyFormat.format((double) row[2]);
            tableModel.addRow(new Object[]{row[0], row[1], donGiaFormatted, row[3]});
        }

        tinhTongTien();
    }

    private void handleLuuCombo() {
        String ma = maComboField.getText().trim();
        String ten = tenComboField.getText().trim();
        String moTa = moTaArea.getText().trim();
        String giaStr = giaTienField.getText().trim().replace(",", "");
        int trangThaiIndex = trangThaiBox.getSelectedIndex();
        boolean trangThai = trangThaiIndex == 0; // 0 = Hoạt động, 1 = Ngưng hoạt động

        if (moTa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mô tả không được để trống.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            moTaArea.requestFocus();
            return;
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng thêm ít nhất một dịch vụ vào combo.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double giaTien;
        try {
            giaTien = Double.parseDouble(giaStr);
            if (giaTien <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Giá tiền phải là số > 0.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            giaTienField.requestFocus();
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Thông tin combo sẽ được lưu:\n");
        sb.append("- Mã combo: ").append(ma).append("\n");
        sb.append("- Tên combo: ").append(ten).append("\n");
        sb.append("- Mô tả: ").append(moTa).append("\n");
        sb.append("- Trạng thái: ").append(trangThaiBox.getSelectedItem()).append("\n");
        sb.append("- Giá bán: ").append(currencyFormat.format(giaTien)).append(" đ\n");
        sb.append("- Số lượng dịch vụ: ").append(tableModel.getRowCount()).append("\n");

        int option = JOptionPane.showConfirmDialog(this, sb.toString(), "Xác nhận lưu combo", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            ComBoDichVu combo = new ComBoDichVu(ma, ten, trangThai, moTa, giaTien);
            boolean updated = DAO_ComboDichVu.capNhatCombo(combo);

            if (updated) {
                // Xóa chi tiết cũ
                DAO_ChiTietComBoDichVu.xoaChiTietTheoMaCombo(ma);

                // Thêm lại chi tiết mới
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    String maDV = tableModel.getValueAt(i, 0).toString();
                    int soLuong = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
                    DAO_ChiTietComBoDichVu.themChiTietCombo_DichVu(ma, maDV, soLuong);
                }

                JOptionPane.showMessageDialog(this, "Lưu combo thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Lưu combo thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    private void handleDong() {
        if (JOptionPane.showConfirmDialog(this, "Bạn có muốn đóng cửa sổ?\nMọi thay đổi chưa lưu sẽ bị mất.",
                "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    private void resetForm() {
        moTaArea.setText("");
        trangThaiBox.setSelectedIndex(0);
        giaTienField.setText("");
        tableModel.setRowCount(0);
        tongTienLabel.setText("Tổng tiền: 0 đ");
    }
}
