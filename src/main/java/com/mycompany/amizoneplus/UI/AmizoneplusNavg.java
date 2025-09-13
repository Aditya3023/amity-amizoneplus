package com.mycompany.amizoneplus.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class AmizoneplusNavg extends JPanel {
    public AmizoneplusNavg(ActionListener menuClickListener) {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(250, getHeight()));
        setBackground(new Color(30, 30, 30)); // Dark theme background
        
        // Logo Label
        JLabel logoLabel = new JLabel("AmizonePlus", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Poppins", Font.BOLD, 20));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        // Navigation Panel
        JPanel navItems = new JPanel();
        navItems.setLayout(new GridLayout(10, 1, 5, 5));
        navItems.setBackground(new Color(30, 30, 30));

        String[] menuItems = {"Home", "My Calendar", "My Course", "Registration", "Timetable", "My Faculty", "Examination", "Student Document", "Fee Detail", "Suggestion Box"};
        
        for (String item : menuItems) {
            JButton button = new JButton(item);
            button.setFont(new Font("Poppins", Font.PLAIN, 16));
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(50, 50, 50));
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.addActionListener(menuClickListener); // Attach action listener
            navItems.add(button);
        }
        
        // Adding components
        add(logoLabel, BorderLayout.NORTH);
        add(navItems, BorderLayout.CENTER);
    }
}
