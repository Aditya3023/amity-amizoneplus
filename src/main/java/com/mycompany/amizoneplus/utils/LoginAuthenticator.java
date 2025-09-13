import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginAuthenticator {
    public static boolean authenticateUser(String username, String password) {
        boolean isValidUser = false;
        String query = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                isValidUser = true;
                System.out.println("✅ Login Successful! Welcome, " + rs.getString("username"));
            } else {
                System.out.println("❌ Invalid Username or Password.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isValidUser;
    }
}
