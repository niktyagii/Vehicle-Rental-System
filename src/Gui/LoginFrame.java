package Gui;

import javax.swing.*;
import java.awt.*;
import Service.RentalService;

public class LoginFrame extends JFrame {

    RentalService service;

    public LoginFrame(RentalService service) {

        this.service = service;

        setTitle("Vehicle Rental Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ✅ BACKGROUND PANEL (FIXED)
        JPanel background = new JPanel(new GridBagLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bg = new ImageIcon(getClass().getResource("/images/background.png"));
                g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        setContentPane(background);

        // LOGIN BOX
        JPanel loginBox = new JPanel();
        loginBox.setPreferredSize(new Dimension(350,300));
        loginBox.setBackground(new Color(0,0,0,180));
        loginBox.setLayout(new GridLayout(5,1,10,10));
        loginBox.setBorder(BorderFactory.createEmptyBorder(20,30,20,30));

        JLabel title = new JLabel("Vehicle Rental Login");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial",Font.BOLD,20));
        title.setHorizontalAlignment(JLabel.CENTER);

        JTextField user = new JTextField();
        user.setBorder(BorderFactory.createTitledBorder("Username"));

        JPasswordField pass = new JPasswordField();
        pass.setBorder(BorderFactory.createTitledBorder("Password"));

        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(255,153,0));
        loginBtn.setFont(new Font("Arial",Font.BOLD,16));
        loginBtn.setFocusable(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginBox.add(title);
        loginBox.add(user);
        loginBox.add(pass);
        loginBox.add(new JLabel());
        loginBox.add(loginBtn);

        background.add(loginBox);

        // ✅ LOGIN LOGIC (WORKING)
        loginBtn.addActionListener(e -> {

            System.out.println("Login Clicked"); // DEBUG

            String username = user.getText();
            String password = new String(pass.getPassword());

            if(username.equals("admin") && password.equals("123")){

                new DashboardFrame(service);
                dispose();

            } else {

                JOptionPane.showMessageDialog(this,"Invalid Login");

            }
        });

        setVisible(true);
    }
}