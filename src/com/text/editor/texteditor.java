package com.text.editor;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class texteditor implements ActionListener {
	
	JFrame frame;
	JTextArea text;
	ImageIcon image;
	JMenuItem loaditem, saveitem, saveasitem, exititem;
	JMenuBar menubar;
	JMenu filemenu, editmenu, aboutmenu;
	JMenuItem copy, paste, cut, selectall;
	JMenuItem aboutitem;
	JScrollPane scroll;
	
	File currentFile = null;
	
	public texteditor() {
		
		//WINDOWS
		
		frame = new JFrame();
			frame.setSize(600, 700);
			frame.setTitle("Text Editor");
			frame.setResizable(false);
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
					
		//ICON IMAGE 
					
		image = new ImageIcon("resources/download.png");
			frame.setIconImage(image.getImage());
	
		//TEXT AREA
				
		text = new JTextArea();
			text.setFont(new Font("Sans-serif", Font.PLAIN, 14));
			text.setLineWrap(true);
			text.setWrapStyleWord(true);
		
		//SCROLL BAR
			 
		scroll = new JScrollPane(text);
			frame.add(scroll);

		//MENU BAR
					
		menubar = new JMenuBar();
			frame.setJMenuBar(menubar);
					
		//MENU (PRIMARY)
					
		filemenu = new JMenu("File");
			menubar.add(filemenu);
		editmenu = new JMenu("Edit");
			menubar.add(editmenu);
		aboutmenu = new JMenu("About");
			menubar.add(aboutmenu);
				
		//FILE MENU
				
		loaditem = new JMenuItem("Load");
			filemenu.add(loaditem);
			loaditem.addActionListener(this);		
		saveitem = new JMenuItem("Save");
			filemenu.add(saveitem );
			saveitem.addActionListener(this);
		saveasitem = new JMenuItem("Save as");
			filemenu.add(saveasitem);
			saveasitem.addActionListener(this);
		exititem = new JMenuItem("Exit");
			filemenu.add(exititem);
			exititem.addActionListener(this);
					
		//EDIT MENU
				
		copy = new JMenuItem("Copy (Ctrl + C)");
			editmenu.add(copy);
			copy.addActionListener(this);
		paste = new JMenuItem("Paste (Ctrl + V)");
			editmenu.add(paste);
			paste.addActionListener(this);
		cut = new JMenuItem("Cut (Ctrl + X)");
			editmenu.add(cut);
			cut.addActionListener(this);
		selectall = new JMenuItem("Select All (Ctrl + A)");
			editmenu.add(selectall);	
			selectall.addActionListener(this);
					
		//ABOUT	ITEM
		
		aboutitem = new JMenuItem("About Me");
			aboutmenu.add(aboutitem);
			aboutitem.addActionListener(this);
			
			
		//VISIBILITY
		frame.setVisible(true);
	}	
		@Override
		public void actionPerformed(ActionEvent e) {
			
			//LOAD
			if(e.getSource() == loaditem) {
				JFileChooser fileload = new JFileChooser();
				int response = fileload.showOpenDialog(null);
				
				
				if (response == JFileChooser.APPROVE_OPTION) {
					File file = new File(fileload.getSelectedFile().getAbsolutePath());
					
					currentFile = file;
					frame.setTitle("Text Editor - " + file.getName());
					
						try {
							Scanner fileIn = new Scanner(file);
							if(file.isFile()) {
								text.setText("");
								while (fileIn.hasNextLine()) {
									text.append(fileIn.nextLine() + "\n");
							}
						}
						
						fileIn.close();
				} catch (FileNotFoundException ex) {
					ex.printStackTrace();
				}
			}
		}
		
			//SAVE AS
			
			if(e.getSource() == saveasitem) {
				JFileChooser filesave = new JFileChooser();
				int response = filesave.showSaveDialog(null);
				
				if (response == JFileChooser.APPROVE_OPTION) {
					File file = new File(filesave.getSelectedFile().getAbsolutePath());
					
					currentFile = file;
					frame.setTitle("Text Editor - " + file.getName());
					
					try {
						PrintWriter fileOut = new PrintWriter(file);
						fileOut.println(text.getText());
						fileOut.close();
					} catch (FileNotFoundException ex) {
						ex.printStackTrace();
					}
				}
			}
			
			//SAVE
			
			if(e.getSource() == saveitem) {
				if (currentFile != null) {
					try {
						PrintWriter fileOut = new PrintWriter(currentFile);
						fileOut.println(text.getText());
						fileOut.close();
				} catch (FileNotFoundException ex) {
					ex.printStackTrace();
				}	
			} else {
				actionPerformed(new ActionEvent(saveasitem, ActionEvent.ACTION_PERFORMED, null));
				}
			}
			
			// EXIT
			
			if(e.getSource() == exititem) {
				System.exit(0);
			}
			
			//COMMAND
			
			if(e.getSource() == copy) {
				text.copy();
			}
			
			if(e.getSource() == cut) {
				text.cut();
			}
			
			if(e.getSource() == paste) {
				text.paste();
			}
			
			if(e.getSource() == selectall) {
				text.selectAll();
			}
			
			if(e.getSource() == aboutitem) {
				new about();
			}
	}
	
	public static void main(String[] args) {
		new texteditor();
			
	}
}