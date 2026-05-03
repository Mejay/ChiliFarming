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
import javax.swing.JPanel;

public class LoginPage {

	private JFrame frmTheDevelopers;
	private JTextField EnterNametextField;
	private JPasswordField EnterpasswordField;
	private JLabel LoginPageBackgroundPictureLabel;
	private JLabel ForgotPasswordLabel;
	private JLabel RegisterLabel;
	private int xMouse, yMouse;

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
		frmTheDevelopers.setTitle("THE DEVELOPERS");
		frmTheDevelopers.getContentPane().setBackground(new Color(255, 255, 255));
		frmTheDevelopers.setBounds(100, 100, 700, 430);
		frmTheDevelopers.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTheDevelopers.getContentPane().setLayout(null);
		
		JLabel EnterNameLabel = new JLabel("Name");
		EnterNameLabel.setBounds(332, 115, 70, 14);
		frmTheDevelopers.getContentPane().add(EnterNameLabel);
		
		EnterNametextField = new JTextField();
		EnterNametextField.setBounds(411, 112, 258, 20);
		frmTheDevelopers.getContentPane().add(EnterNametextField);
		EnterNametextField.setColumns(10);
		
		JLabel EnterPasswordLabel = new JLabel("Password");
		EnterPasswordLabel.setBounds(332, 140, 80, 14);
		EnterPasswordLabel.setHorizontalAlignment(SwingConstants.LEFT);
		frmTheDevelopers.getContentPane().add(EnterPasswordLabel);
		
		EnterpasswordField = new JPasswordField();
		EnterpasswordField.setBounds(411, 137, 258, 20);
		frmTheDevelopers.getContentPane().add(EnterpasswordField);
		
		ForgotPasswordLabel = new JLabel("Forgot Password?");
		ForgotPasswordLabel.setBounds(332, 210, 111, 14);
		frmTheDevelopers.getContentPane().add(ForgotPasswordLabel);
		
		RegisterLabel = new JLabel("Register");
		RegisterLabel.setBounds(332, 235, 111, 14);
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
		LogInButton.setBounds(412, 168, 104, 22);
		frmTheDevelopers.getContentPane().add(LogInButton);
		
		// 👇 THIS LINE MAKES ENTER KEY WORK
		frmTheDevelopers.getRootPane().setDefaultButton(LogInButton);

		// Load original close icon image
		ImageIcon closeicon = new ImageIcon("E:\\Business\\Chili Farming\\Button\\CloseButton.jpg");

		// Resize to match button size
		Image closeimg = closeicon.getImage();
		Image closeresizedImg = closeimg.getScaledInstance(30, 25, Image.SCALE_SMOOTH);
		ImageIcon closeresizedIcon = new ImageIcon(closeresizedImg);
		
		
		JPanel TitleBarpanel = new JPanel();
		TitleBarpanel.setBackground(new Color(70, 86, 41));
		TitleBarpanel.setBounds(0, 0, 700, 39);
		frmTheDevelopers.getContentPane().add(TitleBarpanel);
		TitleBarpanel.setLayout(null);
		
		// Load original close icon image
		ImageIcon minimizeIcon = new ImageIcon("E:\\Business\\Chili Farming\\Button\\Minimize.jpg");

		// Resize to match button size
		Image minimg = minimizeIcon.getImage();
		Image minresizedImg = minimg.getScaledInstance(30, 25, Image.SCALE_SMOOTH);
		ImageIcon minresizedIcon = new ImageIcon(minresizedImg);

		
		JButton MinimizeButton = new JButton("");
		MinimizeButton.setBounds(620, 0, 36, 39);
		TitleBarpanel.add(MinimizeButton);

		         // Set icon
		         MinimizeButton.setIcon(minresizedIcon);

		        // Action = minimize window
		        MinimizeButton.addActionListener(new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		                frmTheDevelopers.setState(JFrame.ICONIFIED);
		    }
		});
		
		        MinimizeButton.setFocusPainted(false);
		        MinimizeButton.setBorderPainted(false);
		        MinimizeButton.setContentAreaFilled(true);
		        MinimizeButton.setBackground(new Color(70, 86, 41)); // normal title bar color

		        MinimizeButton.addMouseListener(new java.awt.event.MouseAdapter() {

		            public void mouseEntered(java.awt.event.MouseEvent evt) {
		            	MinimizeButton.setBackground(Color.RED); // hover = red
		            }

		            public void mouseExited(java.awt.event.MouseEvent evt) {
		            	MinimizeButton.setBackground(new Color(70, 86, 41)); // normal color
		            }
		        });
		        
		JButton XButton = new JButton("");
		XButton.setBounds(656, 0, 44, 39);
		TitleBarpanel.add(XButton);
		
				// Set resized icon
				XButton.setIcon(closeresizedIcon);
				XButton.setForeground(new Color(255, 0, 0));
				XButton.addActionListener(new ActionListener() {
				    public void actionPerformed(ActionEvent e) {
				        frmTheDevelopers.dispose();
				    }
				});
		
				XButton.setFocusPainted(false);
				XButton.setBorderPainted(false);
				XButton.setContentAreaFilled(true);
				XButton.setBackground(new Color(70, 86, 41)); // normal title bar color

				XButton.addMouseListener(new java.awt.event.MouseAdapter() {

				    public void mouseEntered(java.awt.event.MouseEvent evt) {
				        XButton.setBackground(Color.RED); // hover = red
				    }

				    public void mouseExited(java.awt.event.MouseEvent evt) {
				        XButton.setBackground(new Color(70, 86, 41)); // normal color
				    }
				});		
				
		// Store mouse click position
		TitleBarpanel.addMouseListener(new java.awt.event.MouseAdapter() {
		    public void mousePressed(java.awt.event.MouseEvent evt) {
		        xMouse = evt.getX();
		        yMouse = evt.getY();
		    }
		});

		// Move frame while dragging
		TitleBarpanel.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
		    public void mouseDragged(java.awt.event.MouseEvent evt) {
		        int x = evt.getXOnScreen();
		        int y = evt.getYOnScreen();

		        frmTheDevelopers.setLocation(x - xMouse, y - yMouse);
		    }
		});
		
		LoginPageBackgroundPictureLabel = new JLabel("New label");
		LoginPageBackgroundPictureLabel.setIcon(new ImageIcon("E:\\Business\\Chili Farming\\LoginPageBackgound\\photo-red-chili-plant-with-red-ripe-chills-chili-agricultural-plantation-farm_763111-64133.jpg"));
		LoginPageBackgroundPictureLabel.setBounds(0, 2, 312, 430);
		frmTheDevelopers.getContentPane().add(LoginPageBackgroundPictureLabel);
	}
}
