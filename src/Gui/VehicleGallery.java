package Gui;

import javax.swing.*;
import java.awt.*;
import Service.RentalService;
import model.Vehicle;

public class VehicleGallery extends JFrame {

    RentalService service;
    JPanel vehiclePanel;

    public VehicleGallery(RentalService service){

        this.service = service;

        setTitle("Vehicle Gallery");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ✅ HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(255,140,0));
        header.setPreferredSize(new Dimension(100,60));

        JLabel title = new JLabel("Available Vehicles");
        title.setFont(new Font("Arial",Font.BOLD,24));
        title.setForeground(Color.WHITE);

        header.add(title);
        add(header, BorderLayout.NORTH);

        // ✅ VEHICLE PANEL
        vehiclePanel = new JPanel();
        vehiclePanel.setLayout(new GridLayout(0,4,20,20));
        vehiclePanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        vehiclePanel.setBackground(Color.WHITE);

        loadVehicles();

        JScrollPane scroll = new JScrollPane(vehiclePanel);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadVehicles(){

        vehiclePanel.removeAll();

        for(Vehicle v : service.getAllVehicles()){
           vehiclePanel.add(new vehiclecard(v));
        }

        vehiclePanel.revalidate();
        vehiclePanel.repaint();
    }

    public void refresh(){
        loadVehicles();
    }
}