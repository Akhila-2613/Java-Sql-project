package pack1;


import java.sql.*;

public class LoginDAO {
    public static boolean authenticate(String username, String password) {
        boolean isValid = false;
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM login WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            isValid = rs.next();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isValid;
    }
}
