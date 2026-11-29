package com.example.wastemanagement.reham_2330814.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewCollectionSchedule extends JFrame {

    public ViewCollectionSchedule() {

        setTitle("Collection Schedule");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel(
                "WASTE COLLECTION SCHEDULE",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));

        String[] columns = {
                "Collection ID",
                "Area",
                "Date",
                "Time",
                "Assigned Team",
                "Status"
        };

        Object[][] data = {
                {"C001", "Zone A", "28-11-2026", "09:00 AM", "Team 1", "Pending"},
                {"C002", "Zone B", "29-11-2026", "10:00 AM", "Team 2", "Completed"},
                {"C003", "Zone C", "30-11-2026", "11:00 AM", "Team 3", "Pending"}
        };

        DefaultTableModel model =
                new DefaultTableModel(data, columns) {

                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(table);

        JButton backButton = new JButton("BACK");

        backButton.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        setVisible(true);
    }
}