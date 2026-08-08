package com.chiliFarmingHelperClass;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JLabel;

public class HoverEffectHelper {

    // Green hover
    public static void applyGreenHover(
            JButton button,
            Color normalColor,
            Color hoverColor) {

        button.setBackground(normalColor);
        button.setFocusPainted(false);
        button.setOpaque(true);

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(normalColor);
            }
        });
    }

    // Red hover
    public static void applyRedHover(
            JButton button,
            Color normalColor,
            Color hoverColor) {

        button.setBackground(normalColor);
        button.setFocusPainted(false);
        button.setOpaque(true);

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(normalColor);
            }
        });
    }
    
    //Blue to Red Hover
    public static void applyblueToRedHover(
    		JLabel label) {
    
        label.addMouseListener(new MouseAdapter() {

	    // Hover effect
	    public void mouseEntered(java.awt.event.MouseEvent evt) {
	    	label.setForeground(Color.RED); // highlight color
	    }

	    public void mouseExited(java.awt.event.MouseEvent evt) {
	    	label.setForeground(Color.BLUE); // normal color
	    }


	});
}
}