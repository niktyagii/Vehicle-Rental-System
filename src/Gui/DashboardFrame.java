package Gui;

import javax.swing.*;
import java.awt.*;
import Service.RentalService;

public class DashboardFrame extends JFrame {

    RentalService service;

    public DashboardFrame(RentalService service){

        this.service = service;

        setTitle("Vehicle Rental Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ✅ BACKGROUND PANEL (FIXED)
        JPanel background = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bg = new ImageIcon(getClass().getResource("/images/dashboardbg.png"));
                g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        setContentPane(background);

        createHeader(background);
        createDashboardCards(background);

        setVisible(true);
    }

    private void createHeader(JPanel background){

        JPanel header = new JPanel();
        header.setBackground(new Color(240,128,0));
        header.setPreferredSize(new Dimension(100,80));

        JLabel title = new JLabel("Vehicle Rental System Dashboard");
        title.setFont(new Font("Arial",Font.BOLD,28));
        title.setForeground(Color.WHITE);

        header.add(title);

        background.add(header,BorderLayout.NORTH);
    }

    private void createDashboardCards(JPanel background){

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2,3,30,30));
        panel.setBorder(BorderFactory.createEmptyBorder(50,100,50,100));
        panel.setOpaque(false); // transparent

        // ✅ ONLY IMAGE NAME (NOT FULL PATH)
        panel.add(createCard("Add Vehicle","addvehicle.png"));
        panel.add(createCard("Rent Vehicle","rentvehicle.png"));
        panel.add(createCard("Return Vehicle","returnvehicle.png"));
        panel.add(createCard("View Vehicles","viewvehicle.png"));
        panel.add(createCard("Customers","customer.png"));
        panel.add(createCard("Reports","report.png"));

        background.add(panel,BorderLayout.CENTER);
    }

    private JPanel createCard(String title, String imageName){

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(255,153,0,200));
        card.setBorder(BorderFactory.createLineBorder(Color.WHITE,2));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // ✅ IMAGE FIXED
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/" + imageName));
        Image img = icon.getImage().getScaledInstance(100,100,Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(img));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        JLabel text = new JLabel(title);
        text.setHorizontalAlignment(JLabel.CENTER);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("Arial",Font.BOLD,18));

        card.add(imageLabel, BorderLayout.CENTER);
        card.add(text, BorderLayout.SOUTH);

        // ✅ CLICK ACTION (WORKING)
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {

                System.out.println("Clicked: " + title); // DEBUG

                switch(title){

                    case "Add Vehicle":
                        new AddVehicleFrame(service);
                        break;

                    case "Rent Vehicle":
                        new RentVehicleFrame(service);
                        break;

                    case "Return Vehicle":
                        new ReturnVehicleFrame(service);
                        break;

                    case "View Vehicles":
                        new VehicleGallery(service);
                        break;
                    
                    case "Reports":
                        new ReportsFrame(service);
                        break;
                    
                    case "Customers":
                        new CustomerFrame(service);
                        break;

                    default:
                        JOptionPane.showMessageDialog(card, title);
                }
            }
        });

        return card;
    }
}