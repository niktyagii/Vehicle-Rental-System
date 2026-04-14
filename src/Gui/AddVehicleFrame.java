package Gui;

import Service.RentalService;
import model.Vehicle;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class AddVehicleFrame extends JFrame {

    private RentalService service;

    public AddVehicleFrame(RentalService service) {

        this.service = service;

        setTitle("Add Vehicle");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6,2,10,10));

        // Fields
        JTextField nameField = new JTextField();
        JTextField typeField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField imageField = new JTextField();

        JButton browseBtn = new JButton("Browse");
        JButton saveBtn = new JButton("Add Vehicle");

        // Labels
        add(new JLabel("Vehicle Name:"));
        add(nameField);

        add(new JLabel("Vehicle Type (SUV/Sedan):"));
        add(typeField);

        add(new JLabel("Price:"));
        add(priceField);

        add(new JLabel("Image:"));
        add(imageField);

        add(new JLabel(""));
        add(browseBtn);

        add(new JLabel(""));
        add(saveBtn);

        // ✅ Browse Image
        browseBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File("src/images/"));

            int result = chooser.showOpenDialog(this);

            if(result == JFileChooser.APPROVE_OPTION){

                File selected = chooser.getSelectedFile();

                // convert to resource path
                String path = "/images/" + selected.getName();

                imageField.setText(path);
            }
        });

        // ✅ Save Vehicle
        saveBtn.addActionListener(e -> {

            if(nameField.getText().isEmpty() ||
               typeField.getText().isEmpty() ||
               priceField.getText().isEmpty()){

                JOptionPane.showMessageDialog(this,"Fill all fields!");
                return;
            }

            double price;

            try{
                price = Double.parseDouble(priceField.getText());
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this,"Invalid price!");
                return;
            }

            Vehicle v = new Vehicle();
            v.setName(nameField.getText());
            v.setType(typeField.getText());
            v.setPrice(price);
            v.setAvailable(true);

            // image path fix
            String imgPath = imageField.getText();
            if(imgPath.isEmpty()){
                imgPath = "/images/car_suv.png"; // default
            }
            v.setImagePath(imgPath);

            service.addVehicle(v);

            JOptionPane.showMessageDialog(this,"Vehicle Added!");

            // clear
            nameField.setText("");
            typeField.setText("");
            priceField.setText("");
            imageField.setText("");
        });

        setVisible(true);
    }
}