package Gui;

import Service.RentalService;
import model.Vehicle;

import javax.swing.*;
import java.awt.*;

public class ReturnVehicleFrame extends JFrame {

    private RentalService service;

    public ReturnVehicleFrame(RentalService service) {

        this.service = service;

        setTitle("Return Vehicle");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // HEADER
        JLabel title = new JLabel("Return Vehicle", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setOpaque(true);
        title.setBackground(new Color(255,140,0));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(100, 50));

        add(title, BorderLayout.NORTH);

        // PANEL
        JPanel panel = new JPanel(new GridLayout(3,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JComboBox<Vehicle> vehicleBox = new JComboBox<>();

        // ✅ ONLY RENTED VEHICLES
        for(Vehicle v : service.getAllVehicles()){
            if(!v.isAvailable()){
                vehicleBox.addItem(v);
            }
        }

        JButton returnBtn = new JButton("Return Vehicle");
        returnBtn.setBackground(new Color(255,153,0));
        returnBtn.setFocusable(false);

        panel.add(new JLabel("Select Vehicle to Return:"));
        panel.add(vehicleBox);
        panel.add(returnBtn);

        add(panel, BorderLayout.CENTER);

        // RETURN LOGIC
        returnBtn.addActionListener(e -> {

            Vehicle selected = (Vehicle) vehicleBox.getSelectedItem();

            if(selected == null){
                JOptionPane.showMessageDialog(this,"No rented vehicles!");
                return;
            }

            boolean ok = service.returnVehicle(selected.getId());

            JOptionPane.showMessageDialog(this,
                    ok ? "Vehicle Returned Successfully!" : "Error!");

            dispose();
        });

        setVisible(true);
    }
}