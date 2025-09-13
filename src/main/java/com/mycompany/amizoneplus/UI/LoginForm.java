package com.mycompany.amizoneplus.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;   
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.mycompany.amizoneplus.utils.DatabaseConnection;

public class LoginForm extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel backgroundLabel;
    private Font poppinsFont;

    public LoginForm() {
        setTitle("Login - AmizonePlus");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Load Custom Font
        loadCustomFont();

        // Load Background Image
        ImageIcon backgroundImage = new ImageIcon("src/resources/university.jpg"); // Change path if needed
        backgroundLabel = new JLabel(backgroundImage);
        backgroundLabel.setLayout(new BorderLayout());
        setContentPane(backgroundLabel);

        // Create a semi-transparent black overlay for shadow effect
        JPanel overlayPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 100)); // Black shadow with 150 alpha (semi-transparent)
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        overlayPanel.setOpaque(false);
        overlayPanel.setLayout(new GridBagLayout()); // Center the form

        // Login Form Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setOpaque(false); // Keep transparent

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10); // Increased padding for better spacing

        JLabel usernameLabel = new JLabel("USERNAME:");
        usernameLabel.setForeground(Color.YELLOW);
        usernameLabel.setFont(poppinsFont.deriveFont(Font.BOLD, 18f)); // Bold and larger
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(usernameLabel, gbc);

        usernameField = new JTextField(15);
        usernameField.setFont(poppinsFont.deriveFont(Font.PLAIN, 16f));
        usernameField.setForeground(Color.BLACK);
        usernameField.setBackground(Color.LIGHT_GRAY);
        usernameField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // Added border
        gbc.gridx = 1;
        panel.add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("PASSWORD:");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(poppinsFont.deriveFont(Font.BOLD, 18f));
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(15);
        passwordField.setFont(poppinsFont.deriveFont(Font.PLAIN, 16f));
        passwordField.setForeground(Color.BLACK);
        passwordField.setBackground(Color.LIGHT_GRAY);
        passwordField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // Added border
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        loginButton = new JButton("LOGIN");
       loginButton.setFont(poppinsFont.deriveFont(Font.PLAIN, 16f)); // Use SemiBold font file

        loginButton.setBackground(new Color(0, 102, 204));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // More padding
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 0;
        gbc.anchor = GridBagConstraints.LINE_START; // Align to the left
        gbc.insets = new Insets(10, 60, 10, 10);
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticateUser();
            }
        });
        panel.add(loginButton, gbc);

        overlayPanel.add(panel);
        backgroundLabel.add(overlayPanel, BorderLayout.CENTER);
    }
// Add this inside your LoginForm class
public interface LoginSuccessListener {
    void onLoginSuccess();
}

private LoginSuccessListener loginSuccessListener;

public void setLoginSuccessListener(LoginSuccessListener listener) {
    this.loginSuccessListener = listener;
}

    private void authenticateUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        try (Connection conn = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM users WHERE username = ? AND password_hash = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Connection Error", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadCustomFont() {
        try {
            File fontFile = new File("Poppins-SemiBold.ttf"); // Change path if needed
            poppinsFont = Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.PLAIN, 16);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(poppinsFont);
        } catch (Exception e) {
            e.printStackTrace();
            poppinsFont = new Font("SansSerif", Font.PLAIN, 16); // Fallback font
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
