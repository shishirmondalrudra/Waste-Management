package com.example.wastemanagement.reham_2330814.ui;


import com.example.wastemanagement.reham_2330814.model.RecyclingCenterManager;
import com.example.wastemanagement.reham_2330814.model.User;
import com.example.wastemanagement.reham_2330814.model.WasteCollectionSupervisor;
import com.example.wastemanagement.reham_2330814.service.AuthenticationService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        setTitle("Waste Management System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel(
                "WASTE MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );

        JLabel emailLabel = new JLabel("Email Address:");

        emailField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");

        passwordField = new JPasswordField();

        loginButton = new JButton("LOGIN");

        panel.add(title);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(passwordLabel);
        panel.add(passwordField);

        add(panel, BorderLayout.CENTER);
        add(loginButton, BorderLayout.SOUTH);
        AuthenticationService auth = new AuthenticationService();

        loginButton.addActionListener(e -> {

            String email = emailField.getText();

            String password = new String(
                    passwordField.getPassword()
            );

            User user = auth.login(email, password);

            if (user != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful!\nWelcome " + user.getName()
                );

                if (user instanceof WasteCollectionSupervisor) {

                    new SupervisorDashboard();

                } else if (user instanceof RecyclingCenterManager) {

                    new RecyclingManagerDashboard();

                }

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Email or Password!",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );

            }

        });


                setSize(500, 400);
                setLocationRelativeTo(null);
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                setVisible(true);
                }


    }

