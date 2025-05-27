package overlayUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_HoaDonHoanTien;
import dao.DAO_PhieuDatPhong;
import entity.ChiTietPhieuDatPhong;
import entity.HoaDonHoanTien;
import entity.NhanVien;
import entity.PhieuDatPhong;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

public class HoaDonHoanTien_UI extends JFrame {

    private JTable dichVuTable;
    private JButton inButton, dongButton;
    private JLabel imageLabel;
	private String maHoaDon;
	private double tienHoanTra;
	private LocalDateTime ngayLap;

    public HoaDonHoanTien_UI(NhanVien nhanVien, PhieuDatPhong phieuDatPhong) {
        setTitle("Hóa Đơn Hoàn Tiền");
        // Bỏ nút đóng, phóng to, thu nhỏ trên thanh tiêu đề
        setUndecorated(true); // Tắt toàn bộ thanh tiêu đề hệ thống
        getRootPane().setWindowDecorationStyle(JRootPane.PLAIN_DIALOG); // Chỉ hiển thị tiêu đề
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 700);
        setLayout(null);
        setResizable(false); // Ngăn không cho phóng to/thu nhỏ cửa sổ
        // Cấu hình hiển thị
        setLocationRelativeTo(null);
        setVisible(true);

        // Màu nền
        Color backgroundColor = new Color(240, 240, 240);
        getContentPane().setBackground(backgroundColor);

