package com.example.wastemanagement.reham_2330814.ui;

import javax.swing.*;
import java.awt.*;


public class SupervisorDashboard extends JFrame {

    public SupervisorDashboard() {

        setTitle("Supervisor Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel heading = new JLabel(
                "WASTE COLLECTION SUPERVISOR DASHBOARD",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel menuPanel = new JPanel(new GridLayout(4, 2, 15, 15));

        String[] buttons = {
                "View Collection Schedule",
                "Manage Teams and Workers",
                "Assign Collection Routes",
                "Assign Collection Tasks",
                "Monitor Vehicles",
                "Update Collection Status",
                "Manage Complaints",
                "Generate Performance Report"
        };

        for (String buttonName : buttons) {

            JButton button = new JButton(buttonName);

            button.addActionListener(e -> {

                if (buttonName.equals("View Collection Schedule")) {

                    new ViewCollectionSchedule();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            buttonName + " Module Selected"
                    );
                }
            });

            menuPanel.add(button);
        }

        mainPanel.add(heading, BorderLayout.NORTH);
        mainPanel.add(menuPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);

    }
}

