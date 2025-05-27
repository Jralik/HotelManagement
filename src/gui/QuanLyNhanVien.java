package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import dao.DAO_NhanVien;
import entity.NhanVien;
import overlayUI.ChinhSuaNhanVien;
import overlayUI.TaoNhanVien;


public class QuanLyNhanVien extends JPanel {
	private DefaultTableModel tableModel;
	private JTable table;
	private JTextField searchField;
	private JComboBox<String> cbLoaiNhanVien, cbTrangThai;
	private JButton btnLoc;
	private JButton btnTaoNhanVien;
	private JButton btnChinhSuaNhanVien;
	private java.util.List<Object[]> danhSachNhanVien = new java.util.ArrayList<>();
	private JButton btnRefresh;
	private JButton btnSearch;

	public QuanLyNhanVien() {
		setLayout(new BorderLayout());
		setBackground(Color.WHITE);

		// ================= TOP =================
		JPanel topPanel = new JPanel(new GridBagLayout());
		topPanel.setBackground(Color.WHITE);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 10, 5, 10);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// ===== Search =====
		gbc.gridy = 0;
		gbc.gridx = 0;
		gbc.gridwidth = 4;
		searchField = new JTextField("Tìm kiếm");
		searchField.setForeground(Color.GRAY);
		searchField.setPreferredSize(new Dimension(300, 30));
		topPanel.add(searchField, gbc);

		gbc.gridx = 4;
		gbc.gridwidth = 1;
		btnSearch = new JButton("🔍");
		btnSearch.setPreferredSize(new Dimension(60, 30));
		topPanel.add(btnSearch, gbc);

		gbc.gridx = 5;
		btnRefresh = new JButton("↻");
		btnRefresh.setPreferredSize(new Dimension(60, 30));
		topPanel.add(btnRefresh, gbc);

		// ===== Bộ lọc =====
		gbc.gridy = 1;
		gbc.gridx = 0;
		topPanel.add(new JLabel("Loại nhân viên:"), gbc);

		gbc.gridx = 1;
		cbLoaiNhanVien = new JComboBox<>(new String[] { "Tất cả", "Lễ tân", "Quản lý" });
		cbLoaiNhanVien.setPreferredSize(new Dimension(130, 25));
		topPanel.add(cbLoaiNhanVien, gbc);

		gbc.gridx = 2;
		topPanel.add(new JLabel("Trạng thái:"), gbc);

		gbc.gridx = 3;
		cbTrangThai = new JComboBox<>(new String[] { "Tất cả", "Đang làm", "Đã nghỉ" });
		cbTrangThai.setPreferredSize(new Dimension(130, 25));
		topPanel.add(cbTrangThai, gbc);

		gbc.gridx = 4;
		ImageIcon iconLoc = new ImageIcon("img//filter den.png");
		Image scaledImage = iconLoc.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
		btnLoc = new JButton(new ImageIcon(scaledImage));
		btnLoc.setPreferredSize(new Dimension(40, 25));
		btnLoc.setToolTipText("Lọc");
		topPanel.add(btnLoc, gbc);

		add(topPanel, BorderLayout.NORTH);

		// ================= CENTER =================
		String[] columnNames = { "STT", "Mã nhân viên", "Tên nhân viên", "Loại nhân viên", "Ngày vào làm", "Số điện thoại", "Email",
				"Tên tài khoản", "Trạng thái" };

		tableModel = new DefaultTableModel(columnNames, 20) {
			public boolean isCellEditable(int row, int col) {
				return false;
			}
		};

		table = new JTable(tableModel);
		table.setRowHeight(35);
		table.setFont(new Font("Arial", Font.PLAIN, 13));
		table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
		table.getTableHeader().setBackground(Color.BLACK);
		table.getTableHeader().setForeground(Color.WHITE);
		table.getTableHeader().setReorderingAllowed(false);
		table.setCellSelectionEnabled(true);
		table.setRowSelectionAllowed(true);
		table.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		table.getColumnModel().getColumn(0).setPreferredWidth(30);

		JScrollPane scrollPane = new JScrollPane(table, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
		add(scrollPane, BorderLayout.CENTER);

		// ================= BOTTOM =================
		JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
		bottomPanel.setBackground(Color.WHITE);
		btnTaoNhanVien = new JButton("Tạo nhân viên");
		btnChinhSuaNhanVien = new JButton("Chỉnh sửa nhân viên");

		JButton[] buttons = { btnTaoNhanVien, btnChinhSuaNhanVien };
		for (JButton btn : buttons) {
			Dimension size = btn.getPreferredSize();
			btn.setPreferredSize(new Dimension(size.width + 20, 40));
			btn.setBackground(new Color(40, 60, 80));
			btn.setFont(new Font("Arial", Font.BOLD, 13));
			btn.setForeground(Color.WHITE);
			btn.setFocusPainted(false);
			bottomPanel.add(btn);
		}
		add(bottomPanel, BorderLayout.SOUTH);

		// ===== Add Listeners =====
		addEventListeners();

		loadDataToTable();

	}
	// =================== HÀM RIÊNG ======================

