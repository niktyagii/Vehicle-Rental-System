package Gui;

import Service.RentalService;
import model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CustomerFrame extends JFrame {

    private RentalService service;

    // 🎨 Theme
    Color C3 = new Color(15,72,98);
    Color C5 = new Color(2,8,23);

    public CustomerFrame(RentalService service){

        this.service = service;

        setTitle("Customers");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        // HEADER
        JLabel title = new JLabel("Customer Records", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(C3);
        title.setPreferredSize(new Dimension(100,60));

        add(title, BorderLayout.NORTH);

        // TABLE
        String[] cols = {"Name", "Aadhaar"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        JTable table = new JTable(model);

        // 🎨 Table Styling
        table.setBackground(C5);
        table.setForeground(Color.WHITE);
        table.setRowHeight(30);
        table.setGridColor(C3);
        table.setSelectionBackground(C3);

        // LOAD DATA
        for(Customer c : service.getCustomers()){
            model.addRow(new Object[]{
                    c.getName(),
                    c.getAadhaar()
            });
        }

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        setVisible(true);
    }
}