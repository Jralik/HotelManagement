package overlayUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.JSeparator;
import javax.swing.SwingUtilities;

import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_HoaDon;
import dao.DAO_PhieuDatPhong;
import entity.ChiTietPhieuDatPhong;
import entity.HoaDon;
import entity.PhieuDatPhong;
import gui.QuanLyLuuTru;

public class PhieuThanhToanSoSanh extends JFrame{
    private List<ChiTietPhieuDatPhong> dsChiTietPhongCu = null;
    public PhieuThanhToanSoSanh(HoaDon hoaDon, String ngayDen, String ngayDi, List<ChiTietPhieuDatPhong> dsChiTietPhong, QuanLyLuuTru qllt) {
        setTitle("PHIẾU THANH TOÁN HÓA ĐƠN - 2 BÊN");
        setUndecorated(true);
        getRootPane().setWindowDecorationStyle(JRootPane.PLAIN_DIALOG);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 750); // Tăng chiều rộng để chứa 2 bên
        setResizable(false);
        setLocationRelativeTo(null);

        // Tạo panel chính với BorderLayout
        setLayout(new BorderLayout());
        
        
        
        // Tạo panel chứa 2 phiếu thanh toán
        JPanel contentPanel = new JPanel(new GridLayout(1, 2));
        
        // Lấy content pane từ các frame
        String strNgayDi = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        
        PhieuThanhToan phieuCu = new PhieuThanhToan(hoaDon, ngayDen, ngayDi);
        
		try {
			dsChiTietPhongCu = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(dsChiTietPhongCu.getFirst().getNgayDi());
        
		try {
            for (ChiTietPhieuDatPhong chiTiet : dsChiTietPhong) {
                if (!new DAO_ChiTietPhieuDatPhong().capNhatChiTietPhieuDatPhong(chiTiet)) {
                    JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật chi tiết");
                    return;
                }
            }
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        PhieuThanhToanTruocDo2 phieuMoi = new PhieuThanhToanTruocDo2(hoaDon, ngayDen, ngayDi, dsChiTietPhongCu);	
        
        phieuCu.titleLabel.setText("HÓA ĐƠN THANH TOÁN CŨ");
        phieuCu.titleLabel.setBounds(120, 130, 310, 30);
        phieuCu.xacNhanButton.setVisible(false);
        phieuCu.btnHuy.setVisible(false);
        phieuCu.btnApDungKM.setVisible(false);
        phieuCu.btnThemMoiPhuThu.setVisible(false);
        phieuCu.btnThemPhuThu.setVisible(false);
        phieuCu.btnRefresh.setVisible(false);
        
        phieuMoi.titleLabel.setText("HÓA ĐƠN THANH TOÁN MỚI");
        phieuMoi.titleLabel.setBounds(120, 130, 310, 30);
        phieuMoi.xacNhanButton.addActionListener(e-> 
        	{	
        		boolean capNhatPhieu = false;
				try {
					PhieuDatPhong newPhieuDatPhong = (PhieuDatPhong) hoaDon.getPhieuDatPhong();
					newPhieuDatPhong.setTrangThai("2");
					capNhatPhieu = new DAO_PhieuDatPhong().capNhatPhieuDatPhong(newPhieuDatPhong);
					JOptionPane.showMessageDialog(null, "Check-out thành công!");
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				if (!capNhatPhieu) {
					JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật phiếu");
					return;
				}
				qllt.loadDataToTable();
        		dispose();
        	}
        );
        phieuMoi.btnHuy.addActionListener(e -> {
			try {
				for (ChiTietPhieuDatPhong chiTiet : dsChiTietPhongCu) {
					if (!new DAO_ChiTietPhieuDatPhong().capNhatChiTietPhieuDatPhong(chiTiet)) {
						JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật chi tiết");
						return;
					}
				}
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			dispose();
		});

        JPanel leftPanel = (JPanel) phieuCu.getContentPane();
        JPanel rightPanel = (JPanel) phieuMoi.getContentPane();
        
        // Thêm border cho các panel
        leftPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.BLACK));
        rightPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 0, Color.BLACK));
        
        contentPanel.add(rightPanel);
        contentPanel.add(leftPanel);
        
        // Thêm vào frame chính
        add(contentPanel, BorderLayout.CENTER);
        
        setVisible(true);
        
        
    }
}
