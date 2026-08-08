package com.chiliFarming;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.chiliFarmingHelperClass.AppIcon;
import com.chiliFarmingHelperClass.TitleBar;
import com.chiliFarmingHelperClass.WindowButtons;
import javax.swing.SwingConstants;

public class ResetPasswordPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ResetPasswordPage frame = new ResetPasswordPage();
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
	public ResetPasswordPage() {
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
//AppIcon
setIconImage(AppIcon.getAppIcon());

///////////////////////////////////////////////////////////////////////////////////
JLabel PasswordResetLabel = new JLabel("Password Reset");
PasswordResetLabel.setHorizontalAlignment(SwingConstants.CENTER);
PasswordResetLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
PasswordResetLabel.setBounds(125, 92, 200, 20);
contentPane.add(PasswordResetLabel);


	}
}
