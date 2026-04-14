package Gui;

import javax.swing.*;
import java.awt.*;

public class BillFrame extends JFrame {

    public BillFrame(String name, String aadhaar, String vehicle,
                     int days, double pricePerDay, double total){

        setTitle("Bill Receipt");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("RENTAL RECEIPT");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0,20)));

        panel.add(new JLabel("Customer: " + name));
        panel.add(new JLabel("Aadhaar: " + aadhaar));
        panel.add(new JLabel("Vehicle: " + vehicle));
        panel.add(new JLabel("Days: " + days));
        panel.add(new JLabel("Price/Day: ₹" + pricePerDay));

        panel.add(Box.createRigidArea(new Dimension(0,20)));

        JLabel totalLabel = new JLabel("TOTAL: ₹" + total);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(totalLabel);

        add(panel);

        setVisible(true);
    }
}