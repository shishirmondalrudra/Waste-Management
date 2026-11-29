package com.example.wastemanagement.reham_2330814.ui;

import javax.swing.*;
import java.awt.*;


public class RecyclingManagerDashboard extends JFrame {

    public RecyclingManagerDashboard() {

        setTitle("Recycling Center Manager Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel heading = new JLabel(
                "RECYCLING CENTER MANAGER DASHBOARD",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel menuPanel = new JPanel(new GridLayout(4, 2, 15, 15));

        String[] buttons = {
                "View Daily Recycling Activities",
                "View Incoming Waste Records",
                "Assign Employee Tasks",
                "Monitor Recycling Progress",
                "Update Recycling Schedule",
                "Manage Resources",
                "Manage Complaints",
                "Generate Operational Reports"
        };

        for (String buttonName : buttons) {

            JButton button = new JButton(buttonName);

            button.addActionListener(e ->
                    JOptionPane.showMessageDialog(
                            this,
                            buttonName + " Module Selected"
                    )
            );

            menuPanel.add(button);
        }

        mainPanel.add(heading, BorderLayout.NORTH);
        mainPanel.add(menuPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }
}