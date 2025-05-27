package overlayUI;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.image.BufferedImage;

import com.lowagie.text.Document;
import com.lowagie.text.pdf.PdfWriter;

import dao.DAO_ChiTietPhieuDatPhong;
import entity.ChiTietPhieuDatPhong;
import entity.PhieuDatPhong;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class PhieuNhanPhong extends JFrame {

    private static final int ROW_HEIGHT = 30;
	private List<ChiTietPhieuDatPhong> dsPhongDaDat;
	
    public PhieuNhanPhong(PhieuDatPhong phieuDatPhong) {
        setTitle("Phiếu Nhận Đặt Phòng");
        setSize(650, 750);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(Color.WHITE);
        
        // Tiêu đề
        JPanel titlePanel = new JPanel();
        JLabel titlelabel = new JLabel("Phiếu Nhận Đặt Phòng", SwingConstants.CENTER);
        titlelabel.setFont(new Font("Times New Roman", Font.BOLD, 22));
        titlePanel.add(titlelabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // Các dòng thông tin 
        try {
			dsPhongDaDat = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(phieuDatPhong.getMaPhieuDatPhong());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        // Tính tổng số tiền
        double tongTienDatCoc = dsPhongDaDat.stream().mapToDouble(ChiTietPhieuDatPhong::getTienDatCoc).sum();
        // Lấy danh sách tên phòng
        String danhSachPhong = dsPhongDaDat.stream()
            .map(ct -> ct.getPhong().getTenPhong())
            .collect(Collectors.joining(", "));
        
        String strNgayDen = dsPhongDaDat.get(0).getNgayDen().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String strNgayDi = dsPhongDaDat.get(0).getNgayDi().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        
        mainPanel.add(createLabelRow(" Mã phiếu (Reservation ID):", phieuDatPhong.getMaPhieuDatPhong()));
        mainPanel.add(createLabelRow(" Tên khách hàng (Name):",  phieuDatPhong.getKhachHang().getTenKhachHang()));
        mainPanel.add(createLabelRow(" Ngày đến (Arrival Date):", dsPhongDaDat.get(0).getNgayDen().toString()));
        mainPanel.add(createLabelRow(" Ngày đi (Departure Date):", dsPhongDaDat.get(0).getNgayDi().toString()));
        mainPanel.add(createLabelRow(" Loại Phòng (Room Type):", danhSachPhong));
        mainPanel.add(createLabelRow(" Số lượng Phòng (No. of Rooms):", dsPhongDaDat.size()+""));
        mainPanel.add(createLabelRow(" Số Người (Person):", phieuDatPhong.getSoNguoiLon()+ phieuDatPhong.getSoTreEm()+""));
        mainPanel.add(createLabelRow(" ĐT - Fax - Email (Contact/Fax/Email):", phieuDatPhong.getKhachHang().getSoDienThoai()));
        mainPanel.add(createLabelRow(" Tiền Đặt cọc (Deposit):", tongTienDatCoc+""));
      
//        // Số thẻ và Hạn sử dụng
//        JPanel cardRow = new JPanel(new GridLayout(1, 2));
//        cardRow.add(createSubLabel("Số thẻ (Card Number):", ""));
//        cardRow.add(createSubLabel("Hạn sử dụng (Expiration Date):", ""));
//        mainPanel.add(wrapRow(cardRow));

//        // Đơn vị thanh toán và Ghi chú
//        JPanel billRow = new JPanel(new GridLayout(1, 2));
//        billRow.add(createSubLabel("Đơn vị thanh toán (Bill to):", ""));
//        billRow.add(createSubLabel("Ghi chú (Remarks):", ""));
//        mainPanel.add(wrapRow(billRow));

        // Người đại diện
//        mainPanel.add(createLabelRow("Người đại diện (Attention to):", ""));

        // Người nhận và Ngày nhận
//       JPanel receivedRow = new JPanel(new GridLayout(1, 2));
//        receivedRow.add(createSubLabel("Người nhận (Taken by):", ""));
//        receivedRow.add(createSubLabel("Ngày nhận (Date):", ""));
//        mainPanel.add(wrapRow(receivedRow));

        // Panel nút
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton printButton = new JButton("In phiếu");
        JButton cancelButton = new JButton("Hủy");
        buttonPanel.add(printButton);
        buttonPanel.add(cancelButton);

        // Thêm vào frame
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(new JScrollPane(mainPanel), BorderLayout.CENTER);
        wrapper.add(buttonPanel, BorderLayout.SOUTH);

        
        getContentPane().setBackground(Color.WHITE);
        mainPanel.setBackground(Color.WHITE);
        titlePanel.setBackground(Color.WHITE);
        buttonPanel.setBackground(Color.WHITE);
        
        add(wrapper);
        setVisible(true); 
        
        printButton.addActionListener(e -> {
            try {
                // 1. Tạo hình ảnh từ JPanel
                JPanel contentPanel = mainPanel; // Panel chứa nội dung cần in
                BufferedImage image = new BufferedImage(
                    contentPanel.getWidth(), 
                    contentPanel.getHeight(), 
                    BufferedImage.TYPE_INT_RGB
                );
                Graphics2D g2d = image.createGraphics();
                contentPanel.printAll(g2d);
                g2d.dispose();

                // 2. Tạo PDF và chèn hình ảnh
                Document document = new Document();
                PdfWriter writer = PdfWriter.getInstance(
                    document, 
                    new FileOutputStream("phieu_dat_phong.pdf")
                );
                document.open();

                // Chèn hình ảnh vào PDF
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(image, "PNG", baos);
                com.lowagie.text.Image pdfImage = com.lowagie.text.Image.getInstance(baos.toByteArray());
                pdfImage.scaleToFit(contentPanel.getWidth()-100, contentPanel.getHeight());
                document.add(pdfImage);

                document.close();
                JOptionPane.showMessageDialog(this, "In phiếu thành công");
                
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, 
                    "Lỗi khi xuất PDF: " + ex.getMessage(), 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
        
        cancelButton.addActionListener(e -> dispose());   
        
    }

    private JPanel wrapRow(JComponent component) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);  // Thêm dòng này
        wrapper.setBorder(new LineBorder(Color.BLACK));
        wrapper.setPreferredSize(new Dimension(600, ROW_HEIGHT));
        wrapper.add(component, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel createLabelRow(String label, String value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);  // Thêm dòng này
        
        JLabel lblLabel = new JLabel(label);
        lblLabel.setBackground(Color.WHITE);
        lblLabel.setOpaque(true);
        
        JLabel lblValue = new JLabel(value);
        lblValue.setBackground(Color.WHITE);
        lblValue.setOpaque(true);
        
        panel.add(lblLabel, BorderLayout.WEST);
        panel.add(lblValue, BorderLayout.CENTER);
        return wrapRow(panel);
    }

    private JPanel createSubLabel(String label, String value) {
        JPanel panel = new JPanel(new BorderLayout());
        //panel.setBorder(new LineBorder(Color.BLACK));
        panel.add(new JLabel(label), BorderLayout.WEST);
        panel.add(new JLabel(value), BorderLayout.CENTER);
        return panel;
    }
}