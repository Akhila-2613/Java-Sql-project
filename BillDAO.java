package pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BillDAO {
    public static void generateBill(String meterNumber, String month, int units) {
        double amount = BillCalculator.calculateBill(units);
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO bill (meter_number, month, units, amount, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, meterNumber);
            ps.setString(2, month);
            ps.setInt(3, units);
            ps.setDouble(4, amount);
            ps.setString(5, "Unpaid");
            ps.executeUpdate();
            ps.close();
            con.close();
            System.out.println("Bill Generated Successfully! Amount: Rs. " + amount);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
