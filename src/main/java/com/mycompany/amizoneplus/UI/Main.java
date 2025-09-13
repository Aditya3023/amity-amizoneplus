package com.mycompany.amizoneplus.UI;


import com.mycompany.amizoneplus.UI.MainUI;
import com.mycompany.amizoneplus.UI.AmizoneplusNavg;
import com.mycompany.amizoneplus.UI.LoginForm;



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Main {
    private static JPanel contentPanel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginForm loginForm = new LoginForm();
            loginForm.setVisible(true);

            loginForm.setLoginSuccessListener(() -> {
                loginForm.dispose(); // Close login window
                
                // Main frame
                JFrame mainFrame = new JFrame("AmizonePlus");
                mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                mainFrame.setSize(1200, 700);
                
                contentPanel = new JPanel();
                contentPanel.setBackground(Color.WHITE);
                contentPanel.setLayout(new BorderLayout());

                // Navigation panel with button click handling
                AmizoneplusNavg navPanel = new AmizoneplusNavg(e -> switchPanel(((JButton) e.getSource()).getText()));
                
                mainFrame.add(navPanel, BorderLayout.WEST);
                mainFrame.add(contentPanel, BorderLayout.CENTER);

                mainFrame.setVisible(true);
            });
        });
    }

    private static void switchPanel(String menuItem) {
        contentPanel.removeAll();
        JLabel label = new JLabel("You selected: " + menuItem, SwingConstants.CENTER);
        label.setFont(new Font("Poppins", Font.BOLD, 24));
        contentPanel.add(label);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
}
