package com.chiliFarming;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.chiliFarmingHelperClass.EmailHelper;
import com.chiliFarmingHelperClass.AppIcon;
import com.chiliFarmingHelperClass.DatabaseConnection;
import com.chiliFarmingHelperClass.HoverEffectHelper;
import com.chiliFarmingHelperClass.TitleBar;
import com.chiliFarmingHelperClass.WindowButtons;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;

public class ForgotPasswordPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private String verificationCode;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ForgotPasswordPage frame = new ForgotPasswordPage();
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
	public ForgotPasswordPage() {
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
contentPane.add(TitleBarpanel);
JLabel lblNewLabel = new JLabel("Forgot your password");
lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 22));
lblNewLabel.setBounds(69, 42, 283, 37);
contentPane.add(lblNewLabel);

///////////////////////////////////////////////////////////////////////////////////
JTextArea AMessage = new JTextArea();

AMessage.setText(
        "Please enter the User name or email address you'd like your password reset information sent to."
);

AMessage.setBounds(69, 106, 317, 50);

// Make it behave like a label
AMessage.setEditable(false);
AMessage.setFocusable(false);
AMessage.setOpaque(false);
AMessage.setBorder(null);

// Match your application's font
AMessage.setFont(new Font("Segoe UI", Font.PLAIN, 13));

// Wrap text automatically
AMessage.setLineWrap(true);
AMessage.setWrapStyleWord(true);

contentPane.add(AMessage);
textField = new JTextField();
textField.setBounds(69, 155, 317, 37);
contentPane.add(textField);
textField.setColumns(10);

///////////////////////////////////////////////////////////////////////////////////
JButton btnGetCode = new JButton("Get Code");

//check if User name or Email exist
btnGetCode.addActionListener(e -> {

    String input = textField.getText().trim();

    if (input.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter your username or email."
        );
        return;
    }

    try {

        Connection conn = DatabaseConnection.getConnection();

        String sql =
                "SELECT email FROM users " +
                "WHERE username = ? OR email = ?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setString(1, input);
        pst.setString(2, input);

        ResultSet rs = pst.executeQuery();

        if (!rs.next()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Account not found."
            );

            rs.close();
            pst.close();
            conn.close();

            return;
        }

        String email = rs.getString("email");

        verificationCode =
                EmailHelper.sendVerificationCode(email);

        if (verificationCode != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "A verification code has been sent to:\n" + email
            );

            System.out.println("Verification Code = " + verificationCode);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to send verification email."
            );
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception ex) {

        ex.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                ex.getMessage()
        );
    }

       
});

//dispose(); // ✅ close login window
//new CodeVerificationPage().setVisible(true); // ✅ open next page

btnGetCode.setBounds(69, 217, 125, 22);
contentPane.add(btnGetCode);

// Hover effect
HoverEffectHelper.applyGreenHover(
		btnGetCode,
        new Color(240,240,240),
        new Color(100,200,100));

///////////////////////////////////////////////////////////////////////////////////
JButton btnBackToLogin = new JButton("Back To Login");
btnBackToLogin.setBounds(261, 217, 125, 22);
contentPane.add(btnBackToLogin);

// Go back to Login Page
btnBackToLogin.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
    	dispose(); // ✅ close login window
    	LoginPage login = new LoginPage();
    	login.showWindow(); // open Login page
    }
});

// Hover effect
HoverEffectHelper.applyRedHover(
		btnBackToLogin,
        new Color(240,240,240),
        new Color(220, 53, 69));


	}
}
