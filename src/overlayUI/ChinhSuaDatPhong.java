package overlayUI;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.toedter.calendar.JDateChooser;
import javax.swing.border.Border;
import java.util.Locale;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;

public class ChinhSuaDatPhong extends JFrame {
    private JTextField txtTen, txtSDT, txtDiaChi, txtCMND;
    private JDateChooser fromDate, toDate;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel lblTienDatCoc;

    public ChinhSuaDatPhong() {
        setTitle("Thông tin đặt phòng");
        setSize(950, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(224, 224, 224));

        // Tiêu đề
        JLabel lblTitle = new JLabel("Thông tin đặt phòng", SwingConstants.CENTER);
        lblTitle.setBounds(0, 10, 950, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setForeground(new Color(0, 120, 215));
        panel.add(lblTitle);

        // Nhóm thông tin khách
        JLabel lblThongTinKhach = new JLabel("Thông tin khách");
        lblThongTinKhach.setBounds(30, 50, 200, 20);
        lblThongTinKhach.setFont(new Font("Arial", Font.BOLD, 14));
        lblThongTinKhach.setForeground(new Color(0, 120, 215));
        panel.add(lblThongTinKhach);

        // Tạo viền màu tím
        Border purpleBorder = BorderFactory.createLineBorder(new Color(128, 0, 128), 2);

        // Tên khách
        ImageIcon iconTen = new ImageIcon("img\\icon.png");
        ImageIcon resizedIconTen = new ImageIcon(iconTen.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        JLabel iconLabelTen = new JLabel(resizedIconTen);
        iconLabelTen.setBounds(30, 70, 20, 20);
        panel.add(iconLabelTen);

        txtTen = new JTextField("Tên khách");
        txtTen.setBounds(60, 70, 150, 25);
        txtTen.setBorder(purpleBorder);
        setupPlaceholderBehavior(txtTen, "Tên khách");
        panel.add(txtTen);

        // Số điện thoại
        ImageIcon iconPhone = new ImageIcon("img\\phone.png");
        ImageIcon resizedIconPhone = new ImageIcon(iconPhone.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        JLabel iconLabelPhone = new JLabel(resizedIconPhone);
        iconLabelPhone.setBounds(220, 70, 20, 20);
        panel.add(iconLabelPhone);

        txtSDT = new JTextField("Số điện thoại");
        txtSDT.setBounds(250, 70, 150, 25);
        txtSDT.setBorder(purpleBorder);
        setupPlaceholderBehavior(txtSDT, "Số điện thoại");
        panel.add(txtSDT);

        // Địa chỉ
        ImageIcon iconDiaChi = new ImageIcon("img\\diaChi.png");
        ImageIcon resizedIconDiaChi = new ImageIcon(iconDiaChi.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        JLabel iconLabelDiaChi = new JLabel(resizedIconDiaChi);
        iconLabelDiaChi.setBounds(400, 70, 20, 20);
        panel.add(iconLabelDiaChi);

        txtDiaChi = new JTextField("Địa chỉ");
        txtDiaChi.setBounds(430, 70, 150, 25);
        txtDiaChi.setBorder(purpleBorder);
        setupPlaceholderBehavior(txtDiaChi, "Địa chỉ");
        panel.add(txtDiaChi);

        // CMND
        ImageIcon iconCMND = new ImageIcon("img\\cmnd.png");
        ImageIcon resizedIconCMND = new ImageIcon(iconCMND.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        JLabel iconLabelCMND = new JLabel(resizedIconCMND);
        iconLabelCMND.setBounds(580, 70, 20, 20);
        panel.add(iconLabelCMND);

        txtCMND = new JTextField("Số CMND");
        txtCMND.setBounds(610, 70, 150, 25);
        txtCMND.setBorder(purpleBorder);
        setupPlaceholderBehavior(txtCMND, "Số CMND");
        panel.add(txtCMND);

        // Nhóm thông tin phòng
        JLabel lblThongTinPhong = new JLabel("Thông tin phòng");
        lblThongTinPhong.setBounds(30, 110, 200, 20);
        lblThongTinPhong.setFont(new Font("Arial", Font.BOLD, 14));
        lblThongTinPhong.setForeground(new Color(0, 120, 215));
        panel.add(lblThongTinPhong);

        // Ngày đến
        JLabel fromLabel = new JLabel("Ngày đến");
        fromLabel.setBounds(30, 140, 70, 20);
        fromLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        fromLabel.setForeground(Color.GRAY);
        panel.add(fromLabel);

        fromDate = new JDateChooser();
        fromDate.setBounds(100, 140, 150, 30);
        fromDate.setLocale(Locale.getDefault());
        fromDate.setDateFormatString("dd/MM/yyyy");
        fromDate.setBorder(purpleBorder);
        panel.add(fromDate);

        // Ngày đi
        JLabel toLabel = new JLabel("Ngày đi");
        toLabel.setBounds(260, 140, 60, 20);
        toLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        toLabel.setForeground(Color.GRAY);
        panel.add(toLabel);

        toDate = new JDateChooser();
        toDate.setBounds(320, 140, 150, 30);
        toDate.setLocale(Locale.getDefault());
        toDate.setDateFormatString("dd/MM/yyyy");
        toDate.setBorder(purpleBorder);
        panel.add(toDate);

        // Sự kiện kiểm tra ngày
        fromDate.addPropertyChangeListener(e -> {
            if ("date".equals(e.getPropertyName())) {
                checkDateValidity();
            }
        });

        toDate.addPropertyChangeListener(e -> {
            if ("date".equals(e.getPropertyName())) {
                checkDateValidity();
            }
        });

        // Danh sách phòng đã chọn
        JLabel lblPhongDaChon = new JLabel("Phòng đã chọn");
        lblPhongDaChon.setBounds(500, 115, 200, 20);
        lblPhongDaChon.setFont(new Font("Arial", Font.BOLD, 14));
        lblPhongDaChon.setForeground(new Color(0, 120, 215));
        panel.add(lblPhongDaChon);

        // Tạo button không thay đổi màu khi hover
        JButton btnThemPhong = createFlatButton("Thêm phòng");
        btnThemPhong.setBounds(620, 110, 110, 30);
        btnThemPhong.setBackground(new Color(153, 102, 153));
        btnThemPhong.setForeground(Color.WHITE);
        btnThemPhong.addActionListener(e -> themPhong());
        panel.add(btnThemPhong);

        JButton btnXoaPhong = createFlatButton("Xóa phòng");
        btnXoaPhong.setBounds(740, 110, 110, 30);
        btnXoaPhong.setBackground(new Color(153, 102, 153));
        btnXoaPhong.setForeground(Color.WHITE);
        btnXoaPhong.addActionListener(e -> xoaPhong());
        panel.add(btnXoaPhong);

        String[] cols = {"Mã phòng", "Tên phòng", "Loại phòng", "Số người"};
        Object[][] data = {};
        tableModel = new DefaultTableModel(data, cols) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; // Chỉ cho phép chỉnh sửa cột "Số người"
            }
        };
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                // Có thể thêm logic khi chọn phòng ở đây
            }
        });

        // Sự kiện thay đổi dữ liệu trong bảng
        tableModel.addTableModelListener(e -> {
            if (e.getType() == TableModelEvent.UPDATE) {
                tinhTienDatCoc();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(500, 150, 420, 100);
        panel.add(scrollPane);

        lblTienDatCoc = new JLabel("Tiền đặt cọc: 0 VND");
        lblTienDatCoc.setBounds(500, 260, 200, 20);
        panel.add(lblTienDatCoc);

        // Nút cập nhật và hủy
        JButton btnCapNhat = createFlatButton("Cập nhật");
        btnCapNhat.setBounds(250, 300, 100, 40);
        btnCapNhat.setBackground(new Color(0, 153, 0));
        btnCapNhat.setForeground(Color.WHITE);
        btnCapNhat.addActionListener(e -> capNhatThongTin());
        panel.add(btnCapNhat);

        JButton btnHuy = createFlatButton("Hủy");
        btnHuy.setBounds(400, 300, 100, 40);
        btnHuy.setBackground(new Color(204, 0, 0));
        btnHuy.setForeground(Color.WHITE);
        btnHuy.addActionListener(e -> huyThaoTac());
        panel.add(btnHuy);

        add(panel);
        setVisible(true);
    }

    // Phương thức tạo button không thay đổi màu khi hover
    private JButton createFlatButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        
        // Loại bỏ hiệu ứng hover
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        
        return button;
    }

    private void setupPlaceholderBehavior(JTextField textField, String placeholder) {
        textField.setForeground(Color.GRAY);
        
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setForeground(Color.GRAY);
                    textField.setText(placeholder);
                }
            }
        });
    }

    private void checkDateValidity() {
        if (fromDate.getDate() != null && toDate.getDate() != null) {
            if (fromDate.getDate().after(toDate.getDate())) {
                JOptionPane.showMessageDialog(this, "Ngày đi phải sau ngày đến", "Lỗi ngày", JOptionPane.ERROR_MESSAGE);
                toDate.setDate(null);
            }
        }
    }

    private void themPhong() {
        // Giả lập thêm phòng - trong thực tế sẽ mở dialog chọn phòng
        Object[] rowData = {"PHG" + (tableModel.getRowCount() + 1), 
                          "Phòng " + (tableModel.getRowCount() + 1), 
                          "Loại " + ((tableModel.getRowCount() % 2 == 0) ? "Đơn" : "Đôi"), 
                          "1"};
        tableModel.addRow(rowData);
        tinhTienDatCoc();
    }

    private void xoaPhong() {
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn ít nhất một phòng để xóa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa " + selectedRows.length + " phòng đã chọn?", 
            "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                tableModel.removeRow(selectedRows[i]);
            }
            tinhTienDatCoc();
        }
    }

    private void tinhTienDatCoc() {
        // Giả lập tính tiền đặt cọc: mỗi phòng 500,000 VND
        int soPhong = tableModel.getRowCount();
        int tienCoc = soPhong * 500000;
        lblTienDatCoc.setText("Tiền đặt cọc: " + String.format("%,d", tienCoc) + " VND");
    }

    private void capNhatThongTin() {
        // Kiểm tra dữ liệu hợp lệ
        if (!validateData()) {
            return;
        }
        
        // Lấy thông tin từ các trường nhập liệu
        String tenKhach = txtTen.getText().equals("Tên khách") ? "" : txtTen.getText();
        String sdt = txtSDT.getText().equals("Số điện thoại") ? "" : txtSDT.getText();
        String diaChi = txtDiaChi.getText().equals("Địa chỉ") ? "" : txtDiaChi.getText();
        String cmnd = txtCMND.getText().equals("Số CMND") ? "" : txtCMND.getText();
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String ngayDen = fromDate.getDate() != null ? sdf.format(fromDate.getDate()) : "";
        String ngayDi = toDate.getDate() != null ? sdf.format(toDate.getDate()) : "";
        
        // In thông tin ra console để kiểm tra (trong thực tế sẽ lưu vào CSDL)
        System.out.println("Thông tin đặt phòng:");
        System.out.println("Tên khách: " + tenKhach);
        System.out.println("SĐT: " + sdt);
        System.out.println("Địa chỉ: " + diaChi);
        System.out.println("CMND: " + cmnd);
        System.out.println("Ngày đến: " + ngayDen);
        System.out.println("Ngày đi: " + ngayDi);
        
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            System.out.println("Phòng " + (i+1) + ": " + 
                             tableModel.getValueAt(i, 0) + " - " + 
                             tableModel.getValueAt(i, 1) + " - " + 
                             tableModel.getValueAt(i, 2) + " - " + 
                             tableModel.getValueAt(i, 3) + " người");
        }
        
        JOptionPane.showMessageDialog(this, "Cập nhật thông tin đặt phòng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
    }

    private boolean validateData() {
        // Kiểm tra tên khách
        if (txtTen.getText().isEmpty() || txtTen.getText().equals("Tên khách")) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên khách", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtTen.requestFocus();
            return false;
        }
        
        // Kiểm tra số điện thoại
        String sdt = txtSDT.getText();
        if (sdt.isEmpty() || sdt.equals("Số điện thoại")) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtSDT.requestFocus();
            return false;
        }
        
        if (!sdt.matches("\\d{10,11}")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại không hợp lệ (10-11 số)", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtSDT.requestFocus();
            return false;
        }
        
        // Kiểm tra CMND
        String cmnd = txtCMND.getText();
        if (cmnd.isEmpty() || cmnd.equals("Số CMND")) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số CMND", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtCMND.requestFocus();
            return false;
        }
        
        if (!cmnd.matches("\\d{9,12}")) {
            JOptionPane.showMessageDialog(this, "Số CMND không hợp lệ (9 hoặc 12 số)", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtCMND.requestFocus();
            return false;
        }
        
        // Kiểm tra ngày
        if (fromDate.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày đến", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (toDate.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày đi", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Kiểm tra danh sách phòng
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng thêm ít nhất một phòng", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }

    private void huyThaoTac() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn hủy thao tác?\nTất cả thông tin sẽ bị xóa.", 
            "Xác nhận hủy", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Xóa toàn bộ thông tin
            txtTen.setText("Tên khách");
            txtTen.setForeground(Color.GRAY);
            txtSDT.setText("Số điện thoại");
            txtSDT.setForeground(Color.GRAY);
            txtDiaChi.setText("Địa chỉ");
            txtDiaChi.setForeground(Color.GRAY);
            txtCMND.setText("Số CMND");
            txtCMND.setForeground(Color.GRAY);
            
            fromDate.setDate(null);
            toDate.setDate(null);
            
            tableModel.setRowCount(0);
            lblTienDatCoc.setText("Tiền đặt cọc: 0 VND");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new ChinhSuaDatPhong();
        });
    }
}
