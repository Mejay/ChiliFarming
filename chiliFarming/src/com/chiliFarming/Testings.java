package com.chiliFarming;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Testings extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel messageLabel;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Testings frame = new Testings();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Testings() {
        setTitle("Login Page");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 350, 250);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null); // manual positioning
        setContentPane(contentPane);

        // Username Label
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(30, 30, 80, 25);
        contentPane.add(lblUsername);

        // Username Field
        usernameField = new JTextField();
        usernameField.setBounds(120, 30, 150, 25);
        contentPane.add(usernameField);

        // Password Label
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(30, 70, 80, 25);
        contentPane.add(lblPassword);

        // Password Field
        passwordField = new JPasswordField();
        passwordField.setBounds(120, 70, 150, 25);
        contentPane.add(passwordField);

        // Login Button
        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(120, 110, 100, 30);
        contentPane.add(btnLogin);

        // Message Label
        messageLabel = new JLabel("");
        messageLabel.setBounds(30, 150, 250, 25);
        contentPane.add(messageLabel);

        // Button Action
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                if (username.equals("admin") && password.equals("1234")) {
                    messageLabel.setText("Login successful!");
                } else {
                    messageLabel.setText("Invalid username or password");
                }
            }
        });
    }
}