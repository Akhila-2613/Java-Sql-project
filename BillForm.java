package pack1;

import javax.swing.*;
import java.awt.*;

public class BillForm extends JFrame {
    private JTextField txtMeter, txtMonth, txtUnits;

    public BillForm() {
        setTitle("Generate Bill");
        setSize(300, 200);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Meter Number:"));
        txtMeter = new JTextField();
        add(txtMeter);

        add(new JLabel("Month:"));
        txtMonth = new JTextField();
        add(txtMonth);

        add(new JLabel("Units Consumed:"));
        txtUnits = new JTextField();
        add(txtUnits);

        JButton btnGenerate = new JButton("Generate Bill");
        add(btnGenerate);

        btnGenerate.addActionListener(e -> {
            String meter = txtMeter.getText();
            String month = txtMonth.getText();
            int units = Integer.parseInt(txtUnits.getText());
            
            BillDAO.generateBill(meter, month, units);
            
            JOptionPane.showMessageDialog(this, "Bill Generated Successfully!");
            this.dispose();
        });
    }
}
