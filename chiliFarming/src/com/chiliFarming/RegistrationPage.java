package com.chiliFarming;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import java.awt.Image;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RegistrationPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtGigilMoko;
	private int xMouse, yMouse;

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
		
		txtGigilMoko = new JTextField();
		txtGigilMoko.setBounds(124, 49, 180, 20);
		txtGigilMoko.setText("NICE TRY GIGIL MOKO");
		contentPane.add(txtGigilMoko);
		txtGigilMoko.setColumns(10);
		
		JPanel TitleBarpanel = new JPanel();
		TitleBarpanel.setBackground(new Color(70, 86, 41));
		TitleBarpanel.setBounds(0, 0, 450, 39);
		contentPane.add(TitleBarpanel);
		TitleBarpanel.setLayout(null);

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

		        setLocation(x - xMouse, y - yMouse);
		    }
		});
		
		// Load original close icon image
		ImageIcon closeicon = new ImageIcon("E:\\Business\\Chili Farming\\Button\\CloseButton.jpg");

		// Resize to match button size
		Image closeimg = closeicon.getImage();
		Image closeresizedImg = closeimg.getScaledInstance(30, 25, Image.SCALE_SMOOTH);
		ImageIcon closeresizedIcon = new ImageIcon(closeresizedImg);
		
		JButton XButton = new JButton("");
		XButton.setBounds(403, 0, 47, 39);
		TitleBarpanel.add(XButton);
		
		// Set Icon
		XButton.setIcon(closeresizedIcon);

		// Action = Close Window
		XButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	dispose();
		    }
		});
		
		XButton.setFocusPainted(false);
		XButton.setBorderPainted(false);
		XButton.setContentAreaFilled(true);
		XButton.setBackground(new Color(70, 86, 41)); // normal title bar color
		
		// Load original close icon image
		ImageIcon minimizeIcon = new ImageIcon("E:\\Business\\Chili Farming\\Button\\Minimize.jpg");

		// Resize to match button size
		Image minimg = minimizeIcon.getImage();
		Image minresizedImg = minimg.getScaledInstance(30, 25, Image.SCALE_SMOOTH);
		ImageIcon minresizedIcon = new ImageIcon(minresizedImg);
	
		JButton MinimizeButton = new JButton("");
		MinimizeButton.setBounds(367, 0, 36, 39);
		TitleBarpanel.add(MinimizeButton);
				
				// Set Icon
				MinimizeButton.setIcon(minresizedIcon);
						        
				// Action = minimize window
				MinimizeButton.addActionListener(new ActionListener() {
						   public void actionPerformed(ActionEvent e) {
						        setState(JFrame.ICONIFIED);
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

		XButton.addMouseListener(new java.awt.event.MouseAdapter() {

		    public void mouseEntered(java.awt.event.MouseEvent evt) {
		        XButton.setBackground(Color.RED); // hover = red
		    }

		    public void mouseExited(java.awt.event.MouseEvent evt) {
		        XButton.setBackground(new Color(70, 86, 41)); // normal color
		    }
		});		


	}
}
