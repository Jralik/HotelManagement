package overlayUI;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import com.toedter.calendar.JDateChooser;

public class DoiPhong extends JFrame {
    private JTextField txtCurrentRoom, txtCurrentType, txtCurrentCheckIn, txtCurrentCheckOut, txtCurrentGuests;
    private JTextField txtCurrentPrice, txtCurrentDeposit, txtCurrentDescription;
    private JTextField txtNewRoom, txtNewType, txtNewPrice, txtNewDeposit, txtAdditionalFee;
    private JTextField txtFromTime, txtToTime;
    private JTable roomTable;
    private JDateChooser fromDateChooser, toDateChooser;
    private JComboBox<String> roomTypeComboBox;
    private Map<String, Room> roomMap = new HashMap<>();
    private Room currentRoom;
    private Room selectedRoom;

    public DoiPhong() {
        initializeSampleData();

        setTitle("Đổi phòng");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 650);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(new Color(224, 220, 220));

        // Tiêu đề
        JLabel lblTitle = new JLabel("Đổi phòng", SwingConstants.CENTER);
        lblTitle.setBounds(0, 10, 950, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(0, 120, 215));
        mainPanel.add(lblTitle);

        // Panel thông tin phòng hiện tại
        JPanel currentRoomPanel = new JPanel(null);
        currentRoomPanel.setBounds(50, 50, 850, 120);
        currentRoomPanel.setBorder(new LineBorder(Color.GRAY));
        currentRoomPanel.setBackground(Color.WHITE);

        JLabel lblCurrentInfo = new JLabel("Thông tin phòng hiện tại");
        lblCurrentInfo.setBounds(10, 5, 200, 20);
        lblCurrentInfo.setFont(new Font("Arial", Font.BOLD, 14));
        currentRoomPanel.add(lblCurrentInfo);

        addLabelAndTextField(currentRoomPanel, "Tên phòng:", 10, 30, txtCurrentRoom = new JTextField(), 100, 150);
        addLabelAndTextField(currentRoomPanel, "Loại phòng:", 10, 60, txtCurrentType = new JTextField(), 100, 150);
        addLabelAndTextField(currentRoomPanel, "Giá phòng:", 10, 90, txtCurrentPrice = new JTextField(), 100, 150);
        
        // Phần ngày đến
        JLabel lblFromDate = new JLabel("Ngày đến:");
        lblFromDate.setBounds(280, 30, 70, 20);
        currentRoomPanel.add(lblFromDate);
        
        fromDateChooser = new JDateChooser();
        fromDateChooser.setBounds(360, 30, 150, 20);
        fromDateChooser.setDateFormatString("dd/MM/yyyy");
        currentRoomPanel.add(fromDateChooser);
        
        txtFromTime = new JTextField("14:00");
        txtFromTime.setBounds(560, 30, 50, 20);
        currentRoomPanel.add(txtFromTime);
        
        // Phần ngày đi
        JLabel lblToDate = new JLabel("Ngày đi:");
        lblToDate.setBounds(280, 60, 70, 20);
        currentRoomPanel.add(lblToDate);
        
        toDateChooser = new JDateChooser();
        toDateChooser.setBounds(360, 60, 150, 20);
        toDateChooser.setDateFormatString("dd/MM/yyyy");
        currentRoomPanel.add(toDateChooser);
        
        txtToTime = new JTextField("10:00");
        txtToTime.setBounds(560, 60, 50, 20);
        currentRoomPanel.add(txtToTime);
        
        addLabelAndTextField(currentRoomPanel, "Số người:", 270, 90, txtCurrentGuests = new JTextField(), 70, 50);
        addLabelAndTextField(currentRoomPanel, "Tiền cọc:", 400, 90, txtCurrentDeposit = new JTextField(), 70, 100);
        addLabelAndTextField(currentRoomPanel, "Mô tả:", 590, 90, txtCurrentDescription = new JTextField(), 50, 200);

        mainPanel.add(currentRoomPanel);

        // Panel lọc phòng
        JPanel filterPanel = new JPanel(null);
        filterPanel.setBounds(50, 180, 850, 60);
        filterPanel.setBorder(new LineBorder(Color.GRAY));
        filterPanel.setBackground(Color.WHITE);
        
