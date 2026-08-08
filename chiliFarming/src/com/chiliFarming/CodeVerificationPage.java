package com.chiliFarming;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.chiliFarmingHelperClass.AppIcon;
import com.chiliFarmingHelperClass.HoverEffectHelper;
import com.chiliFarmingHelperClass.TitleBar;
import com.chiliFarmingHelperClass.WindowButtons;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;
import javax.swing.JTextField;

public class CodeVerificationPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField EnterSixDigitCodeTextField;
	private int userId;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CodeVerificationPage frame = new CodeVerificationPage();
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
	public CodeVerificationPage() {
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
        JLabel EnterSixDigitCodeLabel = new JLabel("Enter your six digit code here");
        EnterSixDigitCodeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        EnterSixDigitCodeLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        EnterSixDigitCodeLabel.setBounds(105, 100, 240, 14);
        contentPane.add(EnterSixDigitCodeLabel);
        
///////////////////////////////////////////////////////////////////////////////////	
        EnterSixDigitCodeTextField = new JTextField();
        EnterSixDigitCodeTextField.setFont(new Font("Tahoma", Font.PLAIN, 19));
        EnterSixDigitCodeTextField.setBounds(125, 125, 200, 32);
        contentPane.add(EnterSixDigitCodeTextField);
        EnterSixDigitCodeTextField.setColumns(10);
        
///////////////////////////////////////////////////////////////////////////////////	
        JButton GoBackButton = new JButton("Go Back");
        GoBackButton.setBounds(237, 168, 88, 22);
        contentPane.add(GoBackButton);
        
		// Hover effect
		HoverEffectHelper.applyRedHover(
				GoBackButton,
		        new Color(240,240,240),
		        new Color(220, 53, 69));
		
		GoBackButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose(); // ✅ close login window
		    	new ForgotPasswordPage().setVisible(true); // ✅ open next page
			}
		});
        
///////////////////////////////////////////////////////////////////////////////////	
        JButton SubmitButton = new JButton("Submit");
        SubmitButton.setBounds(125, 168, 88, 22);
        contentPane.add(SubmitButton);
        
        // Hover effect
		HoverEffectHelper.applyGreenHover(
				SubmitButton,
		        new Color(240,240,240),
		        new Color(100,200,100));
        
		SubmitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

			}
		});
	}
}
