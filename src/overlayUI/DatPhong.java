package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.border.Border;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.net.URI;
import java.util.Calendar;
import java.util.Date;


public class DatPhong extends JFrame {
    public DatPhong() {
        setTitle("Đặt phòng");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setVisible(true);

        JLabel title = new JLabel("ĐẶT PHÒNG", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(0, 10, 950, 30);
        add(title);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.LIGHT_GRAY);
        mainPanel.setBounds(30, 50, 890, 520);
        add(mainPanel);

        // Thông tin phòng
        JLabel infoRoomLabel = new JLabel("Thông tin phòng");
        infoRoomLabel.setBounds(20, 10, 150, 20);
        infoRoomLabel.setFont(new Font("Arial", Font.BOLD, 14));
        mainPanel.add(infoRoomLabel);

        // Tạo viền màu tím
        Border purpleBorder = BorderFactory.createLineBorder(new Color(128, 0, 128), 2);

        // Label "Từ ngày"
        JLabel fromLabel = new JLabel("Date");
        fromLabel.setBounds(30, 30, 30, 15);
        fromLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        fromLabel.setBackground(Color.WHITE);
        fromLabel.setOpaque(true);
        fromLabel.setForeground(Color.GRAY);
        mainPanel.add(fromLabel);

        // DateChooser từ ngày
        JDateChooser fromDate = new JDateChooser();
        fromDate.setBounds(20, 40, 150, 30);
        fromDate.setLocale(Locale.getDefault());
        fromDate.setDateFormatString("dd/MM/yyyy");
        fromDate.setBorder(purpleBorder);
        mainPanel.add(fromDate);

        // Label thời gian dưới "Từ ngày"
        JTextField fromTimeField = new JTextField("2h00p");
        fromTimeField.setBounds(25, 75, 140, 20);
        fromTimeField.setFont(new Font("Arial", Font.PLAIN, 11));
        fromTimeField.setForeground(Color.GRAY);
        mainPanel.add(fromTimeField);

        // Label "To" ở giữa
        JLabel toTextLabel = new JLabel("To");
        toTextLabel.setBounds(180, 42, 20, 20);
        mainPanel.add(toTextLabel);

        // Label "Đến ngày"
        JLabel toLabel = new JLabel("Date");
        toLabel.setBounds(210, 30, 30, 15);
        toLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        toLabel.setBackground(Color.WHITE);
        toLabel.setOpaque(true);
        toLabel.setForeground(Color.GRAY);
        mainPanel.add(toLabel);

        // DateChooser đến ngày
        JDateChooser toDate = new JDateChooser();
        toDate.setBounds(200, 40, 150, 30);
        toDate.setLocale(Locale.getDefault());
        toDate.setDateFormatString("dd/MM/yyyy");
        toDate.setBorder(purpleBorder);
        mainPanel.add(toDate);

        // Label thời gian dưới "Đến ngày"
        JTextField toTimeField = new JTextField("10h00p am");
        toTimeField.setBounds(205, 75, 140, 20);
        toTimeField.setFont(new Font("Arial", Font.PLAIN, 11));
        toTimeField.setForeground(Color.GRAY);
        mainPanel.add(toTimeField);
        
        // Định dạng giờ phút (24h)
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH'h'mm'p'");

        fromDate.getDateEditor().addPropertyChangeListener("date", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                Date selectedDate = fromDate.getDate();
                if (selectedDate != null) {
                    // Gộp giờ hiện tại vào ngày đã chọn
                    Calendar cal = Calendar.getInstance();
                    Calendar selectedCal = Calendar.getInstance();
                    selectedCal.setTime(selectedDate);

                    // Gán lại giờ phút hiện tại vào selectedDate
                    selectedCal.set(Calendar.HOUR_OF_DAY, cal.get(Calendar.HOUR_OF_DAY));
                    selectedCal.set(Calendar.MINUTE, cal.get(Calendar.MINUTE));

                    fromDate.setDate(selectedCal.getTime());

                    // Cập nhật text
                    fromTimeField.setText(new SimpleDateFormat("HH'h'mm'p'").format(selectedCal.getTime()));
                }
            }
        });

        // Lấy ngày hiện tại
        Date today = new Date();

        // Không cho chọn ngày trong quá khứ
        fromDate.setMinSelectableDate(today);
        toDate.setMinSelectableDate(today);
        
        fromDate.getDateEditor().addPropertyChangeListener("date", evt -> {
            Date from = fromDate.getDate();
            if (from != null) {
                Calendar cal = Calendar.getInstance();
                cal.setTime(from);
                cal.add(Calendar.DATE, 1); // ít nhất 1 ngày sau fromDate
                toDate.setMinSelectableDate(cal.getTime());
            }
        });

        JLabel soNguoiLabel = new JLabel("Số Người:");
        soNguoiLabel.setBounds(400, 30, 80, 20);
        mainPanel.add(soNguoiLabel);

        // Thêm giá trị rỗng vào đầu danh sách để khi chạy mặc định không chọn gì
        String[] soNguoiOptions = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        JComboBox<String> soNguoiCombo = new JComboBox<>(soNguoiOptions);
        soNguoiCombo.setEditable(true); // Cho phép nhập tay
        soNguoiCombo.setBounds(470, 50, 100, 30);
        mainPanel.add(soNguoiCombo);

     // Label "Mô Tả"
        JLabel moTaLabel = new JLabel("Mô Tả:");
        moTaLabel.setBounds(580, 25, 100, 20);
        mainPanel.add(moTaLabel);

        // Tạo JTextArea
        JTextArea moTa = new JTextArea();
        moTa.setLineWrap(true);
        moTa.setWrapStyleWord(true);
        moTa.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Gợi ý mô tả
        String[] suggestions = {
            "Khách muốn phòng gần cửa sổ",
            "Yêu cầu thêm giường phụ",
            "Khách lưu trú dài hạn",
            "Không hút thuốc",
            "Check-in trễ sau 22h"
        };

        // Menu gợi ý
        JPopupMenu suggestionMenu = new JPopupMenu();

        // Hàm cập nhật gợi ý dựa trên nội dung đang gõ
        Runnable updateSuggestions = () -> {
            String text = moTa.getText().toLowerCase().trim();
            suggestionMenu.setVisible(false);
            suggestionMenu.removeAll();

            if (text.isEmpty()) return;

            for (String suggest : suggestions) {
                if (suggest.toLowerCase().startsWith(text)) {
                    JMenuItem item = new JMenuItem(suggest);
                    item.addActionListener(e -> {
                        String currentText = moTa.getText().trim();
                        if (!currentText.isEmpty()) {
                            if (!currentText.endsWith(",")) currentText += ", ";
                            moTa.setText(currentText + suggest);
                        } else {
                            moTa.setText(suggest);
                        }
                        suggestionMenu.setVisible(false);
                    });
                    suggestionMenu.add(item);
                }
            }

            if (suggestionMenu.getComponentCount() > 0) {
                try {
                    Rectangle caretCoords = moTa.modelToView(moTa.getCaretPosition());
                    suggestionMenu.show(moTa, caretCoords.x, caretCoords.y + 20);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        };

        // Lắng nghe khi người dùng gõ
        moTa.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                SwingUtilities.invokeLater(updateSuggestions);
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                SwingUtilities.invokeLater(updateSuggestions);
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {}
        });

        // Hiện menu khi bấm phải chuột vào ô mô tả (giữ nguyên logic cũ)
        moTa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                if (e.isPopupTrigger()) showMenu(e);
            }
            public void mouseReleased(java.awt.event.MouseEvent e) {
                if (e.isPopupTrigger()) showMenu(e);
            }
            private void showMenu(java.awt.event.MouseEvent e) {
                suggestionMenu.setVisible(false);
                suggestionMenu.removeAll();
                for (String suggest : suggestions) {
                    JMenuItem item = new JMenuItem(suggest);
                    item.addActionListener(ae -> {
                        String currentText = moTa.getText().trim();
                        if (!currentText.isEmpty()) {
                            if (!currentText.endsWith(",")) currentText += ", ";
                            moTa.setText(currentText + suggest);
                        } else {
                            moTa.setText(suggest);
                        }
                        suggestionMenu.setVisible(false);
                    });
                    suggestionMenu.add(item);
                }
                suggestionMenu.show(e.getComponent(), e.getX(), e.getY());
            }
        });

        // Bọc trong JScrollPane
        JScrollPane moTaScroll = new JScrollPane(moTa);
        moTaScroll.setBounds(580, 50, 270, 60);
        mainPanel.add(moTaScroll);


        JLabel phongTrongLabel = new JLabel("Phòng trống");
        phongTrongLabel.setForeground(Color.BLUE);
        phongTrongLabel.setBounds(20, 90, 100, 30);
        mainPanel.add(phongTrongLabel);

        JComboBox<String> loaiPhong = new JComboBox<>(new String[] {"Tất cả", "Phòng Tiêu Chuẩn", "Phong Cao Cấp", "Phòng Hạng Sang", "Phòng Thượng Hạng"});
        loaiPhong.setBounds(20, 120, 150, 30);
        mainPanel.add(loaiPhong);

     // Font và màu sắc
        Font buttonFont = new Font("Arial", Font.BOLD, 13);
        Color mainColor = new Color(150, 100, 170);
        Color hoverColor = new Color(170, 120, 190);

        // Nút Thêm phòng
        JButton btnThem = new JButton("Thêm phòng");
        btnThem.setBounds(190, 120, 130, 35);
        btnThem.setFont(buttonFont);
        btnThem.setForeground(Color.WHITE);
        btnThem.setBackground(mainColor);
        btnThem.setFocusPainted(false);
        btnThem.setBorder(BorderFactory.createLineBorder(mainColor, 1, true));
        mainPanel.add(btnThem);
        

        // Nút Xóa phòng
        JButton btnXoa = new JButton("Xóa phòng");
        btnXoa.setBounds(330, 120, 130, 35);
        btnXoa.setFont(buttonFont);
        btnXoa.setForeground(Color.WHITE);
        btnXoa.setBackground(mainColor);
        btnXoa.setFocusPainted(false);
        btnXoa.setBorder(BorderFactory.createLineBorder(mainColor, 1, true));
        mainPanel.add(btnXoa);

        // Hiệu ứng hover
        MouseAdapter hoverEffect = new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                e.getComponent().setBackground(hoverColor);
            }

            public void mouseExited(MouseEvent e) {
                e.getComponent().setBackground(mainColor);
            }
        };
        btnThem.addMouseListener(hoverEffect);
        btnXoa.addMouseListener(hoverEffect);


        String[] columnNames = { "Tên phòng", "Loại phòng", "Số người tối đa", "Giá phòng" };
     // Thêm vào trước hoặc sau khi tạo tblPhongTrong
        Object[][] allPhongTrongData = {
            { "P101", "Phòng Tiêu Chuẩn", 2, "500.000đ" },
            { "P202", "Phòng Cao Cấp", 4, "900.000đ" },
            { "P303", "Phòng Thượng Hạng", 3, "1.200.000đ" }
        };
        DefaultTableModel phongTrongModel = new DefaultTableModel(allPhongTrongData, columnNames);
        JTable tblPhongTrong = new JTable(phongTrongModel);
        JScrollPane scrollPhongTrong = new JScrollPane(tblPhongTrong);
        scrollPhongTrong.setBounds(20, 160, 440, 100);
        mainPanel.add(scrollPhongTrong);

        JLabel phongDaChonLabel = new JLabel("Phòng đã chọn");
        phongDaChonLabel.setForeground(Color.BLUE);
        phongDaChonLabel.setBounds(500, 120, 150, 30);
        mainPanel.add(phongDaChonLabel);

        String[] chonColumnNames = {"Tên phòng", "Loại phòng", "Số người", "Ngày đến", "Ngày đi"};
        DefaultTableModel chonModel = new DefaultTableModel(chonColumnNames, 0);
        JTable tblPhongChon = new JTable(chonModel);
        JScrollPane scrollPhongChon = new JScrollPane(tblPhongChon);
        scrollPhongChon.setBounds(500, 160, 360, 100);
        mainPanel.add(scrollPhongChon);
        
        loaiPhong.addActionListener(e -> {
            String selectedLoaiPhong = loaiPhong.getSelectedItem().toString();
            DefaultTableModel model = (DefaultTableModel) tblPhongTrong.getModel();
            
            // Xóa dữ liệu hiện tại
            model.setRowCount(0);

            // Lọc dữ liệu
            for (Object[] row : allPhongTrongData) {
                String loai = row[1].toString();
                if (selectedLoaiPhong.equals("Tất cả") || loai.equalsIgnoreCase(selectedLoaiPhong)) {
                    model.addRow(row);
                }
            }
        });
        
        btnThem.addActionListener(e -> {
            int selectedRow = tblPhongTrong.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn một phòng trong danh sách!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String tenPhong = tblPhongTrong.getValueAt(selectedRow, 0).toString();
            String loaiPhongChon = tblPhongTrong.getValueAt(selectedRow, 1).toString();

            // ✅ Lấy số người từ combo
            String soNguoiStr = soNguoiCombo.getSelectedItem() != null ? soNguoiCombo.getSelectedItem().toString() : "";
            int soNguoiDat;
            try {
                soNguoiDat = Integer.parseInt(soNguoiStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số người không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // ✅ Kiểm tra số người tối đa của phòng
            Object soNguoiToiDaObj = tblPhongTrong.getValueAt(selectedRow, 2);
            int soNguoiToiDa = Integer.parseInt(soNguoiToiDaObj.toString());
            if (soNguoiDat > soNguoiToiDa) {
                JOptionPane.showMessageDialog(this, "Số người vượt quá giới hạn phòng (" + soNguoiToiDa + " người).", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // ✅ Ngày đến và đi
            Date ngayDen = fromDate.getDate();
            Date ngayDi = toDate.getDate();

            if (ngayDen == null || ngayDi == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày đến và ngày đi!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String ngayDenStr = sdf.format(ngayDen);
            String ngayDiStr = sdf.format(ngayDi);

            // ✅ Thêm vào bảng phòng chọn
            DefaultTableModel model = (DefaultTableModel) tblPhongChon.getModel();
            model.addRow(new Object[] { tenPhong, loaiPhongChon, soNguoiDat, ngayDenStr, ngayDiStr });

            JOptionPane.showMessageDialog(this, "Đã thêm phòng vào danh sách đặt!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        });
        
        btnXoa.addActionListener(e -> {
            int selectedRow = tblPhongChon.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng cần xoá trong danh sách!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xoá phòng này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                DefaultTableModel model = (DefaultTableModel) tblPhongChon.getModel();
                model.removeRow(selectedRow);
                JOptionPane.showMessageDialog(this, "Đã xoá phòng khỏi danh sách đặt!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        

        // 1. Label khởi tạo
        JLabel tienDatCoc = new JLabel("Tiền đặt cọc: ");
        tienDatCoc.setForeground(Color.BLUE);
        tienDatCoc.setBounds(500, 270, 200, 30);
        mainPanel.add(tienDatCoc);

        // 2. Sự kiện chọn phòng
        tblPhongTrong.getSelectionModel().addListSelectionListener((ListSelectionListener) new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
            	btnThem.addActionListener((ActionListener) new ActionListener() {
            	    @Override
            	    public void actionPerformed(ActionEvent e) {
            	        int selectedRow = tblPhongTrong.getSelectedRow();
            	        if (selectedRow != -1) {
            	            String giaStr = tblPhongTrong.getValueAt(selectedRow, 3).toString(); // Cột Giá
            	            giaStr = giaStr.replace(".", "").replace("đ", "").trim();
            	            try {
            	                int gia = Integer.parseInt(giaStr);
            	                int datCoc = gia / 2;
            	                String formatted = String.format("%,d", datCoc).replace(",", ".");
            	                tienDatCoc.setText("Tiền đặt cọc: " + formatted + " VND");
            	            } catch (NumberFormatException ex) {
            	                tienDatCoc.setText("Tiền đặt cọc: Không xác định");
            	            }
            	        }
            	        
            	        // Các thao tác thêm phòng hoặc xử lý khác của bạn ở đây...
            	    }
            	});
            }
        });
        
        btnXoa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = tblPhongTrong.getSelectedRow();
                if (selectedRow != -1) {
                    DefaultTableModel model = (DefaultTableModel) tblPhongTrong.getModel();
                    model.removeRow(selectedRow);
                }

                // Sau khi xóa, cập nhật lại tiền đặt cọc
                int newSelectedRow = tblPhongTrong.getSelectedRow();
                if (newSelectedRow != -1) {
                    // Có dòng khác được chọn tự động => cập nhật tiền đặt cọc mới
                    String giaStr = tblPhongTrong.getValueAt(newSelectedRow, 3).toString();
                    giaStr = giaStr.replace(".", "").replace("đ", "").trim();
                    try {
                        int gia = Integer.parseInt(giaStr);
                        int datCoc = gia / 2;
                        String formatted = String.format("%,d", datCoc).replace(",", ".");
                        tienDatCoc.setText("Tiền đặt cọc: " + formatted + " VND");
                    } catch (NumberFormatException ex) {
                        tienDatCoc.setText("Tiền đặt cọc: Không xác định");
                    }
                } else {
                    // Không còn dòng nào được chọn
                    tienDatCoc.setText("Tiền đặt cọc: ...VND");
                }
            }
        });

        // Thông tin khách
        JLabel infoKhach = new JLabel("Thông tin khách hàng");
        infoKhach.setBounds(20, 290, 150, 30);
        infoKhach.setFont(new Font("Arial", Font.BOLD, 14));
        mainPanel.add(infoKhach);

     // Resize icon nếu cần
        ImageIcon rawIcon = new ImageIcon("img\\kinhlup.png");
        Image scaledImage = rawIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        // Panel cha chứa icon + text field
        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setBounds(20, 320, 300, 30);
        textPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        textPanel.setBackground(Color.WHITE);

        // Label chứa icon kính lúp
        JLabel searchIconLabel = new JLabel(scaledIcon);
        searchIconLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5)); // Padding icon
        searchIconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        searchIconLabel.setVerticalAlignment(SwingConstants.CENTER);

        // JTextField cho số CCCD
        JTextField soCCCD = new JTextField("Mã Khách Hàng");
        soCCCD.setForeground(Color.GRAY);
        soCCCD.setBorder(null);
        soCCCD.setBackground(Color.WHITE);
        soCCCD.setPreferredSize(new Dimension(270, 30)); // Chiều rộng hợp lý
        
     // Placeholder gốc
        String placeholder = "Mã Khách Hàng";

        // Focus listener để xử lý placeholder
        soCCCD.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                // Nếu đang là placeholder thì xóa và đổi màu text, đồng thời bôi đen
                if (soCCCD.getText().equals(placeholder)) {
                    soCCCD.setText("");
                    soCCCD.setForeground(Color.BLACK);
                }
                SwingUtilities.invokeLater(() -> soCCCD.selectAll()); // Bôi đen
            }

            @Override
            public void focusLost(FocusEvent e) {
                // Nếu không có gì trong ô thì khôi phục placeholder
                if (soCCCD.getText().trim().isEmpty()) {
                    soCCCD.setText(placeholder);
                    soCCCD.setForeground(Color.GRAY);
                }
            }
        });

        // Thêm icon và text vào panel
        textPanel.add(searchIconLabel, BorderLayout.WEST);
        textPanel.add(soCCCD, BorderLayout.CENTER);

        // Thêm vào main panel
        mainPanel.add(textPanel);

        int startX = 130;
        int startY = 360;
        int gap = 40;
        int fieldWidth = 250;
        int fieldHeight = 30;
        int iconSize = 24;
        int lineSpacing = 50; // khoảng cách giữa 2 dòng

        // ==== ICONS ====
        // Tên khách
        ImageIcon iconTen = new ImageIcon("img\\icon.png");
        ImageIcon resizedIconTen = new ImageIcon(iconTen.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));

        // Số điện thoại
        ImageIcon iconPhone = new ImageIcon("img\\phone.png");
        ImageIcon resizedIconPhone = new ImageIcon(iconPhone.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));

        // Địa chỉ
        ImageIcon iconDiaChi = new ImageIcon("img\\diaChi.png");
        ImageIcon resizedIconDiaChi = new ImageIcon(iconDiaChi.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));

        // CMND
        ImageIcon iconCMND = new ImageIcon("img\\cmnd.png");
        ImageIcon resizedIconCMND = new ImageIcon(iconCMND.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));

        // ==== DÒNG 1 ====
        // Icon "Tên khách"
        JLabel iconLabelTen = new JLabel(resizedIconTen);
        iconLabelTen.setBounds(startX - 35, startY, 30, 30);
        mainPanel.add(iconLabelTen);

        // TextField "Tên khách"
        JTextField tenKhach = new JTextField();
     	tenKhach.setBounds(startX, startY, fieldWidth, fieldHeight);
     	setupPlaceholder(tenKhach, "Tên khách");
     	mainPanel.add(tenKhach);

     	// Icon "Số điện thoại"
     	JLabel iconLabelSDT = new JLabel(resizedIconPhone);
     	iconLabelSDT.setBounds(startX + fieldWidth + gap - 35, startY, 30, 30);
     	mainPanel.add(iconLabelSDT);

     	// TextField "Số điện thoại"
     	JTextField sdt = new JTextField();
     	sdt.setBounds(startX + fieldWidth + gap, startY, fieldWidth, fieldHeight);
     	setupPlaceholder(sdt, "Số điện thoại");
     	mainPanel.add(sdt);

     	// ==== DÒNG 2 ====
     	// Icon "Địa chỉ"
     	JLabel iconLabelDiaChi = new JLabel(resizedIconDiaChi);
     	iconLabelDiaChi.setBounds(startX - 35, startY + lineSpacing, 30, 30);
     	mainPanel.add(iconLabelDiaChi);

     	// TextField "Địa chỉ"
     	JTextField diaChi = new JTextField();
     	diaChi.setBounds(startX, startY + lineSpacing, fieldWidth, fieldHeight);
     	setupPlaceholder(diaChi, "Địa chỉ");
     	mainPanel.add(diaChi);

        
        iconLabelDiaChi.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Đổi chuột thành tay
        iconLabelDiaChi.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    // Mở Google Maps (ở Việt Nam)
                    Desktop.getDesktop().browse(new URI("https://www.google.com/maps"));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Icon "Số CMND"
        JLabel iconLabelCMND = new JLabel(resizedIconCMND);
        iconLabelCMND.setBounds(startX + fieldWidth + gap - 35, startY + lineSpacing, 30, 30);
        mainPanel.add(iconLabelCMND);

        // TextField "Số CMND"
        JTextField soCMND = new JTextField("Số CMND_Visa");
        soCMND.setBounds(startX + fieldWidth + gap, startY + lineSpacing, fieldWidth, fieldHeight);
        setupPlaceholder(soCMND, "Số CMND_Visa");
        mainPanel.add(soCMND);

        JButton btnDat = new JButton("Đặt phòng");
        btnDat.setBounds(300, 480, 120, 35);
        btnDat.setBackground(new Color(0, 200, 0));
        btnDat.setForeground(Color.WHITE);
        mainPanel.add(btnDat);

        JButton btnHuy = new JButton("Hủy");
        btnHuy.setBounds(450, 480, 100, 35);
        btnHuy.setBackground(Color.RED);
        btnHuy.setForeground(Color.WHITE);
        mainPanel.add(btnHuy);
        
        // Sự kiện nút Đặt phòng
        btnDat.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
             // Kiểm tra ngày đến và ngày đi
                if (fromDate.getDate() == null || toDate.getDate() == null) {
                    JOptionPane.showMessageDialog(mainPanel, "Vui lòng chọn ngày đến và ngày đi.");
                    return;
                }

                // Kiểm tra ngày đến không được sau ngày đi
                if (fromDate.getDate().after(toDate.getDate())) {
                    JOptionPane.showMessageDialog(mainPanel, "Ngày đến không thể sau ngày đi.");
                    return;
                }

                // Kiểm tra phòng đã chọn
                int selectedRow = tblPhongTrong.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(mainPanel, "Vui lòng chọn một phòng.");
                    return;
                }

                // Kiểm tra tên khách
                String ten = tenKhach.getText().trim();
                if (ten.isEmpty()) {
                    JOptionPane.showMessageDialog(mainPanel, "Tên khách hàng không được để trống.");
                    return;
                }

                // Kiểm tra số điện thoại
                String sdtText = sdt.getText().trim();
                if (sdtText.length() != 10 || 
                    !(sdtText.startsWith("03") || sdtText.startsWith("05") || 
                      sdtText.startsWith("07") || sdtText.startsWith("08") || sdtText.startsWith("09"))) {
                    JOptionPane.showMessageDialog(mainPanel, "Số điện thoại phải có 10 ký tự và bắt đầu bằng các đầu số 03, 05, 07, 08, hoặc 09.");
                    return;
                }

                // Kiểm tra địa chỉ
                String diachi = diaChi.getText().trim();
                if (diachi.isEmpty()) {
                    JOptionPane.showMessageDialog(mainPanel, "Địa chỉ không được để trống.");
                    return;
                }

                // Kiểm tra số CMND/CCCD
                String cmnd = soCMND.getText().trim();
                if (cmnd.isEmpty()) {
                    JOptionPane.showMessageDialog(mainPanel, "Số CMND/CCCD không được để trống.");
                    return;
                }

                // Nếu tất cả đều hợp lệ
                JOptionPane.showMessageDialog(mainPanel, "Đặt phòng thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Sự kiện nút Hủy
        btnHuy.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Thoát giao diện (đóng cửa sổ chứa mainPanel)
                Window window = SwingUtilities.getWindowAncestor(mainPanel);
                if (window != null) {
                    window.dispose();
                }
            }
        });

    }
    
    private void setupPlaceholder(JTextField textField, String placeholder) {
        textField.setText(placeholder);

        textField.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.selectAll(); // Bôi đen khi click
                }
            }
        });

        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().trim().isEmpty()) {
                    textField.setText(placeholder); // Trả lại gợi ý nếu để trống
                }
            }
        });
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DatPhong());
    }
}



