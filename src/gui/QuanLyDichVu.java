package gui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import dao.DAO_ComboDichVu;
import dao.DAO_DichVu;
import entity.ComBoDichVu;
import entity.DichVu;
import overlayUI.*;

import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.text.Normalizer;

public class QuanLyDichVu extends JPanel {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    private JComboBox<String> cbLoaiDichVu, cbTrangThai;
    private JButton btnRefresh;
    private JButton btnTaoDichVu, btnTaoCombo, btnChinhSua, btnCombo;
    
    private static final Color BUTTON_COLOR = new Color(70, 130, 180); // #4682B4
    private static final Color INPUT_BORDER_OUTER = new Color(169, 169, 169); // #A9A9A9
    private static final Color INPUT_BORDER_INNER = new Color(211, 211, 211); // #D3D3D3

    public QuanLyDichVu() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        add(initTopPanel(), BorderLayout.NORTH);
        add(initTablePanel(), BorderLayout.CENTER);
        add(initBottomPanel(), BorderLayout.SOUTH);

        addEventListeners();
        loadDataToTable();
    }

    private JPanel initTopPanel() {
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Border doubleBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(INPUT_BORDER_OUTER, 1),
                BorderFactory.createLineBorder(INPUT_BORDER_INNER, 2)
            );
        
        gbc.gridy = 0; gbc.gridx = 0; gbc.gridwidth = 4;
        searchField = new JTextField("Tìm kiếm");
        searchField.setForeground(Color.GRAY);
        searchField.setPreferredSize(new Dimension(300, 30));
        searchField.setBorder(doubleBorder);
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));
        topPanel.add(searchField, gbc);

        gbc.gridwidth = 1; gbc.gridx = 4;
        btnRefresh = new JButton("↻");
        btnRefresh.setPreferredSize(new Dimension(60, 30));
        btnRefresh.setBackground(BUTTON_COLOR);
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        btnRefresh.setBorder(doubleBorder);
        topPanel.add(btnRefresh, gbc);

        gbc.gridy = 1; gbc.gridx = 0;
        topPanel.add(new JLabel("Loại dịch vụ:"), gbc);

        gbc.gridx = 1;
        cbLoaiDichVu = new JComboBox<>(new String[]{"Tất cả", "Dịch vụ", "ComBo"});
        cbLoaiDichVu.setPreferredSize(new Dimension(130, 25));
        topPanel.add(cbLoaiDichVu, gbc);

        gbc.gridx = 2;
        topPanel.add(new JLabel("Trạng thái:"), gbc);
        
        Border line1 = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY);
        Border space = BorderFactory.createEmptyBorder(0, 0, 1, 0);
        Border doubleBottom = BorderFactory.createCompoundBorder(line1, BorderFactory.createCompoundBorder(space, line1));
        topPanel.setBorder(doubleBottom);

        gbc.gridx = 3;
        cbTrangThai = new JComboBox<>(new String[]{"Tất cả", "Đang hoạt động", "Không còn hoạt động"});
        cbTrangThai.setPreferredSize(new Dimension(130, 25));
        topPanel.add(cbTrangThai, gbc);

        return topPanel;
    }

    private JScrollPane initTablePanel() {
        String[] columnNames = {"STT", "Mã dịch vụ/Combo", "Tên dịch vụ /Combo",
            "Trạng thái", "Giá dịch vụ/Combo", "Mô tả"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(tableModel);
        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(Color.BLACK);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setReorderingAllowed(false);
        table.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        table.getColumnModel().getColumn(0).setPreferredWidth(30);

        JScrollPane sp = new JScrollPane(table,
            JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        sp.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
        return sp;
    }

    private JPanel initBottomPanel() {
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        bottom.setBackground(Color.WHITE);
        
        // Thêm viền 2 gạch phía trên
        Border line2 = BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY);
        Border space1 = BorderFactory.createEmptyBorder(1, 0, 0, 0);
        Border doubleTop = BorderFactory.createCompoundBorder(line2, BorderFactory.createCompoundBorder(space1, line2));
        bottom.setBorder(doubleTop);

        btnTaoDichVu  = createStyledButton("Tạo dịch vụ");
        btnTaoCombo   = createStyledButton("Tạo combo");
        btnChinhSua   = createStyledButton("Chỉnh sửa dịch vụ");
        btnCombo      = createStyledButton("Chỉnh sửa Combo");
        
        btnTaoDichVu.setBackground(new Color(70, 130, 180));
        btnTaoCombo.setBackground(new Color(70, 130, 180));
        btnChinhSua.setBackground(new Color(70, 130, 180));
        btnCombo.setBackground(new Color(70, 130, 180));

        bottom.add(btnTaoDichVu);
        bottom.add(btnTaoCombo);
        bottom.add(btnChinhSua);
        bottom.add(btnCombo);

        return bottom;
    }

    private JButton createStyledButton(String txt) {
        JButton b = new JButton(txt);
        Dimension d = b.getPreferredSize();
        b.setPreferredSize(new Dimension(d.width + 20, 40));
        b.setBackground(new Color(40, 60, 80));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setFocusPainted(false);
        return b;
    }

    private void addEventListeners() {
        searchField.addFocusListener(new FocusAdapter(){
            public void focusGained(FocusEvent e){
                if (searchField.getText().equals("Tìm kiếm")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e){
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Tìm kiếm");
                    searchField.setForeground(Color.GRAY);
                }
            }
        });
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { timKiem(searchField.getText()); }
            public void removeUpdate(DocumentEvent e) { timKiem(searchField.getText()); }
            public void changedUpdate(DocumentEvent e) { timKiem(searchField.getText()); }
        });

        cbLoaiDichVu.addActionListener(e -> locDuLieu());
        cbTrangThai.addActionListener(e -> locDuLieu());

        btnTaoDichVu.addActionListener(e -> new TaoDichVu());
        btnTaoCombo.addActionListener(e -> new TaoComBo());
        btnRefresh.addActionListener(e -> loadDataToTable());

        btnChinhSua.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String code = table.getValueAt(row, 1).toString();
                if (code.startsWith("DV")) {
                    DAO_DichVu dao = new DAO_DichVu();
                    DichVu dv = dao.timDichVuTheoMa(code);
                    if (dv != null) {
                        new ChinhSuaDichVu(dv);
                        
                    } else {
                        JOptionPane.showMessageDialog(null, "Không tìm thấy dịch vụ với mã: " + code);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Vui lòng chọn một dịch vụ thay vì chọn combo");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn một dòng để chỉnh sửa.");
            }
        });

        btnCombo.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String code = table.getValueAt(row, 1).toString();
                if (code.startsWith("CB")) {
                    DAO_ComboDichVu dao = new DAO_ComboDichVu();
                    ComBoDichVu cb = dao.timComboTheoMa(code);
                    if (cb != null) {
                        new ChinhSuaComBo(cb);
                    } else {
                        JOptionPane.showMessageDialog(null, "Không tìm thấy combo với mã: " + code);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Vui lòng chọn một combo thay vì chọn dịch vụ");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn một dòng để chỉnh sửa.");
            }
        });

    }

    private void timKiem(String keyword) {
        keyword = keyword.trim();
        if (keyword.equalsIgnoreCase("Tìm kiếm")) keyword = "";
        String keywordNormalized = removeDiacritics(keyword);

        tableModel.setRowCount(0);
        int stt = 1;

        for (DichVu dv : new DAO_DichVu().layDanhSachTatCaDichVu()) {
            String ma = dv.getMaDichVu();
            String ten = dv.getTenDichVu();
            String moTa = dv.getMota();
            String trangThai = dv.getTrangThai() ? "Đang hoạt động" : "Không còn hoạt động";
            String gia = String.format("%,.0f VNĐ", dv.getGiaDichVu());

            if (removeDiacritics(ma).contains(keywordNormalized) ||
                removeDiacritics(ten).contains(keywordNormalized) ||
                removeDiacritics(moTa).contains(keywordNormalized) ||
                removeDiacritics(gia).contains(keywordNormalized)) {

                tableModel.addRow(new Object[]{ stt++, ma, ten, trangThai, gia, moTa });
            }
        }

        for (ComBoDichVu cb : new DAO_ComboDichVu().getAllCombo()) {
            String ma = cb.getMaComBo();
            String ten = cb.getTenComBo();
            String moTa = cb.getMoTa();
            String trangThai = cb.getTrangThai() ? "Đang hoạt động" : "Không còn hoạt động";
            String gia = String.format("%,.0f VNĐ", cb.getGiaTien());

            if (removeDiacritics(ma).contains(keywordNormalized) ||
                removeDiacritics(ten).contains(keywordNormalized) ||
                removeDiacritics(moTa).contains(keywordNormalized) ||
                removeDiacritics(gia).contains(keywordNormalized)) {

                tableModel.addRow(new Object[]{ stt++, ma, ten, trangThai, gia, moTa });
            }
        }
    }

    private void locDuLieu() {
        String loai = cbLoaiDichVu.getSelectedItem().toString();
        String trangThai = cbTrangThai.getSelectedItem().toString();

        tableModel.setRowCount(0);
        int stt = 1;

        if (loai.equals("Tất cả") || loai.equals("Dịch vụ")) {
            for (DichVu dv : new DAO_DichVu().layDanhSachTatCaDichVu()) {
                if (trangThai.equals("Tất cả") ||
                   (trangThai.equals("Đang hoạt động") && dv.getTrangThai()) ||
                   (trangThai.equals("Không còn hoạt động") && !dv.getTrangThai())) {
                    tableModel.addRow(new Object[]{
                        stt++,
                        dv.getMaDichVu(),
                        dv.getTenDichVu(),
                        dv.getTrangThai() ? "Đang hoạt động" : "Không còn hoạt động",
                        String.format("%,.0f VNĐ", dv.getGiaDichVu()),
                        dv.getMota()
                    });
                }
            }
        }

        if (loai.equals("Tất cả") || loai.equals("ComBo")) {
            for (ComBoDichVu cb : new DAO_ComboDichVu().getAllCombo()) {
                if (trangThai.equals("Tất cả") ||
                   (trangThai.equals("Đang hoạt động") && cb.getTrangThai()) ||
                   (trangThai.equals("Không còn hoạt động") && !cb.getTrangThai())) {
                    tableModel.addRow(new Object[]{
                        stt++,
                        cb.getMaComBo(),
                        cb.getTenComBo(),
                        cb.getTrangThai() ? "Đang hoạt động" : "Không còn hoạt động",
                        String.format("%,.0f VNĐ", cb.getGiaTien()),
                        cb.getMoTa()
                    });
                }
            }
        }
    }

    private void loadDataToTable() {
        tableModel.setRowCount(0);
        int stt = 1;

        DAO_DichVu daoDV = new DAO_DichVu();
        for (DichVu dv : daoDV.layDanhSachTatCaDichVu()) {
            tableModel.addRow(new Object[]{
                stt++,
                dv.getMaDichVu(),
                dv.getTenDichVu(),
                dv.getTrangThai() ? "Đang hoạt động" : "Không còn hoạt động",
                String.format("%,.0f VNĐ", dv.getGiaDichVu()),
                dv.getMota()
            });
        }

        DAO_ComboDichVu daoCB = new DAO_ComboDichVu();
        for (ComBoDichVu cb : daoCB.getAllCombo()) {
            tableModel.addRow(new Object[]{
                stt++,
                cb.getMaComBo(),
                cb.getTenComBo(),
                cb.getTrangThai() ? "Đang hoạt động" : "Không còn hoạt động",
                String.format("%,.0f VNĐ", cb.getGiaTien()),
                cb.getMoTa()
            });
        }
    }

    private String removeDiacritics(String input) {
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        return normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }
}
