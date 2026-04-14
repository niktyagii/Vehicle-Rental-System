package Gui;

import Service.RentalService;

import javax.swing.*;
import java.awt.*;

public class ReportsFrame extends JFrame {

    public ReportsFrame(RentalService service){

        setTitle("Reports");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        // HEADER
        JLabel title = new JLabel("System Reports", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setOpaque(true);
        title.setBackground(new Color(255,140,0));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(100, 60));

        add(title, BorderLayout.NORTH);

        // CONTENT
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel total = new JLabel("Total Vehicles: " + service.getTotalVehicles());
        JLabel available = new JLabel("Available Vehicles: " + service.getAvailableCount());
        JLabel rented = new JLabel("Rented Vehicles: " + service.getRentedCount());
        JLabel revenue = new JLabel("Total Revenue: ₹" + service.getTotalRevenue());

        total.setFont(new Font("Arial", Font.BOLD, 16));
        available.setFont(new Font("Arial", Font.BOLD, 16));
        rented.setFont(new Font("Arial", Font.BOLD, 16));
        revenue.setFont(new Font("Arial", Font.BOLD, 16));

        panel.add(total);
        panel.add(available);
        panel.add(rented);
        panel.add(revenue);

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }
}