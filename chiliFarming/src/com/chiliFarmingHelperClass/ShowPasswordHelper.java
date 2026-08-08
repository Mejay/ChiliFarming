package com.chiliFarmingHelperClass;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;

public class ShowPasswordHelper {

    public static JButton createEyeButton(JPasswordField passwordField) {

    	char defaultEcho = '*';

        JButton eyeButton = new JButton();

        eyeButton.setText("👁");
        eyeButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        eyeButton.setHorizontalAlignment(SwingConstants.CENTER);
        eyeButton.setVerticalAlignment(SwingConstants.CENTER);

        eyeButton.setMargin(new Insets(0, 0, 0, 0));

        eyeButton.setFocusPainted(false);
        eyeButton.setBorderPainted(false);
        eyeButton.setContentAreaFilled(false);
        eyeButton.setOpaque(false);
        eyeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        eyeButton.addActionListener(e -> {

            if (passwordField.getEchoChar() == (char) 0) {

                // Hide password
                passwordField.setEchoChar(defaultEcho);

                // Back to normal color
                eyeButton.setBackground(new Color(240, 240, 240));
                eyeButton.setForeground(Color.BLACK);

            } else {

                // Show password
                passwordField.setEchoChar((char) 0);

                // Green means password is visible
                eyeButton.setBackground(new Color(34, 139, 34)); // Forest Green
                eyeButton.setForeground(Color.GREEN);

            }

        });

        return eyeButton;
    }
}