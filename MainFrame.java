package pack1;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Electricity Billing System - Dashboard");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton btnAddCustomer = new JButton("Add Customer");
        JButton btnGenerateBill = new JButton("Generate Bill");

        btnAddCustomer.addActionListener(e -> new CustomerForm().setVisible(true));
        btnGenerateBill.addActionListener(e -> new BillForm().setVisible(true));

        add(btnAddCustomer);
        add(btnGenerateBill);
    }
}
