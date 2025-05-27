package gui;

import org.knowm.xchart.*;
import org.knowm.xchart.style.AxesChartStyler;
import org.knowm.xchart.style.CategoryStyler;
import org.knowm.xchart.style.Styler;
import com.toedter.calendar.JDateChooser;

import dao.DAO_HoaDon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class ThongKe extends JPanel {
    private JPanel controlPanel;
    private JPanel chartPanel;
    private XYChart chart;

    // JDateChooser components
    private JDateChooser dateFromChooser;
    private JDateChooser dateToChooser;

    public ThongKe() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245)); // Light background for modern look
        setBorder(new EmptyBorder(10, 10, 10, 10));

        // Initialize control panel
        initializeControlPanel();

        // Initialize chart panel
        initializeChartPanel();

        // Create initial chart
        createChart();

        // Display initial chart
        displayChart();
    }

    private void initializeControlPanel() {
        controlPanel = new JPanel();
        controlPanel.setLayout(new GridBagLayout());
        controlPanel.setBackground(new Color(255, 255, 255));
        controlPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100), 1, true),
                "Điều khiển",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                new Color(50, 50, 50)
        ));
        controlPanel.setPreferredSize(new Dimension(250, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Date chooser labels and components
        JLabel dateFromLabel = new JLabel("Từ ngày:");
        dateFromLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        dateFromChooser = new JDateChooser();
        dateFromChooser.setDateFormatString("dd/MM/yyyy");
        dateFromChooser.setPreferredSize(new Dimension(150, 30));
        dateFromChooser.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel dateToLabel = new JLabel("Đến ngày:");
        dateToLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        dateToChooser = new JDateChooser();
        dateToChooser.setDateFormatString("dd/MM/yyyy");
        dateToChooser.setPreferredSize(new Dimension(150, 30));
        dateToChooser.setFont(new Font("Arial", Font.PLAIN, 14));

        // Buttons with modern styling
        JButton revenueButton = createStyledButton("Thống kê doanh thu");
        JButton serviceButton = createStyledButton("Thống kê dịch vụ");
        JButton roomButton = createStyledButton("Thống kê phòng");

        // Add components to control panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        controlPanel.add(dateFromLabel, gbc);

        gbc.gridx = 1;
        controlPanel.add(dateFromChooser, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        controlPanel.add(dateToLabel, gbc);

        gbc.gridx = 1;
        controlPanel.add(dateToChooser, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        controlPanel.add(revenueButton, gbc);

        gbc.gridy = 3;
        controlPanel.add(serviceButton, gbc);

        gbc.gridy = 4;
        controlPanel.add(roomButton, gbc);

        add(controlPanel, BorderLayout.WEST);

        // Date chooser listeners
        dateToChooser.getDateEditor().addPropertyChangeListener("date", evt -> {
            Date from = dateFromChooser.getDate();
            Date to = dateToChooser.getDate();

            if (from != null && to != null) {
                Calendar fromCal = Calendar.getInstance();
                fromCal.setTime(from);
                Calendar minToDate = (Calendar) fromCal.clone();
                minToDate.add(Calendar.DATE, 1);

                if (to.before(minToDate.getTime())) {
                    dateToChooser.setDate(minToDate.getTime());
                }
            }
        });

        dateFromChooser.getDateEditor().addPropertyChangeListener("date", evt -> {
            Date selectedFromDate = dateFromChooser.getDate();

            if (selectedFromDate != null) {
                Calendar now = Calendar.getInstance();
                Calendar selectedCal = Calendar.getInstance();
                selectedCal.setTime(selectedFromDate);
                selectedCal.set(Calendar.HOUR_OF_DAY, now.get(Calendar.HOUR_OF_DAY));
                selectedCal.set(Calendar.MINUTE, now.get(Calendar.MINUTE));
                selectedCal.set(Calendar.SECOND, 0);
                selectedCal.set(Calendar.MILLISECOND, 0);
                dateFromChooser.setDate(selectedCal.getTime());

                Calendar minToDate = (Calendar) selectedCal.clone();
                minToDate.add(Calendar.DATE, 1);
                dateToChooser.setMinSelectableDate(minToDate.getTime());

                if (dateToChooser.getDate() == null || dateToChooser.getDate().before(minToDate.getTime())) {
                    dateToChooser.setDate(minToDate.getTime());
                }
            }
        });

        // Button action listeners
        revenueButton.addActionListener(e -> {
            Date startDate = dateFromChooser.getDate();
            Date endDate = dateToChooser.getDate();

            if (startDate == null || endDate == null) {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn cả ngày bắt đầu và ngày kết thúc", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate start = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().withDayOfMonth(1);
            LocalDate end = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().withDayOfMonth(endDate.getDate());
            LocalDateTime start2 = convertToLocalDateTime(startDate);
            LocalDateTime end2 = convertToLocalDateTime(endDate).withHour(23).withMinute(59).withSecond(59);

            int monthsBetween = Period.between(start, end).getMonths() + Period.between(start, end).getYears() * 12;
            try {
                if (monthsBetween > 3 && start.getYear() == end.getYear()) {
                    updateChart(createRealRevenueChart1(start, end));
                } else {
                    updateChart(createRealRevenueChart2(start2, end2));
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu doanh thu", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        serviceButton.addActionListener(e -> {
            Date startDate = dateFromChooser.getDate();
            Date endDate = dateToChooser.getDate();

            if (startDate == null || endDate == null) {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn cả ngày bắt đầu và ngày kết thúc", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            CategoryChart chart = createServiceUsageChart();
            if (chart != null) {
                updateCategoryChart(chart);
            }
        });

        roomButton.addActionListener(e -> {
            Date startDate = dateFromChooser.getDate();
            Date endDate = dateToChooser.getDate();

            if (startDate == null || endDate == null) {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn cả ngày bắt đầu và ngày kết thúc", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            CategoryChart chart = createRoomUsageChart();
            if (chart != null) {
                updateCategoryChart(chart);
            }
        });
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(0, 120, 215));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(30, 150, 245));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 120, 215));
            }
        });
        return button;
    }

    private void initializeChartPanel() {
        chartPanel = new JPanel();
        chartPanel.setLayout(new BorderLayout());
        chartPanel.setBackground(new Color(255, 255, 255));
        chartPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true));
        add(chartPanel, BorderLayout.CENTER);
    }

    private void createChart() {
        LocalDate start = LocalDate.now().withMonth(1).withDayOfYear(1);
        LocalDate end = LocalDate.now();
        LocalDateTime start2 = start.atTime(0, 0);
        LocalDateTime end2 = end.atTime(23, 59);

        int monthsBetween = Period.between(start, end).getMonths() + Period.between(start, end).getYears() * 12;
        try {
            if (monthsBetween > 3 && start.getYear() == end.getYear()) {
                updateChart(createRealRevenueChart1(start, end));
            } else {
                updateChart(createRealRevenueChart2(start2, end2));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu doanh thu ban đầu", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayChart() {
        XChartPanel<XYChart> chartPanelXChart = new XChartPanel<>(chart);
        chartPanel.removeAll();
        chartPanel.add(chartPanelXChart, BorderLayout.CENTER);
        chartPanel.revalidate();
        chartPanel.repaint();
    }

    private void updateChart(XYChart newChart) {
        chart = newChart;
        displayChart();
    }

    private void updateCategoryChart(CategoryChart newChart) {
        XChartPanel<CategoryChart> chartPanelXChart = new XChartPanel<>(newChart);
        chartPanel.removeAll();
        chartPanel.add(chartPanelXChart, BorderLayout.CENTER);
        chartPanel.revalidate();
        chartPanel.repaint();
    }

    public XYChart createRealRevenueChart1(LocalDate start, LocalDate end) throws SQLException {
        int monthsBetween = Period.between(start, end).getMonths() + Period.between(start, end).getYears() * 12;
        List<Integer> months = new ArrayList<>();
        List<String> monthLabels = new ArrayList<>();
        List<Double> totalRevenues = new ArrayList<>();
        List<Double> roomRevenues = new ArrayList<>();
        List<Double> serviceRevenues = new ArrayList<>();

        double totalRevenue = 0;
        double totalRoomRevenue = 0;
        double totalServiceRevenue = 0;

        for (int i = 0; i <= monthsBetween; i++) {
            LocalDate currentMonth = start.plusMonths(i);
            int monthValue = currentMonth.getMonthValue();
            LocalDateTime from = currentMonth.atStartOfDay();
            LocalDateTime to = currentMonth.withDayOfMonth(currentMonth.lengthOfMonth()).atTime(23, 59, 59);

            months.add(monthValue);
            monthLabels.add("Tháng " + monthValue);

            double monthlyRevenue = new DAO_HoaDon().tinhTongDoanhThu(from, to);
            totalRevenues.add(monthlyRevenue);
            totalRevenue += monthlyRevenue;

            double roomRevenue = new DAO_HoaDon().tinhDoanhThuPhong(from, to) + new DAO_HoaDon().tinhTongPhuThu(from, to);
            roomRevenues.add(roomRevenue);
            totalRoomRevenue += roomRevenue;

            double serviceRevenue = new DAO_HoaDon().tinhDoanhThuDichVu(from, to) + new DAO_HoaDon().tinhDoanhThuCombo(from, to);
            serviceRevenues.add(serviceRevenue);
            totalServiceRevenue += serviceRevenue;
        }

        DecimalFormat df = new DecimalFormat("#,### VNĐ");
        String formattedTotal = df.format(totalRevenue);
        String formattedRoomTotal = df.format(totalRoomRevenue);
        String formattedServiceTotal = df.format(totalServiceRevenue);

        XYChart chart = new XYChartBuilder()
                .width(800)
                .height(600)
                .title("Doanh Thu từ " + start.getMonthValue() + "/" + start.getYear() + " đến " + end.getMonthValue() + "/" + end.getYear())
                .xAxisTitle("Tháng")
                .yAxisTitle("Doanh Thu (VNĐ)")
                .theme(Styler.ChartTheme.Matlab)
                .build();

        chart.getStyler()
                .setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line)
                .setLegendVisible(true)
                .setLegendPosition(Styler.LegendPosition.InsideNE)
                .setPlotBackgroundColor(Color.WHITE)
                .setDecimalPattern("#,### VNĐ")
                .setChartTitleFont(new Font("Arial", Font.BOLD, 16))
                .setLegendFont(new Font("Arial", Font.PLAIN, 12))
                .setChartBackgroundColor(new Color(245, 245, 245))
                .setPlotBorderVisible(true);

        XYSeries totalSeries = chart.addSeries("Tổng doanh thu (" + formattedTotal + ")", months, totalRevenues);
        totalSeries.setLineColor(new Color(30, 144, 255));
        totalSeries.setLineWidth(2f);

        XYSeries roomSeries = chart.addSeries("Doanh thu phòng (" + formattedRoomTotal + ")", months, roomRevenues);
        roomSeries.setLineColor(new Color(220, 20, 60));
        roomSeries.setLineWidth(2f);

        XYSeries serviceSeries = chart.addSeries("Doanh thu dịch vụ (" + formattedServiceTotal + ")", months, serviceRevenues);
        serviceSeries.setLineColor(new Color(46, 139, 87));
        serviceSeries.setLineWidth(2f);

        chart.getStyler().setxAxisTickLabelsFormattingFunction(month -> {
            int index = months.indexOf(((Double) month).intValue());
            return (index >= 0 && index < monthLabels.size()) ? monthLabels.get(index) : "";
        });

        return chart;
    }

    public XYChart createRealRevenueChart2(LocalDateTime fromDate, LocalDateTime toDate) throws SQLException {
        long daysBetween = ChronoUnit.DAYS.between(fromDate.toLocalDate(), toDate.toLocalDate()) + 1;
        int groupBy = 1;
        String xAxisLabel = "Ngày";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM");

        if (daysBetween > 20) {
            groupBy = (int) Math.ceil(daysBetween / 20.0);
            if (groupBy >= 30) {
                groupBy = 0;
                xAxisLabel = "Tháng";
                formatter = DateTimeFormatter.ofPattern("MM/yyyy");
            } else {
                xAxisLabel = "Nhóm " + groupBy + " ngày";
            }
        }

        List<LocalDate> dates = new ArrayList<>();
        List<String> dateLabels = new ArrayList<>();
        LocalDate end = toDate.toLocalDate();

        if (groupBy == 0) {
            YearMonth currentMonth = YearMonth.from(fromDate);
            YearMonth endMonth = YearMonth.from(toDate);
            while (!currentMonth.isAfter(endMonth)) {
                LocalDate lastDay = currentMonth.atEndOfMonth();
                if (lastDay.isAfter(toDate.toLocalDate())) {
                    lastDay = toDate.toLocalDate();
                }
                dates.add(lastDay);
                dateLabels.add(currentMonth.format(formatter));
                currentMonth = currentMonth.plusMonths(1);
            }
        } else {
            LocalDate current = fromDate.toLocalDate();
            while (!current.isAfter(end)) {
                dates.add(current);
                dateLabels.add(current.format(formatter));
                current = groupBy > 1 ? current.plusDays(groupBy) : current.plusDays(1);
                if (current.isAfter(end)) {
                    current = end;
                }
                if (dates.size() >= 20) {
                    break;
                }
            }
        }

        List<Double> totalRevenues = new ArrayList<>();
        List<Double> roomRevenues = new ArrayList<>();
        List<Double> serviceRevenues = new ArrayList<>();
        double totalRevenue = 0;
        double totalRoomRevenue = 0;
        double totalServiceRevenue = 0;

        for (int i = 0; i < dates.size(); i++) {
            LocalDate startDay = dates.get(i);
            LocalDate endDay = (i < dates.size() - 1) ? dates.get(i + 1).minusDays(1) : end;
            LocalDateTime from = startDay.atStartOfDay();
            LocalDateTime to = endDay.atTime(23, 59, 59);

            double periodTotal = new DAO_HoaDon().tinhTongDoanhThu(from, to);
            double periodRoom = new DAO_HoaDon().tinhDoanhThuPhong(from, to) + new DAO_HoaDon().tinhTongPhuThu(from, to);
            double periodService = new DAO_HoaDon().tinhDoanhThuDichVu(from, to) + new DAO_HoaDon().tinhDoanhThuCombo(from, to);

            totalRevenues.add(periodTotal);
            roomRevenues.add(periodRoom);
            serviceRevenues.add(periodService);

            totalRevenue += periodTotal;
            totalRoomRevenue += periodRoom;
            totalServiceRevenue += periodService;
        }

        DecimalFormat df = new DecimalFormat("#,### VNĐ");
        String totalStr = df.format(totalRevenue);
        String roomStr = df.format(totalRoomRevenue);
        String serviceStr = df.format(totalServiceRevenue);

        XYChart chart = new XYChartBuilder()
                .width(1000)
                .height(600)
                .title(String.format("Doanh Thu Từ %s Đến %s",
                        fromDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                        toDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))))
                .xAxisTitle(xAxisLabel)
                .yAxisTitle("Doanh Thu")
                .build();

        ((AxesChartStyler) chart.getStyler()
                .setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line)
                .setLegendVisible(true)
                .setLegendPosition(Styler.LegendPosition.InsideNE)
                .setPlotBackgroundColor(Color.WHITE)
                .setDecimalPattern("#,### VNĐ"))
                .setXAxisLabelRotation(45)
                .setChartBackgroundColor(new Color(245, 245, 245))
                .setPlotBorderVisible(true);

        List<Integer> xData = new ArrayList<>();
        for (int i = 0; i < dates.size(); i++) {
            xData.add(i);
        }

        XYSeries totalSeries = chart.addSeries("Tổng: " + totalStr, xData, totalRevenues);
        totalSeries.setLineColor(new Color(30, 144, 255));
        totalSeries.setLineWidth(2f);

        XYSeries roomSeries = chart.addSeries("Phòng: " + roomStr, xData, roomRevenues);
        roomSeries.setLineColor(new Color(220, 20, 60));
        roomSeries.setLineWidth(2f);

        XYSeries serviceSeries = chart.addSeries("Dịch vụ: " + serviceStr, xData, serviceRevenues);
        serviceSeries.setLineColor(new Color(46, 139, 87));
        serviceSeries.setLineWidth(2f);

        chart.getStyler().setxAxisTickLabelsFormattingFunction(value -> {
            int index = ((Number) value).intValue();
            return (index < dateLabels.size()) ? dateLabels.get(index) : "";
        });

        return chart;
    }

    private LocalDateTime convertToLocalDateTime(java.util.Date dateToConvert) {
        return dateToConvert.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    public CategoryChart createServiceUsageChart() {
        Date startDate = dateFromChooser.getDate();
        Date endDate = dateToChooser.getDate();

        if (startDate == null || endDate == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn cả ngày bắt đầu và ngày kết thúc", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        LocalDateTime fromDate = convertToLocalDateTime(startDate);
        LocalDateTime toDate = convertToLocalDateTime(endDate).withHour(23).withMinute(59).withSecond(59);

        Map<String, Integer> usageMap;
        try {
            usageMap = new DAO_HoaDon().tinhSoLuongDichVu(fromDate, toDate);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu dịch vụ", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        if (usageMap == null || usageMap.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có dịch vụ nào được sử dụng trong khoảng thời gian này!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }

        List<String> serviceNames = new ArrayList<>(usageMap.keySet());
        List<Integer> usageCounts = new ArrayList<>(usageMap.values());

        CategoryChart chart = new CategoryChartBuilder()
                .width(800)
                .height(600)
                .title("Thống Kê Sử Dụng Dịch Vụ")
                .xAxisTitle("Dịch vụ")
                .yAxisTitle("Số lần sử dụng")
                .theme(Styler.ChartTheme.GGPlot2)
                .build();

        ((AxesChartStyler) ((CategoryStyler) ((CategoryStyler) chart.getStyler())
                .setLegendVisible(false)
                .setPlotBorderVisible(true)
                .setPlotBackgroundColor(Color.WHITE))
                .setAvailableSpaceFill(0.9)
                .setOverlapped(true)
                .setChartTitleFont(new Font("Arial", Font.BOLD, 16))
                .setBaseFont(new Font("Arial", Font.PLAIN, 12)))
                .setXAxisLabelRotation(45)
                .setBaseFont(new Font("Arial", Font.PLAIN, 12))
                .setDecimalPattern("#");

        chart.addSeries("Lượt sử dụng", serviceNames, usageCounts);

        return chart;
    }

    public CategoryChart createRoomUsageChart() {
        Date startDate = dateFromChooser.getDate();
        Date endDate = dateToChooser.getDate();

        if (startDate == null || endDate == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn cả ngày bắt đầu và ngày kết thúc", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        LocalDateTime fromDate = convertToLocalDateTime(startDate);
        LocalDateTime toDate = convertToLocalDateTime(endDate).withHour(23).withMinute(59).withSecond(59);

        Map<String, Integer> roomUsageMap;
        try {
            roomUsageMap = new DAO_HoaDon().tinhSoLanDungPhong(fromDate, toDate);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu phòng", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        if (roomUsageMap == null || roomUsageMap.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có phòng nào được sử dụng trong khoảng thời gian này!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }

        List<String> roomNames = new ArrayList<>(roomUsageMap.keySet());
        List<Integer> usageCounts = new ArrayList<>(roomUsageMap.values());

        CategoryChart chart = new CategoryChartBuilder()
                .width(800)
                .height(600)
                .title("Số Lần Sử Dụng Phòng")
                .xAxisTitle("Phòng")
                .yAxisTitle("Số Lần Dùng")
                .build();

        ((CategoryStyler) ((AxesChartStyler) ((CategoryStyler) chart.getStyler())
                .setLegendVisible(false))
                .setPlotGridHorizontalLinesVisible(false)
                .setPlotGridHorizontalLinesVisible(true)
                .setPlotBackgroundColor(Color.WHITE))
                .setAvailableSpaceFill(0.95)
                .setOverlapped(false)
                .setXAxisLabelRotation(45)
                .setChartTitleFont(new Font("Arial", Font.BOLD, 16))
                .setBaseFont(new Font("Arial", Font.PLAIN, 14))
                .setBaseFont(new Font("Arial", Font.PLAIN, 12))
                .setDecimalPattern("#");

        chart.addSeries("Lượt sử dụng", roomNames, usageCounts);

        return chart;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Thống Kê Doanh Thu");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 700);
            frame.add(new ThongKe());
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}