package Gui;

import Service.RentalService;
import model.Customer;
import model.Vehicle;

import javax.swing.*;
import java.awt.*;

public class RentVehicleFrame extends JFrame {

    private RentalService service;

    public RentVehicleFrame(RentalService service) {

        this.service = service;

        setTitle("Rent Vehicle");
        setSize(450,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Rent Vehicle", JLabel.CENTER);
        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setOpaque(true);
        title.setBackground(new Color(255,140,0));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(100,50));

        add(title,BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(7,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JComboBox<Vehicle> vehicleBox = new JComboBox<>();

        for(Vehicle v : service.getAvailableVehicles()){
            vehicleBox.addItem(v);
        }

        JTextField nameField = new JTextField();
        JTextField aadhaarField = new JTextField();
        JTextField daysField = new JTextField();

        JButton rentBtn = new JButton("Rent Now");
        rentBtn.setBackground(new Color(255,153,0));

        panel.add(new JLabel("Select Vehicle:"));
        panel.add(vehicleBox);
        panel.add(new JLabel("Customer Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Aadhaar Number:"));
        panel.add(aadhaarField);
        panel.add(new JLabel("Days:"));
        panel.add(daysField);
        panel.add(rentBtn);

        add(panel,BorderLayout.CENTER);

        rentBtn.addActionListener(e -> {

            Vehicle selected = (Vehicle) vehicleBox.getSelectedItem();

            if(selected == null){
                JOptionPane.showMessageDialog(this,"No vehicles!");
                return;
            }

            String name = nameField.getText();
            String aadhaar = aadhaarField.getText();
            String daysText = daysField.getText();

            if(name.isEmpty() || aadhaar.isEmpty() || daysText.isEmpty()){
                JOptionPane.showMessageDialog(this,"Fill all fields!");
                return;
            }

            int days;
            try{
                days = Integer.parseInt(daysText);
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this,"Invalid days!");
                return;
            }

            Customer c = new Customer(name, aadhaar);

            boolean ok = service.rentVehicle(selected.getId(), c, days);

            if(ok){
                double total = selected.getPrice() * days;

                JOptionPane.showMessageDialog(this,
                        "✅ Rented Successfully!\nTotal Bill: ₹" + total);

                dispose();
            }else{
                JOptionPane.showMessageDialog(this,"❌ Failed!");
            }
            if(ok){

            double total = selected.getPrice() * days;

            // 🔥 SHOW BILL UI
            new BillFrame(
                    name,
                    aadhaar,
                    selected.getName(),
                    days,
                    selected.getPrice(),
                    total
            );

            dispose();
        }
                });

                setVisible(true);
            }
}