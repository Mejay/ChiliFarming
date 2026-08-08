package com.chiliFarming;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.chiliFarmingHelperClass.AppIcon;
import com.chiliFarmingHelperClass.DatabaseConnection;
import com.chiliFarmingHelperClass.HoverEffectHelper;
import com.chiliFarmingHelperClass.WindowButtons;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import com.chiliFarmingHelperClass.TitleBar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;
import javax.swing.JPasswordField;
import com.chiliFarmingHelperClass.ShowPasswordHelper;
import java.sql.ResultSet;

public class RegistrationPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField EnterFirstNametextField;
	private JTextField EnterMiddleNametextField;
	private JTextField EnterLastNametextField;
	private JTextField EnterPhonetextField;
	private JTextField EnterEmailtextField;
	private JTextField EnterAddresstextField;
	private JTextField EnterUserNametextField;
	private JPasswordField EnterpasswordField;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RegistrationPage frame = new RegistrationPage();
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
	public RegistrationPage() {
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 588);
		setLocationRelativeTo(null); // centers window
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
///////////////////////////////////////////////////////////////////////////////////	
		//AppIcon
		setIconImage(AppIcon.getAppIcon());
		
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
		JLabel UserNameLabel = new JLabel("User Name");
		UserNameLabel.setBounds(87, 108, 77, 14);
		contentPane.add(UserNameLabel);
		
///////////////////////////////////////////////////////////////////////////////////	
		EnterUserNametextField = new JTextField();
		EnterUserNametextField.setColumns(10);
		EnterUserNametextField.setBounds(174, 105, 180, 20);
		contentPane.add(EnterUserNametextField);

