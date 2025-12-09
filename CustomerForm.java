package pack1;

import javax.swing.*;
import java.awt.*;

public class CustomerForm extends JFrame {
    private JTextField txtName, txtMeter, txtAddress, txtEmail, txtPhone;

    public CustomerForm() {
        setTitle("Add Customer");
        setSize(300, 300);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Meter Number:"));
        txtMeter = new JTextField();
        add(txtMeter);

        add(new JLabel("Address:"));
        txtAddress = new JTextField();
        add(txtAddress);

        add(new JLabel("Email:"));
        txtEmail = new JTextField();
        add(txtEmail);

        add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        add(txtPhone);

        JButton btnSave = new JButton("Save");
        add(btnSave);

        btnSave.addActionListener(e -> {
            String name = txtName.getText();
            String meter = txtMeter.getText();
            String address = txtAddress.getText();
            String email = txtEmail.getText();
            String phone = txtPhone.getText();
            
            CustomerDAO.addCustomer(name, meter, address, email, phone);
            
            JOptionPane.showMessageDialog(this, "Customer Added Successfully!");
            this.dispose();
        });
    }
}
