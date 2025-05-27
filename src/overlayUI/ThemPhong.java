package overlayUI;

import dao.DAO_LoaiPhong;
import dao.DAO_Phong;
import entity.LoaiPhong;
import entity.Phong;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class ThemPhong extends JFrame {

    private JTextField maPhongField, tenPhongField;
    private JComboBox<String> floorBox, typeBox;
    private JButton generateButton;
    
    private DAO_Phong phongDAO;
    private DAO_LoaiPhong loaiPhongDAO;
    private List<LoaiPhong> dsLoaiPhong;

    public ThemPhong() {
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

        // Panel chính
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(0, 0, 400, 550);
        add(mainPanel);

        // Logo
        try {
            ImageIcon originalIcon = new ImageIcon("img\\nenMLN.png");
            Image scaledImage = originalIcon.getImage().getScaledInstance(400, 130, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            JLabel logoLabel = new JLabel(scaledIcon);
            logoLabel.setBounds(0, 0, 400, 130);
            mainPanel.add(logoLabel);
        } catch (Exception e) {
            JLabel logoLabel = new JLabel("Khách sạn MiLôNg");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 20));
            logoLabel.setBounds(0, 0, 400, 130);
            logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
            mainPanel.add(logoLabel);
        }

        // Tiêu đề
        JLabel titleLabel = new JLabel("THÊM PHÒNG");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBounds(0, 135, 400, 25);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);

        // Trường "Mã phòng"
        JLabel maPhongLabel = new JLabel("Mã phòng");
        maPhongLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        maPhongLabel.setBounds(40, 165, 320, 20);
        mainPanel.add(maPhongLabel);

        maPhongField = new JTextField();
        maPhongField.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        maPhongField.setBounds(40, 185, 320, 25);
        maPhongField.setEditable(false);
        mainPanel.add(maPhongField);

        // Trường "Tên phòng"
        JLabel tenPhongLabel = new JLabel("Tên phòng");
        tenPhongLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        tenPhongLabel.setBounds(40, 215, 320, 20);
        mainPanel.add(tenPhongLabel);

        tenPhongField = new JTextField();
        tenPhongField.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        tenPhongField.setBounds(40, 235, 320, 25);
        mainPanel.add(tenPhongField);

        // Trường "Số tầng"
        JLabel floorLabel = new JLabel("Số tầng");
        floorLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        floorLabel.setBounds(40, 265, 320, 20);
        mainPanel.add(floorLabel);

        floorBox = new JComboBox<>(new String[]{"1", "2", "3", "4"});
        floorBox.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        floorBox.setBounds(40, 285, 320, 25);
        mainPanel.add(floorBox);

        // Trường "Loại phòng"
        JLabel typeLabel = new JLabel("Loại phòng");
        typeLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        typeLabel.setBounds(40, 315, 320, 20);
        mainPanel.add(typeLabel);

        typeBox = new JComboBox<>();
        for (LoaiPhong lp : dsLoaiPhong) {
            typeBox.addItem(lp.getTenLoaiPhong());
        }
        typeBox.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        typeBox.setBounds(40, 335, 320, 25);
        mainPanel.add(typeBox);

        // Nút "Thêm phòng"
        JButton addButton = new JButton("Thêm");
        addButton.setBounds(80, 400, 100, 35);
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        addButton.setForeground(Color.WHITE);
        addButton.setBackground(new Color(100, 200, 150));
        mainPanel.add(addButton);

        // Nút "Đóng"
        JButton closeButton = new JButton("Đóng");
        closeButton.setBounds(220, 400, 100, 35);
        closeButton.setFont(new Font("Arial", Font.BOLD, 12));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBackground(new Color(255, 0, 0));
        mainPanel.add(closeButton);
        
        generateAndSetRoomCode();

        // ========= XỬ LÝ SỰ KIỆN ========= //
//        generateButton.addActionListener(e -> generateRoomCode());
        
        addButton.addActionListener(e -> {
            String maPhong = null;
			try {
				maPhong = DAO_Phong.taoMaPhong();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
            String tenPhong = tenPhongField.getText().trim();
            String soTang = floorBox.getSelectedItem().toString();
            String tenLoaiPhong = typeBox.getSelectedItem().toString();
            
            
            if (tenPhong.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tên phòng không được để trống", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                LoaiPhong loaiPhong = null;
                for (LoaiPhong lp : dsLoaiPhong) {
                    if (lp.getTenLoaiPhong().equals(tenLoaiPhong)) {
                        loaiPhong = lp;
                        break;
                    }
                }
                
                if (loaiPhong == null) {
                    JOptionPane.showMessageDialog(this, "Loại phòng không hợp lệ", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Phong phong = new Phong(
                    maPhong, 
                    tenPhong, 
                    loaiPhong, 
                    Integer.parseInt(soTang), 
                    "Đang hoạt động"
                );
                
                boolean result = phongDAO.themPhong(phong);
                if (result) {
                    JOptionPane.showMessageDialog(this, "Thêm phòng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Thêm phòng thất bại", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi CSDL: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số tầng không hợp lệ", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        closeButton.addActionListener(e -> dispose());
    }
    private void generateAndSetRoomCode() {
        try {
            String maPhong = DAO_Phong.taoMaPhong();
            maPhongField.setText(maPhong);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tạo mã phòng: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    
}