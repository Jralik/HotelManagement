package gui;

import javax.swing.*;

public class TestUI {
    public static void main(String[] args) {
        // Create a JFrame to display the BookingApp
        JFrame frame = new JFrame("Test Booking App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 600);  // Set a suitable window size for the test

        // Add the BookingApp panel to the frame
        QuanLyDatPhong bookingApp = new QuanLyDatPhong();
        frame.add(bookingApp);

        // Set the frame to be visible
        frame.setVisible(true);
    }
}