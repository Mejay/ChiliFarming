package com.chiliFarmingHelperClass;

import java.awt.Color;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

public class WindowButtons {

    public static JButton createCloseButton(JFrame frame) {

        ImageIcon icon = new ImageIcon(
            "E:\\Business\\Chili Farming\\Button\\CloseButton.jpg"
        );

        Image resized = icon.getImage()
                .getScaledInstance(30, 25, Image.SCALE_SMOOTH);

        JButton button = new JButton(new ImageIcon(resized));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setBackground(new Color(70, 86, 41));

        button.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent event) {
                frame.dispose();
            }
        });

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(Color.RED);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 86, 41));
            }
        });

        return button;
    }

    public static JButton createMinimizeButton(JFrame frame) {

        ImageIcon icon = new ImageIcon(
            "E:\\Business\\Chili Farming\\Button\\Minimize.jpg"
        );

        Image resized = icon.getImage()
                .getScaledInstance(30, 25, Image.SCALE_SMOOTH);

        JButton button = new JButton(new ImageIcon(resized));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setBackground(new Color(70, 86, 41));

        button.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent event) {
                frame.setState(JFrame.ICONIFIED);
            }
        });

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(Color.RED);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 86, 41));
            }
        });

        return button;
    }
}