package com.chiliFarming;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Image;

public class LoginPage {

	private JFrame frmTheDevelopers;
	private JTextField EnterNametextField;
	private JPasswordField EnterpasswordField;
	private JLabel LoginPageBackgroundPictureLabel;
	private JLabel ForgotPasswordLabel;
	private JLabel RegisterLabel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginPage window = new LoginPage();
					window.frmTheDevelopers.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public LoginPage() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTheDevelopers = new JFrame();
		frmTheDevelopers.setUndecorated(true);
		frmTheDevelopers.setResizable(false);
		frmTheDevelopers.setTitle("THE DEVELOPERS");
		frmTheDevelopers.getContentPane().setBackground(new Color(128, 128, 128));
		frmTheDevelopers.setBounds(100, 100, 964, 430);
		frmTheDevelopers.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTheDevelopers.getContentPane().setLayout(null);
		
		LoginPageBackgroundPictureLabel = new JLabel("New label");
		LoginPageBackgroundPictureLabel.setIcon(new ImageIcon("E:\\Business\\Chili Farming\\LoginPageBackgound\\photo-red-chili-plant-with-red-ripe-chills-chili-agricultural-plantation-farm_763111-64133.jpg"));
		LoginPageBackgroundPictureLabel.setBounds(0, 0, 456, 430);
		frmTheDevelopers.getContentPane().add(LoginPageBackgroundPictureLabel);
		
		JLabel EnterNameLabel = new JLabel("Name");
		EnterNameLabel.setBounds(542, 87, 70, 14);
		frmTheDevelopers.getContentPane().add(EnterNameLabel);
		
		EnterNametextField = new JTextField();
		EnterNametextField.setBounds(622, 84, 258, 20);
		frmTheDevelopers.getContentPane().add(EnterNametextField);
		EnterNametextField.setColumns(10);
		
		JLabel EnterPasswordLabel = new JLabel("Password");
		EnterPasswordLabel.setBounds(542, 112, 80, 14);
		EnterPasswordLabel.setHorizontalAlignment(SwingConstants.LEFT);
		frmTheDevelopers.getContentPane().add(EnterPasswordLabel);
		
		EnterpasswordField = new JPasswordField();
		EnterpasswordField.setBounds(621, 109, 258, 20);
		frmTheDevelopers.getContentPane().add(EnterpasswordField);
		
		ForgotPasswordLabel = new JLabel("Forgot Password?");
		ForgotPasswordLabel.setBounds(542, 182, 111, 14);
		frmTheDevelopers.getContentPane().add(ForgotPasswordLabel);
		
		RegisterLabel = new JLabel("Register");
		RegisterLabel.setBounds(542, 207, 111, 14);
		frmTheDevelopers.getContentPane().add(RegisterLabel);
		
		JButton LogInButton = new JButton("Log In");
		LogInButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        String username = EnterNametextField.getText();
		        String password = new String(EnterpasswordField.getPassword());

		        // Example credentials
		        if (username.equals("admin") && password.equals("1234")) {
		            javax.swing.JOptionPane.showMessageDialog(null, "Login Successful!");
		            frmTheDevelopers.dispose(); // ✅ close login window
		            new RegistrationPage().setVisible(true); // ✅ open next page
		        } else {
		            javax.swing.JOptionPane.showMessageDialog(null, "Invalid username or password!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
		        }
		    }
		});
		LogInButton.setBounds(622, 140, 104, 22);
		frmTheDevelopers.getContentPane().add(LogInButton);
		// 👇 THIS LINE MAKES ENTER KEY WORK
		frmTheDevelopers.getRootPane().setDefaultButton(LogInButton);
		
		JButton XButton = new JButton("");

		// Load original image
		ImageIcon icon = new ImageIcon("E:\\Business\\Chili Farming\\Button\\69a62a5edc08d755dd8a4ef017e14c63.jpg");

		// Resize to match button size (143 x 104)
		Image img = icon.getImage();
		Image resizedImg = img.getScaledInstance(30, 25, Image.SCALE_SMOOTH);
		ImageIcon resizedIcon = new ImageIcon(resizedImg);

		// Set resized icon
		XButton.setIcon(resizedIcon);

		XButton.setForeground(new Color(255, 0, 0));
		XButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        frmTheDevelopers.dispose();
		    }
		});

		XButton.setBounds(934, 0, 30, 25);
		frmTheDevelopers.getContentPane().add(XButton);
	}
}