///////////////////////////////////////////////////////////////////////////////////	
		JLabel PasswordLabel = new JLabel("Password");
		PasswordLabel.setBounds(87, 136, 77, 14);
		contentPane.add(PasswordLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		EnterpasswordField = new JPasswordField();
		EnterpasswordField.setBounds(174, 133, 180, 20);
		contentPane.add(EnterpasswordField);

///////////////////////////////////////////////////////////////////////////////////	
		JButton EyeButton = ShowPasswordHelper.createEyeButton(EnterpasswordField);
		EyeButton.setBounds(360, 130, 30, 30);
		contentPane.add(EyeButton);
		
///////////////////////////////////////////////////////////////////////////////////	
		JLabel FirstNameLabel = new JLabel("First Name");
		FirstNameLabel.setBounds(87, 164, 77, 14);
		contentPane.add(FirstNameLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		EnterFirstNametextField = new JTextField();
		EnterFirstNametextField.setBounds(174, 161, 180, 20);
		contentPane.add(EnterFirstNametextField);
		EnterFirstNametextField.setColumns(10);
	
///////////////////////////////////////////////////////////////////////////////////	
		JLabel MiddleNameLabel = new JLabel("Middle Name");
		MiddleNameLabel.setBounds(87, 192, 77, 14);
		contentPane.add(MiddleNameLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		EnterMiddleNametextField = new JTextField();
		EnterMiddleNametextField.setColumns(10);
		EnterMiddleNametextField.setBounds(174, 189, 180, 20);
		contentPane.add(EnterMiddleNametextField);

///////////////////////////////////////////////////////////////////////////////////	
		JLabel LastNameLabel = new JLabel("Last Name");
		LastNameLabel.setBounds(87, 220, 77, 14);
		contentPane.add(LastNameLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		EnterLastNametextField = new JTextField();
		EnterLastNametextField.setColumns(10);
		EnterLastNametextField.setBounds(174, 217, 180, 20);
		contentPane.add(EnterLastNametextField);
	
///////////////////////////////////////////////////////////////////////////////////	
		JLabel GenderLabel = new JLabel("Gender");
		GenderLabel.setBounds(87, 269, 48, 14);
		contentPane.add(GenderLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		JRadioButton MaleRadioButton = new JRadioButton("Male");
		MaleRadioButton.setSelected(true);
		MaleRadioButton.setBounds(174, 265, 71, 22);
		contentPane.add(MaleRadioButton);
	
///////////////////////////////////////////////////////////////////////////////////	
		JRadioButton FemaleRadioButton = new JRadioButton("Female");
		FemaleRadioButton.setBounds(295, 265, 84, 22);
		contentPane.add(FemaleRadioButton);

///////////////////////////////////////////////////////////////////////////////////	
		ButtonGroup genderGroup = new ButtonGroup();
		genderGroup.add(MaleRadioButton);
		genderGroup.add(FemaleRadioButton);

///////////////////////////////////////////////////////////////////////////////////	
		JSpinner BirthDateSpinner = new JSpinner(
			    new SpinnerDateModel()
			);
			BirthDateSpinner.setBounds(174, 330, 180, 22);
			JSpinner.DateEditor editor =  new JSpinner.DateEditor(BirthDateSpinner, "MM/dd/yyyy");
			BirthDateSpinner.setEditor(editor);
			contentPane.add(BirthDateSpinner);
			
///////////////////////////////////////////////////////////////////////////////////	
	    JLabel BirthDateLabel = new JLabel("Birth Date");
		BirthDateLabel.setBounds(87, 334, 59, 14);
		contentPane.add(BirthDateLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		JLabel MMDDYYYYLabel = new JLabel("MM/DD/YYYY");
		MMDDYYYYLabel.setBounds(174, 305, 84, 14);
		contentPane.add(MMDDYYYYLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		JLabel PhoneLabel = new JLabel("Phone");
		PhoneLabel.setBounds(87, 366, 48, 14);
		contentPane.add(PhoneLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		EnterPhonetextField = new JTextField();
		EnterPhonetextField.setBounds(174, 363, 180, 20);
		contentPane.add(EnterPhonetextField);
		EnterPhonetextField.setColumns(10);
	
///////////////////////////////////////////////////////////////////////////////////	
		JLabel EmailLabel = new JLabel("Email");
		EmailLabel.setBounds(87, 397, 48, 14);
		contentPane.add(EmailLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		EnterEmailtextField = new JTextField();
		EnterEmailtextField.setBounds(174, 394, 180, 20);
		contentPane.add(EnterEmailtextField);
		EnterEmailtextField.setColumns(10);
	
///////////////////////////////////////////////////////////////////////////////////	
		JLabel AddressLabel = new JLabel("Address");
		AddressLabel.setBounds(87, 428, 59, 14);
		contentPane.add(AddressLabel);
	
///////////////////////////////////////////////////////////////////////////////////	
		EnterAddresstextField = new JTextField();
		EnterAddresstextField.setBounds(174, 425, 180, 20);
		contentPane.add(EnterAddresstextField);
		EnterAddresstextField.setColumns(10);
	
///////////////////////////////////////////////////////////////////////////////////	
		JButton SubmitButton = new JButton("Submit");
		SubmitButton.setBounds(183, 456, 88, 22);
		contentPane.add(SubmitButton);
		
		// 👇 THIS LINE MAKES ENTER KEY WORK
		getRootPane().setDefaultButton(SubmitButton);		
		
		// Hover effect
		HoverEffectHelper.applyGreenHover(
		        SubmitButton,
		        new Color(240,240,240),
		        new Color(100,200,100));
		SubmitButton.addActionListener(e -> {

		    try {

		        Connection conn = DatabaseConnection.getConnection();

		        // ==========================
		        // Validate Required Fields
		        // ==========================

		        StringBuilder errors = new StringBuilder();

		        if (EnterUserNametextField.getText().trim().isEmpty())
		            errors.append("• Username is required.\n");

		        if (EnterpasswordField.getPassword().length == 0)
		            errors.append("• Password is required.\n");

		        if (EnterFirstNametextField.getText().trim().isEmpty())
		            errors.append("• First Name is required.\n");

		        if (EnterLastNametextField.getText().trim().isEmpty())
		            errors.append("• Last Name is required.\n");

		        if (EnterPhonetextField.getText().trim().isEmpty())
		            errors.append("• Phone Number is required.\n");

		        if (EnterEmailtextField.getText().trim().isEmpty())
		            errors.append("• Email is required.\n");

		        if (EnterAddresstextField.getText().trim().isEmpty())
		            errors.append("• Address is required.\n");

		        if (errors.length() > 0) {

		            JOptionPane.showMessageDialog(
		                    this,
		                    "Please complete the following fields:\n\n" + errors,
		                    "Missing Information",
		                    JOptionPane.WARNING_MESSAGE);

		            conn.close();
		            return;
		        }

		        // ==========================
		        // Check Duplicate Username
		        // ==========================

		        StringBuilder duplicateErrors = new StringBuilder();

		        PreparedStatement checkUser = conn.prepareStatement(
		                "SELECT * FROM users WHERE username = ?");

		        checkUser.setString(1,
		                EnterUserNametextField.getText().trim());

		        ResultSet rsUser = checkUser.executeQuery();

		        if (rsUser.next()) {
		            duplicateErrors.append("• Username already exists.\n");
		        }

		        rsUser.close();
		        checkUser.close();

		        // ==========================
		        // Check Duplicate Email
		        // ==========================

		        PreparedStatement checkEmail = conn.prepareStatement(
		                "SELECT * FROM users WHERE email = ?");

		        checkEmail.setString(1,
		                EnterEmailtextField.getText().trim());

		        ResultSet rsEmail = checkEmail.executeQuery();

		        if (rsEmail.next()) {
		            duplicateErrors.append("• Email is already registered.\n");
		        }

		        rsEmail.close();
		        checkEmail.close();

		        // ==========================
		        // Show Duplicate Errors
		        // ==========================

		        if (duplicateErrors.length() > 0) {

		            JOptionPane.showMessageDialog(
		                    this,
		                    "Please fix the following:\n\n" + duplicateErrors,
		                    "Duplicate Information",
		                    JOptionPane.WARNING_MESSAGE);

		            conn.close();
		            return;
		        }

		        // ==========================
		        // Insert User
		        // ==========================

		        String sql =
		                "INSERT INTO users "
		                + "(first_name, middle_name, last_name, gender, birth_date, phone, email, address, username, password) "
		                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		        PreparedStatement pst = conn.prepareStatement(sql);

		        pst.setString(1, EnterFirstNametextField.getText());
		        pst.setString(2, EnterMiddleNametextField.getText());
		        pst.setString(3, EnterLastNametextField.getText());

		        String gender = MaleRadioButton.isSelected()
		                ? "Male"
		                : "Female";

		        pst.setString(4, gender);

		        java.util.Date utilDate =
		                (java.util.Date) BirthDateSpinner.getValue();

		        pst.setDate(5, new Date(utilDate.getTime()));

		        pst.setString(6, EnterPhonetextField.getText());
		        pst.setString(7, EnterEmailtextField.getText());
		        pst.setString(8, EnterAddresstextField.getText());
		        pst.setString(9, EnterUserNametextField.getText());
		        pst.setString(10, new String(EnterpasswordField.getPassword()));

		        pst.executeUpdate();

		        JOptionPane.showMessageDialog(
		                this,
		                "Registration Successful!");

		        pst.close();
		        conn.close();

		    	dispose(); // ✅ close login window
		    	LoginPage login = new LoginPage();
		    	login.showWindow(); // open Login page
		    	
		    } catch (Exception ex) {

		        ex.printStackTrace();

		        JOptionPane.showMessageDialog(
		                this,
		                "Error: " + ex.getMessage(),
		                "Database Error",
		                JOptionPane.ERROR_MESSAGE);
		    }
		});
		
	}
}
