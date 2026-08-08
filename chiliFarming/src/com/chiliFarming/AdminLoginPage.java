package com.chiliFarming;

import com.chiliFarmingHelperClass.AppIcon;
import com.chiliFarmingHelperClass.HoverEffectHelper;
import com.chiliFarmingHelperClass.TitleBar;
import com.chiliFarmingHelperClass.WindowButtons;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JPasswordField;
import javax.swing.JTextField;


public class AdminLoginPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPasswordField EnterPasswordField;
	private JTextField EnterUserNameTextField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminLoginPage frame = new AdminLoginPage();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	
	public AdminLoginPage() {
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		setLocationRelativeTo(null); // centers window
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

///////////////////////////////////////////////////////////////////////////////////	
		JPanel TitleBarpanel = TitleBar.create(this);
		TitleBarpanel.setBounds(0, 0, 450, 39);
		contentPane.add(TitleBarpanel);
		
///////////////////////////////////////////////////////////////////////////////////	
		//Close Button
		JButton XButton = WindowButtons.createCloseButton(this);
		XButton.setBounds(403, 0, 44, 39);
		TitleBarpanel.add(XButton);
		
///////////////////////////////////////////////////////////////////////////////////	
        //Minimize Button
		JButton MinimizeButton = WindowButtons.createMinimizeButton(this);
		MinimizeButton.setBounds(357, 0, 44, 39);
		TitleBarpanel.add(MinimizeButton);
		
///////////////////////////////////////////////////////////////////////////////////	
		JLabel EnterNameLabel = new JLabel("User Name");
		EnterNameLabel.setBounds(58, 103, 70, 14);
		contentPane.add(EnterNameLabel);
		
///////////////////////////////////////////////////////////////////////////////////	
		JLabel EnterPasswordLabel = new JLabel("Password");
		EnterPasswordLabel.setHorizontalAlignment(SwingConstants.LEFT);
		EnterPasswordLabel.setBounds(58, 128, 80, 14);
		contentPane.add(EnterPasswordLabel);
		
///////////////////////////////////////////////////////////////////////////////////	
		EnterPasswordField = new JPasswordField();
		EnterPasswordField.setBounds(137, 125, 258, 20);
		contentPane.add(EnterPasswordField);
	
///////////////////////////////////////////////////////////////////////////////////	
		EnterUserNameTextField = new JTextField();
		EnterUserNameTextField.setColumns(10);
		EnterUserNameTextField.setBounds(137, 100, 258, 20);
		contentPane.add(EnterUserNameTextField);
		
///////////////////////////////////////////////////////////////////////////////////	
		JButton LogInButton = new JButton("Log In");
		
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
		
		LogInButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        String username = EnterUserNameTextField.getText();
		        String password = new String(EnterPasswordField.getPassword());

		        // Example credentials
		        if (username.equals("admin") && password.equals("1234")) {
		            javax.swing.JOptionPane.showMessageDialog(null, "Login Successful!");
		            dispose(); // ✅ close login window
		            new RegistrationPage().setVisible(true); // ✅ open next page
		        } else {
		            javax.swing.JOptionPane.showMessageDialog(null, "Invalid username or password!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
		        }
		    }
		});
		LogInButton.setBounds(137, 169, 104, 22);
		getContentPane().add(LogInButton);
		
		// 👇 THIS LINE MAKES ENTER KEY WORK
		getRootPane().setDefaultButton(LogInButton);
		
///////////////////////////////////////////////////////////////////////////////////	
		JButton GoBacktoLoginPageButton = new JButton("Go Back to Log in Page");
	
		// Default button color
		GoBacktoLoginPageButton.setBackground(new Color(240, 240, 240));
		GoBacktoLoginPageButton.setFocusPainted(false);
		GoBacktoLoginPageButton.setBorderPainted(true);
		GoBacktoLoginPageButton.setOpaque(true);

		// Hover effect
		HoverEffectHelper.applyRedHover(
				GoBacktoLoginPageButton,
		        new Color(240,240,240),
		        new Color(220, 53, 69));
		
		GoBacktoLoginPageButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	dispose(); // ✅ close login window
		    	LoginPage login = new LoginPage();
		    	login.showWindow(); // open Login page
		    }
		});
		GoBacktoLoginPageButton.setBounds(137, 202, 176, 22);
		contentPane.add(GoBacktoLoginPageButton);
		
///////////////////////////////////////////////////////////////////////////////////	
		//AppIcon
		setIconImage(AppIcon.getAppIcon());
	}
}
