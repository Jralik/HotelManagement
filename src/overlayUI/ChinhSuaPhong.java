package overlayUI;

import dao.DAO_LoaiPhong;
import dao.DAO_Phong;
import entity.LoaiPhong;
import entity.Phong;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;

public class ChinhSuaPhong extends JFrame {

    private JTextField maPhongField, tenPhongField;
    private JComboBox<String> floorBox, typeBox, statusBox;
    private JButton saveButton, cancelButton;

    private DAO_Phong phongDAO;
    private DAO_LoaiPhong loaiPhongDAO;
    private List<LoaiPhong> dsLoaiPhong;
    private Phong phong;

    public ChinhSuaPhong(Phong phong) {
        this.phong = phong;

        try {
            phongDAO = new DAO_Phong();
            loaiPhongDAO = new DAO_LoaiPhong();
            dsLoaiPhong = loaiPhongDAO.getTatCaLoaiPhong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi kết nối CSDL: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        setTitle("");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        try {
    	    ImageIcon icon = new ImageIcon("img/logoungdung.jpg");
    	    setIconImage(icon.getImage());
    	} catch (Exception e) {
    	    e.printStackTrace();
    	}

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(0, 0, 400, 550);
        add(mainPanel);

        // Logo
        try {
            ImageIcon originalIcon = new ImageIcon("img\\nenMLN.png");
            Image scaledImage = originalIcon.getImage().getScaledInstance(400, 120, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            JLabel logoLabel = new JLabel(scaledIcon);
            logoLabel.setBounds(0, 0, 400, 120);
            mainPanel.add(logoLabel);
        } catch (Exception e) {
            JLabel logoLabel = new JLabel("Khách sạn MiLôNg");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 20));
            logoLabel.setBounds(0, 0, 400, 120);
            logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
            mainPanel.add(logoLabel);
        }

        JLabel titleLabel = new JLabel("CHỈNH SỬA THÔNG TIN PHÒNG");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setBounds(0, 130, 400, 25);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);

        JLabel maPhongLabel = new JLabel("Mã phòng");
        maPhongLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        maPhongLabel.setBounds(40, 160, 320, 20);
        mainPanel.add(maPhongLabel);

        maPhongField = new JTextField();
        maPhongField.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        maPhongField.setBounds(40, 180, 320, 25);
        maPhongField.setEditable(false);
        mainPanel.add(maPhongField);

        JLabel tenPhongLabel = new JLabel("Tên phòng");
        tenPhongLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        tenPhongLabel.setBounds(40, 210, 320, 20);
        mainPanel.add(tenPhongLabel);

        tenPhongField = new JTextField();
        tenPhongField.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        tenPhongField.setBounds(40, 230, 320, 25);
        mainPanel.add(tenPhongField);

        JLabel floorLabel = new JLabel("Số tầng");
        floorLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        floorLabel.setBounds(40, 260, 320, 20);
        mainPanel.add(floorLabel);

        floorBox = new JComboBox<>(new String[]{"1", "2", "3", "4"});
        floorBox.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        floorBox.setBounds(40, 280, 320, 25);
        mainPanel.add(floorBox);

        JLabel typeLabel = new JLabel("Loại phòng");
        typeLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        typeLabel.setBounds(40, 310, 320, 20);
        mainPanel.add(typeLabel);

        typeBox = new JComboBox<>();
        for (LoaiPhong lp : dsLoaiPhong) {
            typeBox.addItem(lp.getTenLoaiPhong());
        }
        typeBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        typeBox.setBounds(40, 330, 320, 25);
        mainPanel.add(typeBox);

        JLabel statusLabel = new JLabel("Trạng thái");
        statusLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        statusLabel.setBounds(40, 360, 320, 20);
        mainPanel.add(statusLabel);

        statusBox = new JComboBox<>(new String[]{"Đang hoạt động", "Đang Bao trì"});
        statusBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        statusBox.setBounds(40, 380, 320, 25);
        mainPanel.add(statusBox);

        saveButton = new JButton("Cập nhật");
        saveButton.setBounds(90, 430, 100, 30);
        saveButton.setFont(new Font("Arial", Font.BOLD, 13));
        saveButton.setForeground(Color.WHITE);
        saveButton.setBackground(new Color(100, 200, 150));
        saveButton.setFocusPainted(false);
        saveButton.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 1, true));
        mainPanel.add(saveButton);

        cancelButton = new JButton("Đóng");
        cancelButton.setBounds(210, 430, 100, 30);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 13));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBackground(new Color(255, 0, 0));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createLineBorder(new Color(255, 0, 0), 1, true));
        mainPanel.add(cancelButton);

        loadRoomData();
        setupEventHandlers();
    }

    private void loadRoomData() {
        maPhongField.setText(phong.getMaPhong());
        tenPhongField.setText(phong.getTenPhong());
        floorBox.setSelectedItem(String.valueOf(phong.getSoTang()));

        for (int i = 0; i < typeBox.getItemCount(); i++) {
            if (typeBox.getItemAt(i).equals(phong.getLoaiPhong().getTenLoaiPhong())) {
                typeBox.setSelectedIndex(i);
                break;
            }
        }

        statusBox.setSelectedItem(phong.getTrangThai());
    }

    private void setupEventHandlers() {
        saveButton.addActionListener(e -> {
            try {
                String maPhong = maPhongField.getText().trim();
                String tenPhong = tenPhongField.getText().trim();
                String soTang = floorBox.getSelectedItem().toString();
                String tenLoaiPhong = typeBox.getSelectedItem().toString();
                String trangThai = statusBox.getSelectedItem().toString();

                if (tenPhong.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Tên phòng không được để trống", "", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                LoaiPhong loaiPhong = null;
                for (LoaiPhong lp : dsLoaiPhong) {
                    if (lp.getTenLoaiPhong().equals(tenLoaiPhong)) {
                        loaiPhong = lp;
                        break;
                    }
                }

                if (loaiPhong == null) {
                    JOptionPane.showMessageDialog(this, "Loại phòng không hợp lệ", "", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Phong updatedPhong = new Phong(
                        maPhong,
                        tenPhong,
                        loaiPhong,
                        Integer.parseInt(soTang),
                        trangThai
                );

                boolean result = phongDAO.capNhatPhong(updatedPhong);
                if (result) {
                    JOptionPane.showMessageDialog(this, "Cập nhật thông tin phòng thành công!", "", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Cập nhật thông tin phòng thất bại", "", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi CSDL: " + ex.getMessage(), "", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số tầng không hợp lệ", "", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dispose());
    }
}