        // Thêm hình ảnh từ thư mục "img"
        try {
            File imageFile = new File("img/logodau.jpg");
            Image image = ImageIO.read(imageFile).getScaledInstance(600, 120, Image.SCALE_SMOOTH);
            ImageIcon imageIcon = new ImageIcon(image);
            imageLabel = new JLabel(imageIcon);
            imageLabel.setBounds(0, 0, 600, 120);
            add(imageLabel);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh từ thư mục img", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        // Label tiêu đề
        JLabel titleLabel = new JLabel("HÓA ĐƠN HOÀN TIỀN");
        titleLabel.setBounds(200, 130, 200, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel);

        // Thông tin cơ bản
        int yPos = 170;
        int labelWidth = 150;
        int valueWidth = 200;

        // Mã hóa đơn hoàn tiền
        JLabel maHoaDonLabel = new JLabel("Mã hóa đơn hoàn tiền:");
        maHoaDonLabel.setBounds(50, yPos, labelWidth, 20);
        add(maHoaDonLabel);
        
        maHoaDon = null;
		try {
			maHoaDon = new DAO_HoaDonHoanTien().generateMaHDHT(nhanVien.getLoaiNhanVien());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        JLabel maHoaDonValue = new JLabel(maHoaDon);
        maHoaDonValue.setBounds(200, yPos, valueWidth, 20);
        maHoaDonValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(maHoaDonValue);

        // Ngày lập
        yPos += 20;
        JLabel ngayLapLabel = new JLabel("Ngày lập:");
        ngayLapLabel.setBounds(50, yPos, labelWidth, 20);
        add(ngayLapLabel);
        
        ngayLap = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        JLabel ngayLapValue = new JLabel(ngayLap.format(formatter));
        ngayLapValue.setBounds(200, yPos, valueWidth, 20);
        ngayLapValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(ngayLapValue);

        // Nhân viên
        yPos += 20;
        JLabel nhanVienLabel = new JLabel("Nhân viên:");
        nhanVienLabel.setBounds(50, yPos, labelWidth, 20);
        add(nhanVienLabel);
        
        JLabel nhanVienValue = new JLabel(nhanVien.getTenNhanVien());
        nhanVienValue.setBounds(200, yPos, valueWidth, 20);
        nhanVienValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(nhanVienValue);

        // Khách hàng
        yPos += 20;
        JLabel khachHangLabel = new JLabel("Khách hàng:");
        khachHangLabel.setBounds(50, yPos, valueWidth, 20);
        add(khachHangLabel);
        
        JLabel khachHangValue = new JLabel(phieuDatPhong.getKhachHang().getTenKhachHang());
        khachHangValue.setBounds(200, yPos, valueWidth, 20);
        khachHangValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(khachHangValue);   
        
        // tên phòng
        yPos += 20;
        JLabel thoiGianLabel = new JLabel("Thời gian ở:");
        thoiGianLabel.setBounds(50, yPos, labelWidth, 20);
        add(thoiGianLabel);
        
        JLabel thoiGianValue = new JLabel("");
        thoiGianValue.setBounds(200, yPos, Integer.MAX_VALUE, 20);
        thoiGianValue.setFont(new Font("Arial", Font.PLAIN, 12));
        
        add(thoiGianValue); 
        
        yPos += 40;
        String[] columnNames = {"STT", "Dịch vụ", "Đơn giá", "Số lượng", "Thành tiền"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        dichVuTable = new JTable(model);
        dichVuTable.setRowHeight(25);
        dichVuTable.getColumnModel().getColumn(0).setPreferredWidth(10);
        dichVuTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        // Thiết lập màu đen cho bảng
        dichVuTable.setBackground(Color.BLACK);
        dichVuTable.setForeground(Color.WHITE);
        dichVuTable.setGridColor(Color.DARK_GRAY);
        dichVuTable.setSelectionBackground(Color.DARK_GRAY);
        dichVuTable.setSelectionForeground(Color.WHITE);
        
        // Thiết lập màu cho header
        JTableHeader header = dichVuTable.getTableHeader();
        header.setBackground(Color.BLACK);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane tableScrollPane = new JScrollPane(dichVuTable);
        tableScrollPane.setBounds(50, yPos, 500, 150);
        add(tableScrollPane);
        
        // Tính tổng tiền phòng, tiền đặt cọc thêm thông tin vào bảng
        List<ChiTietPhieuDatPhong> dsPhongSapHuy = null;
		try {
			dsPhongSapHuy = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(phieuDatPhong.getMaPhieuDatPhong());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        double tongTienDatCoc = 0;
        for(int i = 0; i < dsPhongSapHuy.size(); i++) {
        	tongTienDatCoc += dsPhongSapHuy.get(i).getTienDatCoc();
        	String tenPhong = dsPhongSapHuy.get(i).getPhong().getTenPhong();
        	String tenLoaiPhong = dsPhongSapHuy.get(i).getPhong().getLoaiPhong().getTenLoaiPhong();
        	double donGia = dsPhongSapHuy.get(i).getPhong().getLoaiPhong().getGiaPhong();
			
        	LocalDate startDate = dsPhongSapHuy.get(i).getNgayDen().toLocalDate();
			LocalDate endDate = dsPhongSapHuy.get(i).getNgayDi().toLocalDate();
			long soLuong = ChronoUnit.DAYS.between(startDate, endDate);
        	
			double ThanhTien = donGia*soLuong;
			
        	Object[] row = {i+1, tenPhong + " (" + tenLoaiPhong + ")", donGia, soLuong, ThanhTien};
        	model.addRow(row);
        		
        	//set thoi gian cho label
        	DateTimeFormatter thoiGianOFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");        
        	thoiGianValue.setText(startDate.format(thoiGianOFormat) + " - " + endDate.format(thoiGianOFormat));
        }
        
        double tongTienPhong = tongTienDatCoc*2;
        
        // Số tiền đặt cọc
        yPos += 170;
        JLabel tienDatCocLabel = new JLabel("Số tiền đặt cọc:");
        tienDatCocLabel.setBounds(50, yPos, labelWidth, 20);
        add(tienDatCocLabel);
        
        JLabel tienDatCocValue = new JLabel((int)tongTienDatCoc+" VNĐ");
        tienDatCocValue.setBounds(200, yPos, valueWidth, 20);
        tienDatCocValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(tienDatCocValue);

        // Tính số ngày chênh lệch giữa ngày hủy và ngày nhận phòng
        LocalDate ngayDen = dsPhongSapHuy.get(0).getNgayDen().toLocalDate();
        long soNgayChenhLech = ChronoUnit.DAYS.between(ngayLap.toLocalDate(), ngayDen);
        tienHoanTra = 0;

        // Tính tiền hoàn trả theo chính sách
        if (soNgayChenhLech > 7) {
            // Hủy trước 7 ngày: hoàn 100%
            tienHoanTra = tongTienDatCoc; // Giả sử soTienDatCoc là số tiền đã đặt cọc
        } else if (soNgayChenhLech >= 3 && soNgayChenhLech <= 7) {
            // Hủy trong 3-7 ngày: hoàn 50%
            tienHoanTra = tongTienDatCoc * 0.5;
        } else {
            // Hủy trong vòng 3 ngày: không hoàn tiền
            tienHoanTra = 0;
        }
        
        yPos += 25;
        JLabel tienHoanTraLabel = new JLabel("Số tiền hoàn trả:");
        tienHoanTraLabel.setBounds(50, yPos, labelWidth, 20);
        add(tienHoanTraLabel);
        
        JLabel tienHoanTraValue = new JLabel((int)tienHoanTra+" VNĐ");
        tienHoanTraValue.setBounds(200, yPos, valueWidth, 20);
        tienHoanTraValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(tienHoanTraValue);

        // Dòng kẻ ngang
        yPos += 40;
        JSeparator separator = new JSeparator();
        separator.setBounds(50, yPos, 500, 5);
        add(separator);

        // Thông điệp cảm ơn
        yPos += 20;
        JLabel thankYouLabel = new JLabel("Cảm ơn quý khách, hẹn gặp lại!");
        thankYouLabel.setBounds(200, yPos, 250, 20);
        thankYouLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        add(thankYouLabel);

        // Button In
        inButton = new JButton("In hóa đơn");
        inButton.setBounds(150, yPos + 40, 120, 30);
        inButton.setBackground(new Color(153, 51, 255));
        inButton.setForeground(Color.WHITE);
        inButton.setFocusPainted(false);
        add(inButton);

        // Button Đóng
        dongButton = new JButton("Đóng");
        dongButton.setBounds(300, yPos + 40, 120, 30);
        dongButton.setBackground(new Color(153, 51, 255));
        dongButton.setForeground(Color.WHITE);
        dongButton.setFocusPainted(false);
        add(dongButton);

        // Xử lý sự kiện cho nút Đóng
        dongButton.addActionListener(e -> dispose());

        // Xử lý sự kiện cho nút In
        inButton.addActionListener(e -> {
        	HoaDonHoanTien hoaDonHT = new HoaDonHoanTien(maHoaDon, nhanVien, ngayLap, tienHoanTra, phieuDatPhong);
        	boolean themHDHT = false;
        	try {
				 themHDHT = new DAO_HoaDonHoanTien().themHoaDonHoanTien(hoaDonHT);
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
				return;
			}if(themHDHT) {
				phieuDatPhong.setTrangThai("Đã hủy");
				boolean setTrangThaiPhieu = false;
				try {
					setTrangThaiPhieu = new DAO_PhieuDatPhong().capNhatPhieuDatPhong(phieuDatPhong);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					JOptionPane.showMessageDialog(HoaDonHoanTien_UI.this, 
			                "Thay đổi phiếu đặt phòng thành trạng thái \"Đã hủy\" thất bại!", 
			                "Lỗi", 
			                JOptionPane.ERROR_MESSAGE);
					e1.printStackTrace();
					
				}
				JOptionPane.showMessageDialog(HoaDonHoanTien_UI.this, 
		                "Đã gửi yêu cầu in hóa đơn thành công!", 
		                "Thông báo", 
		                JOptionPane.INFORMATION_MESSAGE);
			}else {
				JOptionPane.showMessageDialog(HoaDonHoanTien_UI.this, 
		                "Đã gửi yêu cầu in hóa đơn thất bại!", 
		                "Lỗi", 
		                JOptionPane.ERROR_MESSAGE);
			}
        });
    }
    
}