package com.chiliFarmingHelperClass;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class TitleBar {

    public static JPanel create(JFrame frame) {

        JPanel titleBar = new JPanel();
        titleBar.setLayout(null);
        titleBar.setBackground(new Color(70, 86, 41));

        int[] mouseX = {0};
        int[] mouseY = {0};

        // Store mouse click position
        titleBar.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                mouseX[0] = evt.getX();
                mouseY[0] = evt.getY();
            }
        });

        // Drag the window
        titleBar.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseDragged(java.awt.event.MouseEvent evt) {

                int x = evt.getXOnScreen();
                int y = evt.getYOnScreen();

                frame.setLocation(
                    x - mouseX[0],
                    y - mouseY[0]
                );
            }
        });

        return titleBar;
    }
}