package main;

import javax.swing.SwingUtilities;

import gui.LoginFrame;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    SwingUtilities.invokeLater(()->{
    	LoginFrame  loginFrame =new LoginFrame();
    	loginFrame.setVisible(true);
    });
	}

}
