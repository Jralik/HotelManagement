package gui;

import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;

class ThongKe extends JPanel {
    private JPanel controlPanel;
    private JPanel chartPanel;
    private XYChart chart;

    // Khai báo các JDateChooser
    private JDateChooser dateFromChooser;
    private JDateChooser dateToChooser;

    public ThongKe() {
        setLayout(new BorderLayout());

        // Panel điều khiển với GridBagLayout
        controlPanel = new JPanel();
        controlPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel dateFromLabel = new JLabel("Chọn ngày:");
        dateFromChooser = new JDateChooser();
        dateFromChooser.setDateFormatString("MM/dd/yyyy");
        dateFromChooser.setPreferredSize(new Dimension(150, 25));

        JLabel dateToLabel = new JLabel("To");
        dateToChooser = new JDateChooser();
        dateToChooser.setDateFormatString("MM/dd/yyyy");
        dateToChooser.setPreferredSize(new Dimension(150, 25));

        JButton revenueButton = new JButton("Thống kê doanh thu");
        JButton serviceButton = new JButton("Thống kê dịch vụ");
        JButton roomButton = new JButton("Thống kê phòng");

        // Đặt các thành phần vào controlPanel với GridBagConstraints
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

        // Panel biểu đồ
        chartPanel = new JPanel();
        chartPanel.setLayout(new BorderLayout());
        add(chartPanel, BorderLayout.CENTER);

        createChart();
        displayChart();

        revenueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateChart("Thống kê doanh thu", createSampleRevenueData());
            }
        });

        serviceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateChart("Thống kê dịch vụ", createSampleServiceData());
            }
        });

        roomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateChart("Thống kê phòng", createSampleRoomData());
            }
        });
    }

    private void createChart() {
        chart = new XYChartBuilder().width(800).height(600).title("Biểu đồ Doanh Thu")
                .xAxisTitle("Tháng").yAxisTitle("Doanh Thu").build();

        // Cấu hình biểu đồ
        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideSE);
        chart.getStyler().setAxisTitlesVisible(true);
        chart.getStyler().setChartBackgroundColor(Color.WHITE);
        chart.getStyler().setPlotBackgroundColor(new Color(240, 240, 240));
        chart.getStyler().setLegendBorderColor(Color.LIGHT_GRAY);
        chart.getStyler().setPlotBorderVisible(true);
        chart.getStyler().setPlotBorderColor(Color.GRAY);
        chart.getStyler().setAxisTickPadding(5);
        chart.getStyler().setAxisTickMarkLength(5);

        // Dữ liệu mẫu
        List<Integer> months = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        chart.addSeries("Doanh thu phòng", months, Arrays.asList(100, 150, 120, 180, 200, 160, 140, 220, 250, 230, 280, 300));
        chart.addSeries("Doanh thu DV", months, Arrays.asList(50, 70, 60, 90, 100, 80, 70, 110, 120, 115, 140, 150));
        chart.addSeries("Tổng doanh thu", months, Arrays.asList(150, 220, 180, 270, 300, 240, 210, 330, 370, 345, 420, 450));
    }

    private void displayChart() {
        // Sử dụng XChartPanel để hiển thị biểu đồ
        XChartPanel<XYChart> chartPanelXChart = new XChartPanel<>(chart);
        chartPanel.add(chartPanelXChart, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private void updateChart(String title, XYChart newData) {
        chartPanel.removeAll();
        chart = newData;
        chart.setTitle(title);
        displayChart();
    }

    // Dữ liệu mẫu
    private XYChart createSampleRevenueData() {
        XYChart newChart = new XYChartBuilder().width(800).height(600).title("Thống kê Doanh Thu")
                .xAxisTitle("Tháng").yAxisTitle("Doanh Thu").build();
        newChart.getStyler().setLegendPosition(Styler.LegendPosition.InsideSE);
        newChart.getStyler().setPlotBorderVisible(true);
        newChart.getStyler().setPlotBorderColor(Color.GRAY);
        List<Integer> months = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        newChart.addSeries("Doanh thu phòng", months, Arrays.asList(110, 160, 130, 190, 210, 170, 150, 230, 260, 240, 290, 310));
        newChart.addSeries("Doanh thu DV", months, Arrays.asList(60, 80, 70, 100, 110, 90, 80, 120, 130, 125, 150, 160));
        newChart.addSeries("Tổng doanh thu", months, Arrays.asList(170, 240, 200, 290, 320, 260, 230, 350, 390, 365, 440, 470));
        return newChart;
    }

    private XYChart createSampleServiceData() {
        XYChart newChart = new XYChartBuilder().width(800).height(600).title("Thống kê Dịch Vụ")
                .xAxisTitle("Tháng").yAxisTitle("Doanh Thu Dịch Vụ").build();
        newChart.getStyler().setLegendPosition(Styler.LegendPosition.InsideSE);
        newChart.getStyler().setPlotBorderVisible(true);
        newChart.getStyler().setPlotBorderColor(Color.GRAY);
        List<Integer> months = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        newChart.addSeries("Dịch vụ A", months, Arrays.asList(30, 40, 35, 45, 50, 42, 38, 55, 60, 58, 65, 70));
        newChart.addSeries("Dịch vụ B", months, Arrays.asList(20, 30, 25, 35, 40, 32, 28, 45, 50, 47, 55, 60));
        return newChart;
    }

    private XYChart createSampleRoomData() {
        XYChart newChart = new XYChartBuilder().width(800).height(600).title("Thống kê Phòng")
                .xAxisTitle("Tháng").yAxisTitle("Doanh Thu Phòng").build();
        newChart.getStyler().setLegendPosition(Styler.LegendPosition.InsideSE);
        newChart.getStyler().setPlotBorderVisible(true);
        newChart.getStyler().setPlotBorderColor(Color.GRAY);
        List<Integer> months = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        newChart.addSeries("Phòng loại 1", months, Arrays.asList(60, 80, 70, 90, 100, 85, 75, 110, 120, 115, 130, 140));
        newChart.addSeries("Phòng loại 2", months, Arrays.asList(40, 60, 50, 70, 80, 65, 55, 90, 100, 95, 110, 120));
        return newChart;
    }
}