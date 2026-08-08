package com.chiliFarming;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;
import com.chiliFarmingHelperClass.AppIcon;
import com.chiliFarmingHelperClass.ShowPasswordHelper;
import com.chiliFarmingHelperClass.WindowButtons;
import javax.swing.ImageIcon;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JPanel;
import com.chiliFarmingHelperClass.TitleBar;
import com.chiliFarmingHelperClass.HoverEffectHelper;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.chiliFarmingHelperClass.DatabaseConnection;

public class LoginPage {
	
	public void showWindow() {
	    frmTheDevelopers.setVisible(true);
	}

	private JFrame frmTheDevelopers;
	private JTextField EnterUserNametextField;
	private JPasswordField EnterPasswordField;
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
		frmTheDevelopers.setTitle("THE DEVELOPERS");
		frmTheDevelopers.getContentPane().setBackground(new Color(255, 255, 255));
		frmTheDevelopers.setBounds(100, 100, 700, 430);
		frmTheDevelopers.setLocationRelativeTo(null);
		frmTheDevelopers.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTheDevelopers.getContentPane().setLayout(null);
		
///////////////////////////////////////////////////////////////////////////////////		
		JLabel EnterUserNameLabel = new JLabel("User Name");
		EnterUserNameLabel.setBounds(322, 140, 70, 14);
		frmTheDevelopers.getContentPane().add(EnterUserNameLabel);
		
///////////////////////////////////////////////////////////////////////////////////
		//for hint text
		EnterUserNametextField = new JTextField("Enter your username here");
		EnterUserNametextField.setHorizontalAlignment(JTextField.CENTER);
		EnterUserNametextField.setForeground(Color.GRAY);
		EnterUserNametextField.setBounds(401, 137, 245, 20);
		frmTheDevelopers.getContentPane().add(EnterUserNametextField);
		EnterUserNametextField.setColumns(10);
		EnterUserNametextField.addFocusListener(new java.awt.event.FocusAdapter() {

		    public void focusGained(java.awt.event.FocusEvent e) {
		        if (EnterUserNametextField.getText().equals("Enter your username here")) {
		            EnterUserNametextField.setText("");
		            EnterUserNametextField.setForeground(Color.BLACK);
		            EnterUserNametextField.setHorizontalAlignment(JTextField.LEFT);
		        }
		    }

		    public void focusLost(java.awt.event.FocusEvent e) {
		        if (EnterUserNametextField.getText().isEmpty()) {
		        	EnterUserNametextField.setText("Enter your username here");
		        	EnterUserNametextField.setForeground(Color.GRAY);
		        	EnterUserNametextField.setHorizontalAlignment(JTextField.CENTER);
		        }
		    }
		    
		});

///////////////////////////////////////////////////////////////////////////////////		
		JLabel EnterPasswordLabel = new JLabel("Password");
		EnterPasswordLabel.setBounds(322, 165, 80, 14);
		EnterPasswordLabel.setHorizontalAlignment(SwingConstants.LEFT);
		frmTheDevelopers.getContentPane().add(EnterPasswordLabel);

///////////////////////////////////////////////////////////////////////////////////
		//for hint text
		EnterPasswordField = new JPasswordField("Enter your password here");
		EnterPasswordField.setHorizontalAlignment(JTextField.CENTER);
		EnterPasswordField.setForeground(Color.GRAY);
		
		// Show placeholder text instead of stars
		EnterPasswordField.setEchoChar((char) 0);
		EnterPasswordField.setBounds(401, 162, 245, 20);
		frmTheDevelopers.getContentPane().add(EnterPasswordField);
		EnterPasswordField.addFocusListener(new java.awt.event.FocusAdapter() {

		    public void focusGained(java.awt.event.FocusEvent e) {
		    	String password = new String(EnterPasswordField.getPassword());

		        if (password.equals("Enter your password here")) {
		            EnterPasswordField.setText("");
		            EnterPasswordField.setForeground(Color.BLACK);
		            EnterPasswordField.setHorizontalAlignment(JTextField.LEFT);
		            EnterPasswordField.setEchoChar('*');
		        }
		    }

		    public void focusLost(java.awt.event.FocusEvent e) {
		    	String password = new String(EnterPasswordField.getPassword());

		        if (password.isEmpty()) {
		            EnterPasswordField.setText("Enter your password here");
		            EnterPasswordField.setForeground(Color.GRAY);
		            EnterPasswordField.setHorizontalAlignment(JTextField.CENTER);
		            EnterPasswordField.setEchoChar((char) 0);
		        }
		    }
		});
		
///////////////////////////////////////////////////////////////////////////////////	
		JButton eyeButton = ShowPasswordHelper.createEyeButton(EnterPasswordField);
		eyeButton.setBounds(640, 162, 35, 25);
		frmTheDevelopers.getContentPane().add(eyeButton);
		
///////////////////////////////////////////////////////////////////////////////////	
		ForgotPasswordLabel = new JLabel("Forgot Password?");
		ForgotPasswordLabel.setBounds(469, 239, 111, 14);
		frmTheDevelopers.getContentPane().add(ForgotPasswordLabel);
		
		// Normal style
		ForgotPasswordLabel.setForeground(Color.BLUE);
		ForgotPasswordLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
		
