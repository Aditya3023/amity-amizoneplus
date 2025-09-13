import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Scanner;

public class LoginSystem {
    private HashMap<String, User> users;

    public LoginSystem() {
        users = new HashMap<>();
    }

    // Register new users
    public void registerUser(String username, String password, String role) throws NoSuchAlgorithmException {
        if (!users.containsKey(username)) {
            users.put(username, new User(username, password, role));
            System.out.println(" User registered successfully!");
        } else {
            System.out.println(" Username already exists!");
        }
    }

    // Authenticate login
    public User login(String username, String password) throws NoSuchAlgorithmException {
        if (users.containsKey(username)) {
            User user = users.get(username);
            if (user.checkPassword(password)) {
                System.out.println(" Login successful! Welcome, " + username);
                return user;
            }
        }
        System.out.println(" Invalid username or password!");
        return null;
    }

    public static void main(String[] args) throws NoSuchAlgorithmException {
        LoginSystem loginSystem = new LoginSystem();
        Scanner scanner = new Scanner(System.in);

        // Pre-registering users (for testing)
        loginSystem.registerUser("admin1", "adminpass", "admin");
        loginSystem.registerUser("adi", "mypassword", "student");

        System.out.println("\n Welcome to the Login System!");
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        User loggedInUser = loginSystem.login(username, password);

        if (loggedInUser != null) {
            if ("admin".equals(loggedInUser.getRole())) {
                System.out.println(" Admin Access Granted!");
            } else if ("student".equals(loggedInUser.getRole())) {
                System.out.println(" Student Access Granted!");
            }
        }
    }
}
