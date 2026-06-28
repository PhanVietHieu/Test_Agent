package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;

import view.MiniCaculatorView;

public class MiniCaculatorAction extends JFrame implements ActionListener {
	private MiniCaculatorView miniCaculatorView;
	
	
	public MiniCaculatorAction(MiniCaculatorView miniCaculatorView) {
		this.miniCaculatorView = miniCaculatorView;
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		
		String button = e.getActionCommand();
		if(button.equals("Cộng")) {
			this.miniCaculatorView.cong();
		}else if(button.equals("Trừ")) {
			this.miniCaculatorView.tru();
		}else if(button.equals("Nhân")) {
			this.miniCaculatorView.nhan();
		}else if(button.equals("Chia")) {
			this.miniCaculatorView.chia();
		}
		
		
	}

}
