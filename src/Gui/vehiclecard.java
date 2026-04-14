package Gui;

import javax.swing.*;
import java.awt.*;
import model.Vehicle;

public class vehiclecard extends JPanel {

    public vehiclecard(Vehicle v){

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(250,300));
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        setBackground(Color.WHITE);

        // IMAGE
        String imgPath = v.getImagePath();

        if(imgPath == null || imgPath.isEmpty()){
            if(v.getType().equalsIgnoreCase("SUV"))
                imgPath = "/images/car_suv.png";
            else if(v.getType().equalsIgnoreCase("Sedan"))
                imgPath = "/images/car_sedan.png";
            else
                imgPath = "/images/car_hatchback.png";
        }

        ImageIcon icon = new ImageIcon(getClass().getResource(imgPath));
        Image img = icon.getImage().getScaledInstance(200,120,Image.SCALE_SMOOTH);

        JLabel imageLabel = new JLabel(new ImageIcon(img));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        // NAME
        JLabel nameLabel = new JLabel(v.getName());
        nameLabel.setFont(new Font("Arial",Font.BOLD,16));
        nameLabel.setHorizontalAlignment(JLabel.CENTER);

        // PRICE
        JLabel priceLabel = new JLabel("₹" + v.getPrice() + "/day");
        priceLabel.setForeground(Color.RED);
        priceLabel.setHorizontalAlignment(JLabel.CENTER);

        // STATUS
        JLabel status = new JLabel(
                v.isAvailable() ? "Available" : "Rented"
        );
        status.setHorizontalAlignment(JLabel.CENTER);
        status.setForeground(v.isAvailable() ? Color.GREEN : Color.RED);

        JPanel infoPanel = new JPanel(new GridLayout(4,1));
        infoPanel.add(nameLabel);
        infoPanel.add(priceLabel);
        infoPanel.add(status);

        add(imageLabel, BorderLayout.NORTH);
        add(infoPanel, BorderLayout.CENTER);
    }
}