package com.chiliFarming;

import com.chiliFarmingHelperClass.AppIcon;
import com.chiliFarmingHelperClass.HoverEffectHelper;
import com.chiliFarmingHelperClass.TitleBar;
import com.chiliFarmingHelperClass.WindowButtons;
import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;

public class AreYouAnAdministratorPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AreYouAnAdministratorPage frame = new AreYouAnAdministratorPage();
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
	public AreYouAnAdministratorPage() {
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
		JButton XButton = WindowButtons.createCloseButton(this);
		XButton.setBounds(403, 0, 44, 39);
		TitleBarpanel.add(XButton);

///////////////////////////////////////////////////////////////////////////////////		
		JButton MinimizeButton = WindowButtons.createMinimizeButton(this);
		MinimizeButton.setBounds(357, 0, 44, 39);
		TitleBarpanel.add(MinimizeButton);
		
///////////////////////////////////////////////////////////////////////////////////		
		JLabel lblAreYouAnAdministrator = new JLabel("Are you an administrator?");
		lblAreYouAnAdministrator.setHorizontalAlignment(SwingConstants.CENTER);
		lblAreYouAnAdministrator.setBounds(75, 80, 300, 30);
		contentPane.add(lblAreYouAnAdministrator);
		
///////////////////////////////////////////////////////////////////////////////////		
		JButton btnNewButtonYes = new JButton("Yes");
		btnNewButtonYes.setBounds(75, 164, 88, 22);
		contentPane.add(btnNewButtonYes);
		
		// Default button color
		btnNewButtonYes.setBackground(new Color(240, 240, 240));
		btnNewButtonYes.setFocusPainted(false);
		btnNewButtonYes.setBorderPainted(true);
		btnNewButtonYes.setOpaque(true);

		// Hover effect
		HoverEffectHelper.applyGreenHover(
				btnNewButtonYes,
		        new Color(240,240,240),
		        new Color(100,200,100));
		
		btnNewButtonYes.addMouseListener(new java.awt.event.MouseAdapter() {		    
		
			// Click action
		    public void mouseClicked(java.awt.event.MouseEvent evt) {
		    	dispose(); // close current login page
		    	new AdminLoginPage().setVisible(true); // open registration page
		    }  
		});

///////////////////////////////////////////////////////////////////////////////////			
		JButton btnNewButtonNo = new JButton("No");
		btnNewButtonNo.setBounds(287, 164, 88, 22);
		contentPane.add(btnNewButtonNo);
		
		// Default button color
		btnNewButtonNo.setBackground(new Color(240, 240, 240));
		btnNewButtonNo.setFocusPainted(false);
		btnNewButtonNo.setBorderPainted(true);
		btnNewButtonNo.setOpaque(true);

		// Hover effect
		HoverEffectHelper.applyRedHover(
				btnNewButtonNo,
		        new Color(240,240,240),
		        new Color(220, 53, 69));
		
		btnNewButtonNo.addMouseListener(new java.awt.event.MouseAdapter() {		    
		
			// Click action
		    public void mouseClicked(java.awt.event.MouseEvent evt) {
		    	javax.swing.JOptionPane.showMessageDialog(null, "Please Contact your Administrator", "Note", javax.swing.JOptionPane.WARNING_MESSAGE);
		    	dispose(); // close current login page
		    	LoginPage login = new LoginPage();
		    	login.showWindow(); // open Login page
		    }    
		});
		
///////////////////////////////////////////////////////////////////////////////////	
		//AppIcon
		setIconImage(AppIcon.getAppIcon());
	}
}