        // ComboBox loại phòng
        JLabel lblRoomType = new JLabel("Loại phòng:");
        lblRoomType.setBounds(10, 20, 80, 20);
        filterPanel.add(lblRoomType);
        
        roomTypeComboBox = new JComboBox<>(new String[]{"Tất cả", "Phòng Tiêu Chuẩn", "Phòng Cao Cấp", "Phòng Hạng Sang", "Phòng Thượng Hạng"});
        roomTypeComboBox.setBounds(90, 20, 150, 20);
        filterPanel.add(roomTypeComboBox);
        
        // Các nút chức năng
        String[] buttonLabels = {"Phòng trống", "Nâng phòng", "Hạ phòng", "Chuyển phòng"};
        int x = 260;
        for (String label : buttonLabels) {
            JButton btn = new JButton(label);
            btn.setBounds(x, 20, 120, 20);
            btn.setBackground(new Color(164, 102, 165));
            btn.setForeground(Color.WHITE);
            btn.addActionListener(e -> filterRooms(label));
            filterPanel.add(btn);
            x += 130;
        }
        
        mainPanel.add(filterPanel);

        // Bảng phòng các tầng
        String[] columnNames = {"Tầng 1", "Tầng 2", "Tầng 3", "Tầng 4"};
        Object[][] data = {
            {"101 (Trống)", "201 (Đã đặt)", "301 (Đang sửa)", "401 (Trống)"},
            {"102 (Trống)", "202 (Đã đặt)", "302 (Trống)", "402 (Trống)"},
            {"103 (Trống)", "203 (Đã đặt)", "303 (Trống)", "403 (Trống)"},
            {"104 (Trống)", "204 (Đã đặt)", "304 (Trống)", "404 (Trống)"},
            {"105 (Trống)", "205 (Đã đặt)", "305 (Trống)", "405 (Trống)"}
        };
        
        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        roomTable = new JTable(model);
        roomTable.setRowHeight(30);
        roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        roomTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = roomTable.rowAtPoint(e.getPoint());
                int col = roomTable.columnAtPoint(e.getPoint());
                if (row >= 0 && col >= 0) {
                    String roomNumber = ((String)roomTable.getValueAt(row, col)).split(" ")[0];
                    selectedRoom = roomMap.get(roomNumber);
                    if (selectedRoom != null) {
                        updateNewRoomInfo();
                    }
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(roomTable);
        scrollPane.setBounds(50, 250, 850, 150);
        mainPanel.add(scrollPane);

        // Panel thông tin phòng mới
        JPanel newRoomPanel = new JPanel(null);
        newRoomPanel.setBounds(50, 410, 850, 100);
        newRoomPanel.setBorder(new LineBorder(Color.GRAY));
        newRoomPanel.setBackground(Color.WHITE);

        JLabel lblNewInfo = new JLabel("Thông tin phòng mới");
        lblNewInfo.setBounds(10, 5, 200, 20);
        lblNewInfo.setFont(new Font("Arial", Font.BOLD, 14));
        newRoomPanel.add(lblNewInfo);

        addLabelAndTextField(newRoomPanel, "Tên phòng:", 10, 30, txtNewRoom = new JTextField(), 100, 150);
        addLabelAndTextField(newRoomPanel, "Loại phòng:", 10, 60, txtNewType = new JTextField(), 100, 150);
        
        addLabelAndTextField(newRoomPanel, "Giá phòng:", 180, 30, txtNewPrice = new JTextField(), 100, 150);
        addLabelAndTextField(newRoomPanel, "Tiền cọc:", 180, 60, txtNewDeposit = new JTextField(), 100, 150);
        
        addLabelAndTextField(newRoomPanel, "Tiền phụ thu:", 550, 45, txtAdditionalFee = new JTextField(), 100, 150);

        mainPanel.add(newRoomPanel);

        // Nút Đổi phòng và Hủy
        JButton btnDoiPhong = new JButton("Đổi phòng");
        btnDoiPhong.setBounds(250, 520, 120, 40);
        btnDoiPhong.setBackground(new Color(164, 102, 165));
        btnDoiPhong.setForeground(Color.WHITE);
        
        btnDoiPhong.addActionListener(e -> {
            if (selectedRoom == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng mới", "Lỗi", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                    "Xác nhận đổi từ phòng " + currentRoom.getRoomNumber() + " sang phòng " + selectedRoom.getRoomNumber() + "?",
                    "Xác nhận đổi phòng", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                currentRoom = selectedRoom;
                updateCurrentRoomInfo();
                JOptionPane.showMessageDialog(this, "Đổi phòng thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        mainPanel.add(btnDoiPhong);

        JButton btnHuy = new JButton("Hủy");
        btnHuy.setBounds(550, 520, 120, 40);
        btnHuy.setBackground(Color.RED);
        btnHuy.setForeground(Color.WHITE);
        
        btnHuy.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(DoiPhong.this, 
                        "Bạn có chắc chắn muốn thoát?", 
                        "Xác nhận thoát", 
                        JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    dispose(); // Đóng cửa sổ hiện tại nếu người dùng chọn "Có"
                }
            }
        });

        mainPanel.add(btnHuy);

        // Thiết lập phòng hiện tại ban đầu
        currentRoom = roomMap.get("101");
        updateCurrentRoomInfo();

        add(mainPanel);
        setVisible(true);
    }

    private void addLabelAndTextField(JPanel panel, String labelText, int x, int y, JTextField textField, int labelWidth, int fieldWidth) {
        JLabel label = new JLabel(labelText);
        label.setBounds(x, y, labelWidth, 20);
        panel.add(label);
        
        textField.setBounds(x + labelWidth, y, fieldWidth, 20);
        textField.setEditable(false);
        panel.add(textField);
    }

    private void initializeSampleData() {
        // Tạo dữ liệu phòng mẫu
        roomMap.put("101", new Room("101", "Phòng Tiêu Chuẩn", "01/01/2023", "10/01/2023", 2, "Phòng view biển", 1000000, 500000));
        roomMap.put("102", new Room("102", "Phòng Tiêu Chuẩn", "", "", 0, "Phòng view biển", 1000000, 500000));
        roomMap.put("201", new Room("201", "Phòng Thượng Hạng", "02/01/2023", "12/01/2023", 3, "Phòng có ban công", 1500000, 750000));
        roomMap.put("301", new Room("301", "Phòng Hạng Sang", "", "", 0, "Đang sửa chữa", 2000000, 1000000));
        roomMap.put("401", new Room("401", "Phòng Cao Cấp", "", "", 0, "Phòng cao cấp nhất", 3000000, 1500000));
        
        // Thêm các phòng khác
        for (int i = 3; i <= 5; i++) {
            for (int j = 1; j <= 4; j++) {
                String roomNum = i + "0" + j;
                if (!roomMap.containsKey(roomNum)) {
                    String type = (i % 2 == 0) ? "Phòng Deluxe" : "Phòng Standard";
                    int price = (i % 2 == 0) ? 1500000 : 1000000;
                    int deposit = (i % 2 == 0) ? 750000 : 500000;
                    roomMap.put(roomNum, new Room(roomNum, type, "", "", 0, "", price, deposit));
                }
            }
        }
    }

    private void updateCurrentRoomInfo() {
        txtCurrentRoom.setText(generateRoomName(currentRoom.getRoomNumber()));
        txtCurrentType.setText(currentRoom.getRoomType());
        
        // Đặt ngày đến
        if (!currentRoom.getCheckInDate().isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                Date date = sdf.parse(currentRoom.getCheckInDate());
                fromDateChooser.setDate(date);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        // Đặt ngày đi
        if (!currentRoom.getCheckOutDate().isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                Date date = sdf.parse(currentRoom.getCheckOutDate());
                toDateChooser.setDate(date);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        txtCurrentGuests.setText(String.valueOf(currentRoom.getGuestCount()));
        txtCurrentDescription.setText(currentRoom.getDescription());
        txtCurrentPrice.setText(String.format("%,d VND", currentRoom.getPrice()));
        txtCurrentDeposit.setText(String.format("%,d VND", currentRoom.getDeposit()));
    }

    private String generateRoomName(String roomNumber) {
        // Tạo tên phòng theo quy tắc: T + 4 ký tự cuối của mã phòng
        if (roomNumber.length() >= 4) {
            return "T" + roomNumber.substring(roomNumber.length() - 4);
        }
        return "T" + roomNumber;
    }

    private void updateNewRoomInfo() {
        txtNewRoom.setText(generateRoomName(selectedRoom.getRoomNumber()));
        txtNewType.setText(selectedRoom.getRoomType());
        txtNewPrice.setText(String.format("%,d VND", selectedRoom.getPrice()));
        txtNewDeposit.setText(String.format("%,d VND", selectedRoom.getDeposit()));
        
        // Tính phụ thu
        int additionalFee = selectedRoom.getPrice() - currentRoom.getPrice();
        txtAdditionalFee.setText(String.format("%,d VND", additionalFee));
    }

    private void clearNewRoomInfo() {
        txtNewRoom.setText("");
        txtNewType.setText("");
        txtNewPrice.setText("");
        txtNewDeposit.setText("");
        txtAdditionalFee.setText("");
    }
    
    // Thay thế hàm filterRooms cũ bằng hàm mới sau:
    private void filterRooms(String filterType) {
        String selectedType = (String) roomTypeComboBox.getSelectedItem();
        DefaultTableModel model = (DefaultTableModel) roomTable.getModel();
        model.setRowCount(0); // Xóa dữ liệu cũ

        java.util.List<Room> filteredRooms = new java.util.ArrayList<>();
        
        for (Room room : roomMap.values()) {
            boolean match = false;

            if (filterType.equals("Phòng trống")) {
                match = room.getCheckInDate().isEmpty() && room.getCheckOutDate().isEmpty();
            } else if (filterType.equals("Nâng phòng")) {
                match = room.getPrice() > currentRoom.getPrice();
            } else if (filterType.equals("Hạ phòng")) {
                match = room.getPrice() < currentRoom.getPrice();
            } else if (filterType.equals("Chuyển phòng")) {
                match = room.getRoomType().equals(currentRoom.getRoomType()) &&
                        !room.getRoomNumber().equals(currentRoom.getRoomNumber());
            }

            // Nếu đã chọn loại phòng khác "Tất cả", kiểm tra thêm điều kiện loại
            if (match && !selectedType.equals("Tất cả")) {
                match = room.getRoomType().equals(selectedType);
            }

            if (match) {
                filteredRooms.add(room);
            }
        }

        // Chia các phòng vào 4 cột (theo tầng giả định là số đầu của mã phòng)
        int rowsNeeded = (int) Math.ceil(filteredRooms.size() / 4.0);
        for (int i = 0; i < rowsNeeded; i++) {
            Object[] row = new Object[4];
            for (int j = 0; j < 4; j++) {
                int index = i * 4 + j;
                if (index < filteredRooms.size()) {
                    Room room = filteredRooms.get(index);
                    String status = room.getCheckInDate().isEmpty() ? "Trống" : "Đã đặt";
                    row[j] = room.getRoomNumber() + " (" + status + ")";
                } else {
                    row[j] = "";
                }
            }
            model.addRow(row);
        }

        if (filteredRooms.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có phòng phù hợp!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DoiPhong());
    }

    class Room {
        private String roomNumber;
        private String roomType;
        private String checkInDate;
        private String checkOutDate;
        private int guestCount;
        private String description;
        private int price;
        private int deposit;

        public Room(String roomNumber, String roomType, String checkInDate, String checkOutDate, 
                   int guestCount, String description, int price, int deposit) {
            this.roomNumber = roomNumber;
            this.roomType = roomType;
            this.checkInDate = checkInDate;
            this.checkOutDate = checkOutDate;
            this.guestCount = guestCount;
            this.description = description;
            this.price = price;
            this.deposit = deposit;
        }

        public String getRoomNumber() { return roomNumber; }
        public String getRoomType() { return roomType; }
        public String getCheckInDate() { return checkInDate; }
        public String getCheckOutDate() { return checkOutDate; }
        public int getGuestCount() { return guestCount; }
        public String getDescription() { return description; }
        public int getPrice() { return price; }
        public int getDeposit() { return deposit; }
    }
}