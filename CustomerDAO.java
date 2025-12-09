package pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerDAO {
    public static void addCustomer(String name, String meterNumber, String address, String email, String phone) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO customer (name, meter_number, address, email, phone) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, meterNumber);
            ps.setString(3, address);
            ps.setString(4, email);
            ps.setString(5, phone);
            ps.executeUpdate();
            ps.close();
            con.close();
            System.out.println("Customer Registered Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
