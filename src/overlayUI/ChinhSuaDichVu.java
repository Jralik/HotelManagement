package overlayUI;

import dao.DAO_DichVu;
import entity.DichVu;

import javax.swing.*;
import java.awt.*;

public class ChinhSuaDichVu extends JFrame {

    private final JTextField maDichVuField = new JTextField();
    private final JTextField tenDichVuField = new JTextField();
    private final JTextField moTaField = new JTextField();
    private final JTextField giaDichVuField = new JTextField();
    private final JButton saveButton = new JButton("Lưu");
    private final JButton cancelButton = new JButton("Đóng");

    private final DAO_DichVu dao = new DAO_DichVu();
    private final DichVu original;
    private final JComboBox<String> comboBox;

    public ChinhSuaDichVu(DichVu dv) {
        this.original = dv;

        setTitle("");
        setSize(400, 550);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        try {
    	    ImageIcon icon = new ImageIcon("img/logoungdung.jpg");
    	    setIconImage(icon.getImage());
    	} catch (Exception e) {
    	    e.printStackTrace();
    	}

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(0, 0, 400, 550);
        add(panel);

        // Logo (tuỳ chọn, có thể bỏ nếu muốn)
        try {
            ImageIcon icon = new ImageIcon("img/nenMLN.png");
            Image img = icon.getImage().getScaledInstance(400, 120, Image.SCALE_SMOOTH);
            JLabel lbl = new JLabel(new ImageIcon(img));
            lbl.setBounds(0, 0, 400, 120);
            panel.add(lbl);
        } catch (Exception e) {
        }

        // Tiêu đề
        JLabel title = new JLabel("Chỉnh sửa dịch vụ", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(0, 130, 400, 30);
        panel.add(title);

        // Mã DV
        panel.add(createLabel("Mã dịch vụ *", 30, 170));
        maDichVuField.setBounds(30, 190, 330, 25);
        maDichVuField.setEditable(false);
        maDichVuField.setToolTipText("Mã không thể sửa");
        panel.add(maDichVuField);

        // Tên DV
        panel.add(createLabel("Tên dịch vụ *", 30, 220));
        tenDichVuField.setBounds(30, 240, 330, 25);
        panel.add(tenDichVuField);

        // Mô tả
        panel.add(createLabel("Mô tả *", 30, 270));
        moTaField.setBounds(30, 290, 330, 25);
        panel.add(moTaField);

        // Giá DV
        panel.add(createLabel("Giá dịch vụ *", 30, 320));
        giaDichVuField.setBounds(30, 340, 330, 25);
        panel.add(giaDichVuField);

        // Trạng thái
        panel.add(createLabel("Trạng thái *", 30, 370));
        String[] trangThaiOptions = {"Đang hoạt động", "Không còn hoạt động"};
        comboBox = new JComboBox<>(trangThaiOptions);
        comboBox.setBounds(30, 390, 330, 25);
        panel.add(comboBox);

        // Buttons
        saveButton.setBounds(80, 440, 100, 35);
        saveButton.setBackground(new Color(50, 205, 50));
        saveButton.setForeground(Color.WHITE);
        panel.add(saveButton);

        cancelButton.setBounds(210, 440, 100, 35);
        cancelButton.setBackground(new Color(220, 20, 60));
        cancelButton.setForeground(Color.WHITE);
        panel.add(cancelButton);

        fillData(dv);
        setupActions();
        setVisible(true);
    }

    private JLabel createLabel(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Times New Roman", Font.BOLD, 14));
        l.setBounds(x, y, 330, 20);
        return l;
    }

    private void fillData(DichVu dv) {
        maDichVuField.setText(dv.getMaDichVu());
        tenDichVuField.setText(dv.getTenDichVu());
        moTaField.setText(dv.getMota());
        giaDichVuField.setText(String.valueOf((int) dv.getGiaDichVu()));
        comboBox.setSelectedItem(dv.getTrangThai() ? "Đang hoạt động" : "Không còn hoạt động");
    }

    private void setupActions() {
        saveButton.addActionListener(e -> {
            try {
                String ten = tenDichVuField.getText().trim();
                String moTa = moTaField.getText().trim();
                String giaTxt = giaDichVuField.getText().trim();
                String trangThaiStr = (String) comboBox.getSelectedItem();

                if (ten.isEmpty() || moTa.isEmpty() || giaTxt.isEmpty())
                    throw new Exception("Vui lòng điền đầy đủ thông tin!");

                double gia = Double.parseDouble(giaTxt);
                if (gia < 0) throw new Exception("Giá phải lớn hơn 0");

                boolean trangThai = trangThaiStr.equals("Đang hoạt động");

                DichVu updated = new DichVu(
                        original.getMaDichVu(),
                        ten, gia, moTa, trangThai
                );

                boolean ok = dao.updateDichVu(updated);
                if (ok) {
                    JOptionPane.showMessageDialog(this, "Cập nhật thành công", "", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Cập nhật thất bại", "", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Giá phải là số", "", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> {
            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Bạn có muốn đóng cửa sổ?\nMọi thay đổi chưa lưu sẽ bị mất.",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new Object[]{"Có", "Không"},
                    "Không"
            );
            if (choice == JOptionPane.YES_OPTION) {
                dispose();
            }
        });
    }
}
