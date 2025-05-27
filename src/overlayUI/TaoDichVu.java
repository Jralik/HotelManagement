package overlayUI;

import javax.swing.*;

import connectDB.ConnectDB;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.imageio.ImageIO;
import dao.*;
import entity.DichVu;
import overlayUI.*;

public class TaoDichVu extends JFrame {

    private JTextField maDichVuTextField, tenDichVuTextField, giaDichVuTextField;
    private JTextArea moTaTextArea;
    private JButton taoButton, dongButton;
    private JLabel imageLabel;

    public TaoDichVu() {
        setTitle("");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(400, 550);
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

        // Màu nền
        Color backgroundColor = new Color(240, 240, 240);
        getContentPane().setBackground(backgroundColor);

        // Thêm hình ảnh logo
        try {
            File imageFile = new File("img/logodau.jpg");
            Image image = ImageIO.read(imageFile).getScaledInstance(400, 120, Image.SCALE_SMOOTH);
            ImageIcon imageIcon = new ImageIcon(image);
            imageLabel = new JLabel(imageIcon);
            imageLabel.setBounds(0, 0, 400, 120);
            add(imageLabel);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh logo", "", JOptionPane.ERROR_MESSAGE);
        }

        // Label tiêu đề
        JLabel titleLabel = new JLabel("TẠO DỊCH VỤ");
        titleLabel.setBounds(130, 130, 150, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel);

        // Mã Dịch Vụ (tự động phát sinh nhưng hiển thị trong ô input)
        JLabel maDichVuLabel = new JLabel("Mã Dịch Vụ:");
        maDichVuLabel.setBounds(20, 160, 350, 20);
        add(maDichVuLabel);
        
        maDichVuTextField = new JTextField(generateMaDichVu());
        maDichVuTextField.setBounds(20, 180, 350, 25);
        maDichVuTextField.setEditable(false); // Không cho chỉnh sửa
        maDichVuTextField.setBackground(Color.WHITE);
        add(maDichVuTextField);

        // Tên Dịch Vụ
        JLabel tenDichVuLabel = new JLabel("Tên Dịch Vụ (bắt buộc):");
        tenDichVuLabel.setBounds(20, 210, 350, 20);
        add(tenDichVuLabel);
        tenDichVuTextField = new JTextField();
        tenDichVuTextField.setBounds(20, 230, 350, 25);
        add(tenDichVuTextField);

        // Giá Dịch Vụ
        JLabel giaDichVuLabel = new JLabel("Giá Dịch Vụ (>= 0):");
        giaDichVuLabel.setBounds(20, 260, 350, 20);
        add(giaDichVuLabel);
        giaDichVuTextField = new JTextField();
        giaDichVuTextField.setBounds(20, 280, 350, 25);
        add(giaDichVuTextField);

        // Mô Tả
        JLabel moTaLabel = new JLabel("Mô Tả:");
        moTaLabel.setBounds(20, 310, 350, 20);
        add(moTaLabel);
        moTaTextArea = new JTextArea();
        moTaTextArea.setLineWrap(true);
        moTaTextArea.setWrapStyleWord(true);
        JScrollPane moTaScrollPane = new JScrollPane(moTaTextArea);
        moTaScrollPane.setBounds(20, 330, 350, 80);
        add(moTaScrollPane);


        // Button Tạo
        taoButton = new JButton("Tạo Dịch Vụ");
        taoButton.setBounds(50, 440, 140, 40);
        taoButton.setBackground(new Color(50, 205, 50)); // Màu xanh lá
        taoButton.setForeground(Color.WHITE);
        taoButton.setFont(new Font("Arial", Font.BOLD, 14));
        taoButton.setFocusPainted(false);
        add(taoButton);

        // Button Đóng
        dongButton = new JButton("Đóng");
        dongButton.setBounds(210, 440, 140, 40);
        dongButton.setBackground(new Color(255, 0, 0)); // Màu đỏ
        dongButton.setForeground(Color.WHITE);
        dongButton.setFont(new Font("Arial", Font.BOLD, 14));
        dongButton.setFocusPainted(false);
        add(dongButton);

        // Xử lý sự kiện
        dongButton.addActionListener(e -> dispose());

     // Button "Tạo Dịch Vụ"
        taoButton.addActionListener(e -> {
            try {
                String maDV = maDichVuTextField.getText();
                String tenDV = tenDichVuTextField.getText().trim();
                String giaDVText = giaDichVuTextField.getText().trim();
                String moTa = moTaTextArea.getText().trim();

                // Validate
                if (tenDV.isEmpty()) {
                    throw new Exception("Tên dịch vụ không được để trống");
                }

                if (moTa.isEmpty()) {
                    throw new Exception("Mô tả không được để trống");
                }

                if (giaDVText.isEmpty()) {
                    throw new Exception("Giá dịch vụ không được để trống");
                }

                double giaDV;
                try {
                    giaDV = Double.parseDouble(giaDVText);
                    if (giaDV < 0) {
                        throw new Exception("Giá dịch vụ phải lớn hơn 0");
                    }
                } catch (NumberFormatException ex) {
                    throw new Exception("Giá dịch vụ phải là số");
                }



                // Tạo đối tượng DichVu
                DichVu dv = new DichVu(maDV, tenDV, giaDV, moTa, true);

                // Gọi DAO để thêm vào DB
                DAO_DichVu dao = new DAO_DichVu();
                boolean thanhCong = dao.themDichVu(dv);

                if (thanhCong) {
                    JOptionPane.showMessageDialog(this, "Tạo dịch vụ thành công!", "", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    maDichVuTextField.setText(generateMaDichVu());
                } else {
                    throw new Exception("Tạo dịch vụ thất bại!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

    }
    private String generateMaDichVu() {
        DAO_DichVu dao = new DAO_DichVu();
        int soLuongHienTai = dao.demSoLuongDichVu(); 
        int stt = soLuongHienTai + 1; 
        return String.format("DV%03d", stt); 
    }

}