		// Hover effect
		HoverEffectHelper.applyblueToRedHover(ForgotPasswordLabel);
		ForgotPasswordLabel.addMouseListener(new java.awt.event.MouseAdapter() {
		    // Click action
		    public void mouseClicked(java.awt.event.MouseEvent evt) {
		        frmTheDevelopers.dispose(); // close current login page
		        new ForgotPasswordPage().setVisible(true); // open registration page
		    }
		});
		
///////////////////////////////////////////////////////////////////////////////////	
		RegisterLabel = new JLabel("Register");
		RegisterLabel.setBounds(489, 264, 111, 14);
		frmTheDevelopers.getContentPane().add(RegisterLabel);
		
		// Normal style
		RegisterLabel.setForeground(Color.BLUE);
		RegisterLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
		
		// Hover effect
		HoverEffectHelper.applyblueToRedHover(RegisterLabel);
		RegisterLabel.addMouseListener(new java.awt.event.MouseAdapter() {
		    public void mouseClicked(java.awt.event.MouseEvent evt) {
		        frmTheDevelopers.dispose(); // close current login page
		        new AreYouAnAdministratorPage().setVisible(true); // open registration page
		    }
		});
		
///////////////////////////////////////////////////////////////////////////////////	
		JButton LogInButton = new JButton("Log In");
		frmTheDevelopers.getContentPane().add(LogInButton);
		
		// Default button color
		LogInButton.setBackground(new Color(240, 240, 240));
		LogInButton.setFocusPainted(false);
		LogInButton.setBorderPainted(true);
		LogInButton.setOpaque(true);

		// Hover effect
		HoverEffectHelper.applyGreenHover(
		        LogInButton,
		        new Color(240,240,240),
		        new Color(100,200,100));
		
		LogInButton.addActionListener(e -> {

		    String username = EnterUserNametextField.getText().trim();
		    String password = new String(EnterPasswordField.getPassword());

		    // ==========================================
		    // Master Administrator Account
		    // ==========================================
		    if (username.equals("admin") && password.equals("1234")) {

		        JOptionPane.showMessageDialog(
		                frmTheDevelopers,
		                "Welcome Administrator!");

		        frmTheDevelopers.dispose();
		        new DashboardPage().setVisible(true);

		        return;
		    }

		    // ==========================================
		    // Database Login
		    // ==========================================
		    try {

		        Connection conn = DatabaseConnection.getConnection();

		        String sql =
		                "SELECT * FROM users WHERE username = ? AND password = ?";

		        PreparedStatement pst = conn.prepareStatement(sql);

		        pst.setString(1, username);
		        pst.setString(2, password);

		        ResultSet rs = pst.executeQuery();

		        if (rs.next()) {

		            JOptionPane.showMessageDialog(
		                    frmTheDevelopers,
		                    "Welcome " + rs.getString("first_name") + "!");

		            frmTheDevelopers.dispose();
		            new DashboardPage().setVisible(true);

		        } else {

		            JOptionPane.showMessageDialog(
		                    frmTheDevelopers,
		                    "Invalid Username or Password!",
		                    "Login Failed",
		                    JOptionPane.ERROR_MESSAGE);
		        }

		        rs.close();
		        pst.close();
		        conn.close();

		    } catch (Exception ex) {

		        ex.printStackTrace();

		        JOptionPane.showMessageDialog(
		                frmTheDevelopers,
		                ex.getMessage());
		    }
		});		LogInButton.setBounds(402, 193, 104, 22);
		
		// 👇 THIS LINE MAKES ENTER KEY WORK
		frmTheDevelopers.getRootPane().setDefaultButton(LogInButton);
		
///////////////////////////////////////////////////////////////////////////////////	
		//TitleBar		
		JPanel TitleBarpanel = TitleBar.create(frmTheDevelopers);
		TitleBarpanel.setBounds(0, 0, 700, 39);
		frmTheDevelopers.getContentPane().add(TitleBarpanel);

///////////////////////////////////////////////////////////////////////////////////		
		//Close Button
		JButton XButton =
			    WindowButtons.createCloseButton(frmTheDevelopers);
			XButton.setBounds(656, 0, 44, 39);
			TitleBarpanel.add(XButton);
			
///////////////////////////////////////////////////////////////////////////////////		
        //Minimize Button
		JButton MinimizeButton =
			    WindowButtons.createMinimizeButton(frmTheDevelopers);
			MinimizeButton.setBounds(612, 0, 44, 39);
			TitleBarpanel.add(MinimizeButton);
			
///////////////////////////////////////////////////////////////////////////////////		
    	//Chili Background
		LoginPageBackgroundPictureLabel = new JLabel("");
		LoginPageBackgroundPictureLabel.setIcon(new ImageIcon("E:\\Business\\Chili Farming\\LoginPageBackgound\\photo-red-chili-plant-with-red-ripe-chills-chili-agricultural-plantation-farm_763111-64133.jpg"));
		LoginPageBackgroundPictureLabel.setBounds(0, 2, 312, 430);
		frmTheDevelopers.getContentPane().add(LoginPageBackgroundPictureLabel);
		
///////////////////////////////////////////////////////////////////////////////////		
        //App Icon
		frmTheDevelopers.setIconImage(AppIcon.getAppIcon());
		
	}
}
