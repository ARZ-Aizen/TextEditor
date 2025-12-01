package com.text.editor;

import java.awt.Component;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class about {

    JFrame frame = new JFrame();
    ImageIcon image;
    
    about() {
        
        frame.setTitle("About");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        image = new ImageIcon("resources/download.png");
		frame.setIconImage(image.getImage());
		
        // Main Panel 
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20)); 
        
        // 1. TITLE
        JLabel title = new JLabel("Text Editor");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT); 
        
        // 2. VERSION
        JLabel version = new JLabel("Version 1.0");
        version.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        version.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Spacer
        JLabel space = new JLabel(" ");
        
        // 3. AUTHOR
        JLabel label = new JLabel("Developed by Allan Oiga");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // 4. COPYRIGHT
        JLabel copyright = new JLabel("© 2025 All Rights Reserved");
        copyright.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        copyright.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(title);
        panel.add(version);
        panel.add(space); 
        panel.add(label);
        panel.add(copyright);
        
        frame.add(panel);
        frame.setVisible(true);
        
    }
}