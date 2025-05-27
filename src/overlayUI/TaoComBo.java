package overlayUI;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import dao.*;
import entity.*;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


public class TaoComBo extends JFrame {

    private JTextField tenComBo, giaTienField;
    private JTextArea moTaArea;
    private JComboBox<String> trangThaiBox;
    private JTable table;
    private JLabel tongTienLabel;
    private DefaultTableModel tableModel;
    private JButton btnThemDV, btnXoaDV, btnTao, btnDong;

    private static final AtomicInteger counter = new AtomicInteger(1);
    private static final DecimalFormat currencyFormat = new DecimalFormat("#,###.##");

    // Màu sắc mới
    private final Color MAIN_COLOR = new Color(50, 205, 50);
    private final Color SECONDARY_COLOR = new Color(180, 140, 200);
    private final Color DANGER_COLOR = new Color(200, 80, 80);
    private final Color SUCCESS_COLOR = new Color(80, 160, 80);
    private final Color BLACK_COLOR = new Color(0, 0, 0);

    public TaoComBo() {
        setTitle("");
        setSize(600, 680);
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
        JLabel title = new JLabel("TẠO COMBO DỊCH VỤ");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(BLACK_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(0, 125, 600, 25);
        mainPanel.add(title);

        // Mã Combo
        JLabel maLabel = new JLabel("Tên Combo");
        maLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        maLabel.setForeground(BLACK_COLOR);
        maLabel.setBounds(30, 155, 600, 20);
        mainPanel.add(maLabel);

        tenComBo = new JTextField();
        tenComBo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        tenComBo.setBounds(30, 180, 540, 25);
        mainPanel.add(tenComBo);

        // Mô tả
        JLabel moTaLabel = new JLabel("Mô tả chi tiết");
        moTaLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        moTaLabel.setForeground(BLACK_COLOR);
        moTaLabel.setBounds(30, 210, 540, 20);
        mainPanel.add(moTaLabel);

        moTaArea = new JTextArea();
        moTaArea.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        moTaArea.setLineWrap(true);
        JScrollPane moTaScroll = new JScrollPane(moTaArea);
        moTaScroll.setBounds(30, 235, 540, 60);
        mainPanel.add(moTaScroll);
        
        // Bảng dịch vụ trong combo
        JLabel dvLabel = new JLabel("Danh sách dịch vụ trong combo");
        dvLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        dvLabel.setForeground(BLACK_COLOR);
        dvLabel.setBounds(30, 300, 540, 20);
        mainPanel.add(dvLabel);

        // Model cho bảng dịch vụ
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
        tableScroll.setBounds(30, 330, 540, 100);
        mainPanel.add(tableScroll);

        // Nút thêm/xóa dịch vụ
        btnThemDV = createStyledButton("Thêm Dịch Vụ", SUCCESS_COLOR);
        btnThemDV.setBounds(30, 435, 140, 25);
        mainPanel.add(btnThemDV);

        btnXoaDV = createStyledButton("Xóa Dịch Vụ", DANGER_COLOR);
        btnXoaDV.setBounds(190, 435, 140, 25);
        mainPanel.add(btnXoaDV);

        // Tổng tiền
        tongTienLabel = new JLabel("Tổng tiền: 0 VND");
        tongTienLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        tongTienLabel.setForeground(BLACK_COLOR);
        tongTienLabel.setBounds(350, 435, 220, 25);
        mainPanel.add(tongTienLabel);

        // Giá tiền
        JLabel giaLabel = new JLabel("Giá combo ");
        giaLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        giaLabel.setForeground(BLACK_COLOR);
        giaLabel.setBounds(30, 470, 540, 20);
        mainPanel.add(giaLabel);

        giaTienField = new JTextField();
        giaTienField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        giaTienField.setBounds(30, 500, 540, 25);
        mainPanel.add(giaTienField);

        // Nút tạo combo
        btnTao = createStyledButton("Tạo Combo", MAIN_COLOR);
        btnTao.setBounds(150, 545, 120, 35);
        mainPanel.add(btnTao);

        // Nút đóng
        btnDong = createStyledButton("Đóng", DANGER_COLOR);
        btnDong.setBounds(330, 545, 120, 35);
        mainPanel.add(btnDong);

        // Xử lý sự kiện
        btnTao.addActionListener(e -> handleTaoCombo());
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


        
    }

    // Phương thức tạo nút với kiểu dáng thống nhất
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
            JOptionPane.showMessageDialog(this, "Không có dịch vụ nào để chọn.", "", JOptionPane.INFORMATION_MESSAGE);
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
            String maDV = parts[0];
            String tenDV = parts[1];
            String donGiaStr = parts[2].replace(",", "");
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
            JOptionPane.showMessageDialog(this, "Vui lòng chọn dịch vụ cần xóa", "", JOptionPane.WARNING_MESSAGE);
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
                // Xử lý lỗi nếu có
            }
        }
        tongTienLabel.setText("Tổng tiền: " + currencyFormat.format(tongTien) + " đ");
        return tongTien;
    }

    private void handleTaoCombo() {
        DAO_ComboDichVu ComBo = new DAO_ComboDichVu();

        String ten = tenComBo.getText().trim();
        String moTa = moTaArea.getText().trim();
        String giaStr = giaTienField.getText().trim().replace(",", "");
        boolean trangThai = true;

        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên combo không được để trống.", "", JOptionPane.ERROR_MESSAGE);
            tenComBo.requestFocus();
            return;
        }

        if (moTa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mô tả không được để trống.", "", JOptionPane.ERROR_MESSAGE);
            moTaArea.requestFocus();
            return;
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng thêm ít nhất một dịch vụ vào combo.", "", JOptionPane.ERROR_MESSAGE);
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

        // Tạo mã combo tự động (VD: CB001, CB002,...)
        String maCombo = ComBo.generateMaCombo();

        // Xác nhận thông tin combo
        StringBuilder sb = new StringBuilder();
        sb.append("Thông tin combo sẽ được tạo:\n");
        sb.append("- Mã combo: ").append(maCombo).append("\n");
        sb.append("- Tên: ").append(ten).append("\n");
        sb.append("- Mô tả: ").append(moTa).append("\n");
        sb.append("- Trạng thái: ").append("true");
        sb.append("- Giá bán: ").append(currencyFormat.format(giaTien)).append(" đ\n");
        sb.append("- Số lượng dịch vụ: ").append(tableModel.getRowCount()).append("\n");

        int option = JOptionPane.showConfirmDialog(this, sb.toString(), "Xác nhận tạo combo", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                // Tạo đối tượng combo
                ComBoDichVu combo = new ComBoDichVu(maCombo, ten, trangThai, moTa, giaTien);
                DAO_ComboDichVu daoCombo = new DAO_ComboDichVu();
                DAO_ChiTietComBoDichVu daoChiTiet = new DAO_ChiTietComBoDichVu();

                // Thêm combo vào cơ sở dữ liệu
                if (!daoCombo.themCombo(combo)) {
                    JOptionPane.showMessageDialog(this, "Không thể tạo combo. Vui lòng thử lại!", "", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Thêm chi tiết combo vào cơ sở dữ liệu
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    String maDV = tableModel.getValueAt(i, 0).toString();
                    int soLuong = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
                    daoChiTiet.themChiTietCombo_DichVu(maCombo, maDV, soLuong);
                }

                // Hiển thị thông báo thành công
                JOptionPane.showMessageDialog(this, "Tạo combo thành công!", "", JOptionPane.INFORMATION_MESSAGE);
                
                // Đóng cửa sổ sau khi tạo combo thành công
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi tạo combo: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }



    private void handleDong() {
    	int choice = JOptionPane.showOptionDialog(
    		    this,
    		    "Bạn có muốn đóng cửa sổ?\nMọi thay đổi chưa lưu sẽ bị mất.",
    		    "",
    		    JOptionPane.YES_NO_OPTION,
    		    JOptionPane.QUESTION_MESSAGE,
    		    null,
    		    new Object[]{"Có", "Không"},
    		    "Không"
    		);

    		if (choice == JOptionPane.YES_OPTION) {
    		    dispose();
    		}
    }

    private void resetForm() {
        moTaArea.setText("");
        giaTienField.setText("");
        tableModel.setRowCount(0);
        tongTienLabel.setText("Tổng tiền: 0 đ");
    }
    public static void main(String[] args) {
        // Khởi động trên Event Dispatch Thread của Swing
        SwingUtilities.invokeLater(() -> {
            new TaoComBo().setVisible(true);
        });
    }
}