	private void addEventListeners() {
		searchField.addFocusListener(new FocusAdapter() {
			public void focusGained(FocusEvent e) {
				if (searchField.getText().equals("Tìm kiếm")) {
					searchField.setText("");
					searchField.setForeground(Color.BLACK);
				}
			}

			public void focusLost(FocusEvent e) {
				if (searchField.getText().isEmpty()) {
					searchField.setText("Tìm kiếm");
					searchField.setForeground(Color.GRAY);
				}
			}
		});

		table.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				handleTableClick();
			}
		});

		btnTaoNhanVien.addActionListener(e -> {
			JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(QuanLyNhanVien.this);
			// Hiển thị dialog và chờ cho đến khi đóng
			boolean result = TaoNhanVien.showDialog(parentFrame);

			// Nếu thêm thành công thì làm mới dữ liệu
			if (result == true) {
				loadDataToTable();
			}

		});
		btnChinhSuaNhanVien.addActionListener(e -> xuLyChinhSua());
		btnLoc.addActionListener(e -> handleFilter());
		btnRefresh.addActionListener(e -> refreshData());
		btnSearch.addActionListener(e -> handleSearch());

	}

	private void xuLyChinhSua() {
		String maNhanVien = handleTableClick();
		if (maNhanVien != null) {
        	JFrame parentFrame = (JFrame)SwingUtilities.getWindowAncestor(QuanLyNhanVien.this);
        	ChinhSuaNhanVien dialog = new ChinhSuaNhanVien(parentFrame, maNhanVien);
        	dialog.setVisible(true); // đợi chỉnh sửa xong

        	if (dialog.isSuccess()) {
        	    loadDataToTable();
        	}
        } else {
            JOptionPane.showMessageDialog(QuanLyNhanVien.this, 
                "Hãy nhấp chọn nhân viên trước!", 
                "Lỗi", 
                JOptionPane.WARNING_MESSAGE);
        }
	}
	
	private String handleTableClick() {
		int row = table.getSelectedRow();
		if (row != -1) {
			String maNhanVien = table.getValueAt(row, 1).toString();
			return maNhanVien;
		}
		return null;
	}

	public void loadDataToTable() {
		// Xóa dữ liệu cũ trong tableModel
		tableModel.setRowCount(0);
		danhSachNhanVien.clear();

		// Lấy danh sách khách hàng từ DAO
		ArrayList<NhanVien> dsNV;
		try {
			dsNV = new DAO_NhanVien().getTatCaNhanVien();
			// Nếu không có dữ liệu hoặc lỗi
			if (dsNV == null || dsNV.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Không có dữ liệu khách hàng", "Thông báo",
						JOptionPane.INFORMATION_MESSAGE);
				return;
			}
			// Thêm dữ liệu vào tableModel
			int stt = 1;
			for (NhanVien nv : dsNV) {
				Object[] row = { stt++, nv.getMaNhanVien(), nv.getTenNhanVien(),
						nv.getLoaiNhanVien().equals("QL") ? "Quản lý" : "Lễ Tân", nv.getNgayVaoLam(), nv.getsDT() , nv.getEmail(),
						nv.getTaiKhoan().getTenTaiKhoan() , nv.getTrangThai()};
				danhSachNhanVien.add(row);
				tableModel.addRow(row);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void refreshData() {
		loadDataToTable(); // Load lại từ database
		cbLoaiNhanVien.setSelectedIndex(0);
		cbTrangThai.setSelectedIndex(0);
		searchField.setText("Tìm kiếm");
		searchField.setForeground(Color.GRAY);
	}

	private void handleSearch() {
		String tuKhoa = searchField.getText().trim();
		try {
			if (tuKhoa.isEmpty() || tuKhoa.equalsIgnoreCase("Tìm kiếm")) {
				searchField.requestFocus();
				JOptionPane.showMessageDialog(QuanLyNhanVien.this, "Hãy nhập từ khóa để tìm kiếm!", "Lỗi",
						JOptionPane.WARNING_MESSAGE);
			} else {
				tableModel.setRowCount(0); // clear bảng hiện tại
				for (Object[] row : danhSachNhanVien) {
					String maNV = row[1].toString();
					String tenNV = row[2].toString();
					String emailNV = row[5].toString();

					if (maNV.contains(tuKhoa) || tenNV.contains(tuKhoa) || emailNV.contains(tuKhoa)) {
						tableModel.addRow(row);
					}
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	private void handleFilter() {
		if (danhSachNhanVien.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Không có dữ liệu nhân viên để lọc", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Lấy các giá trị lọc từ combobox
		int selectedLoaiNV = cbLoaiNhanVien.getSelectedIndex();
		int selectedTrangThai = cbTrangThai.getSelectedIndex();

		tableModel.setRowCount(0); // Xóa dữ liệu cũ trong bảng
		int count = 0;

		for (Object[] row : danhSachNhanVien) {
			String loaiNhanVien = row[3].toString(); // Cột loại nhân viên (index 3)
			String trangThai = row[8].toString(); // Cột trạng thái (index 8)

			boolean matchLoaiNV = false;
			boolean matchTrangThai = false;

			// Kiểm tra loại nhân viên
			switch (selectedLoaiNV) {
			case 0: // Tất cả
				matchLoaiNV = true;
				break;
			case 1: // Nhân viên lễ tân
				matchLoaiNV = loaiNhanVien.equalsIgnoreCase("LT") || loaiNhanVien.equalsIgnoreCase("Lễ Tân");
				break;
			case 2: // Quản lý
				matchLoaiNV = loaiNhanVien.equalsIgnoreCase("QL") || loaiNhanVien.equalsIgnoreCase("Quản Lý");
				break;
			}

			// Kiểm tra trạng thái
			switch (selectedTrangThai) {
			case 0: // Tất cả
				matchTrangThai = true;
				break;
			case 1: // Đang làm
				matchTrangThai = trangThai.equalsIgnoreCase("Đang làm");
				break;
			case 2: // Đã nghỉ
				matchTrangThai = trangThai.equalsIgnoreCase("Đã nghỉ");
				break;
			}

			// Nếu thỏa cả 2 điều kiện thì thêm vào bảng
			if (matchLoaiNV && matchTrangThai) {
				tableModel.addRow(row);
				count++;
			}
		}

		// Hiển thị thông báo nếu không có kết quả
		if (count == 0) {
			JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên nào phù hợp", "Thông báo",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}
}