package overlayUI;

import javax.swing.*;

import dao.DAO_KhuyenMai;
import entity.KhuyenMai;
import gui.QuanLyKhuyenMai;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

import javax.imageio.ImageIO;

public class TaoKhuyenMai extends JFrame {

    private JLabel maKhuyenMaiLabel; // Chỉ hiển thị mã khuyến mãi
    private JTextField tenKhuyenMaiTextField, phanTramGiamTextField;
    private JTextArea moTaTextArea;
    private JButton taoButton, dongButton;
    private JLabel imageLabel;
    private JComboBox<String> trangThaiComboBox;
    private boolean saved = false;
    private DAO_KhuyenMai daoKhuyenMai;
    private QuanLyKhuyenMai parentPanel;
    

    public TaoKhuyenMai(QuanLyKhuyenMai parent) {
        this.parentPanel = parent;

    	daoKhuyenMai = new DAO_KhuyenMai();
        setTitle("");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(400, 600); // Giảm chiều cao do bỏ 1 dòng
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
            JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh logo", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        // Label tiêu đề
        JLabel titleLabel = new JLabel("TẠO KHUYẾN MÃI");
        titleLabel.setBounds(130, 130, 150, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel);

        // Mã Khuyến Mãi (chỉ hiển thị text thông thường)
        JLabel maKhuyenMaiTextLabel = new JLabel("Mã khuyến mãi");
        maKhuyenMaiTextLabel.setBounds(20, 160, 350, 20);
        add(maKhuyenMaiTextLabel);
        
        maKhuyenMaiLabel = new JLabel(daoKhuyenMai.generateMaKhuyenMai());
        maKhuyenMaiLabel.setBounds(20, 180, 350, 20);
        maKhuyenMaiLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(maKhuyenMaiLabel);

        // Tên Khuyến Mãi
        JLabel tenKhuyenMaiLabel = new JLabel("Tên Khuyến Mãi (bắt buộc):");
        tenKhuyenMaiLabel.setBounds(20, 210, 350, 20);
        add(tenKhuyenMaiLabel);
        tenKhuyenMaiTextField = new JTextField();
        tenKhuyenMaiTextField.setBounds(20, 230, 350, 25);
        add(tenKhuyenMaiTextField);

        // Phần Trăm Giảm
        JLabel phanTramGiamLabel = new JLabel("Phần Trăm Giảm (0-100%):");
        phanTramGiamLabel.setBounds(20, 260, 350, 20);
        add(phanTramGiamLabel);
        phanTramGiamTextField = new JTextField();
        phanTramGiamTextField.setBounds(20, 280, 350, 25);
        add(phanTramGiamTextField);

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

        // Trạng Thái
        JLabel trangThaiLabel = new JLabel("Trạng Thái:");
        trangThaiLabel.setBounds(20, 420, 350, 20);
        add(trangThaiLabel);
        
        String[] trangThaiOptions = {"Đang áp dụng", "Ngừng áp dụng"};
        trangThaiComboBox = new JComboBox<>(trangThaiOptions);
        trangThaiComboBox.setBounds(20, 440, 350, 25);
        add(trangThaiComboBox);

        // Button Tạo
        taoButton = new JButton("Tạo Khuyến Mãi");
        taoButton.setBounds(50, 480, 140, 40);
        taoButton.setBackground(new Color(50, 205, 50)); // Màu xanh lá
        taoButton.setForeground(Color.WHITE);
        taoButton.setFont(new Font("Arial", Font.BOLD, 12));
        taoButton.setFocusPainted(false);
        add(taoButton);

        // Button Đóng
        dongButton = new JButton("Đóng");
        dongButton.setBounds(210, 480, 140, 40);
        dongButton.setBackground(new Color(255, 0, 0)); // Màu đỏ
        dongButton.setForeground(Color.WHITE);
        dongButton.setFont(new Font("Arial", Font.BOLD, 12));
        dongButton.setFocusPainted(false);
        add(dongButton);

        // Xử lý sự kiện
        dongButton.addActionListener(e -> dispose());

        taoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String maKM = maKhuyenMaiLabel.getText();
                    String tenKM = tenKhuyenMaiTextField.getText().trim();
                    String phanTramGiamText = phanTramGiamTextField.getText().trim();
                    String moTa = moTaTextArea.getText().trim();
                    String trangThai = trangThaiComboBox.getSelectedIndex() == 0 ? "Đang hoạt động" : "Ngừng hoạt động";

                    // Validate
                    if (tenKM.isEmpty()) {
                        throw new Exception("Tên khuyến mãi không được để trống");
                    }

                    if (phanTramGiamText.isEmpty()) {
                        throw new Exception("Phần trăm giảm không được để trống");
                    }

                    double phanTramGiam;
                    try {
                        phanTramGiam = Double.parseDouble(phanTramGiamText);
                        if (phanTramGiam < 0 || phanTramGiam > 100) {
                            throw new Exception("Phần trăm giảm phải từ 0 đến 100");
                        }
                    } catch (NumberFormatException ex) {
                        throw new Exception("Phần trăm giảm phải là số");
                    }

                 // Tạo đối tượng KhuyenMai
                    KhuyenMai km = new KhuyenMai(maKM, phanTramGiam, trangThai, tenKM);
                    km.setMoTa(moTa);

                    // Thêm vào database
                    if (daoKhuyenMai.themKhuyenMai(km)) {
                        saved = true;
                        JOptionPane.showMessageDialog(TaoKhuyenMai.this, 
                                "Tạo khuyến mãi thành công!", 
                                "Thành công", 
                                JOptionPane.INFORMATION_MESSAGE);
                        parentPanel.refreshTableData();
                        dispose();
                    } else {
                        throw new Exception("Không thể thêm khuyến mãi vào database");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(TaoKhuyenMai.this, 
                            ex.getMessage(), 
                            "Lỗi", 
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    

    private void resetForm() throws SQLException {
    	maKhuyenMaiLabel.setText(daoKhuyenMai.taoMaKhuyenMaiMoi()); // Tạo mã mới
        tenKhuyenMaiTextField.setText("");
        phanTramGiamTextField.setText("");
        moTaTextArea.setText("");
        trangThaiComboBox.setSelectedIndex(0);
    }

	public boolean isSaved() {
		// TODO Auto-generated method stub
		return saved;
	}
}