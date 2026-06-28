package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.MiniCaculatorAction;
import model.MiniCaculatorMode;

public class MiniCaculatorView extends JFrame{
	private MiniCaculatorMode miniCaculatorModel;
	private JTextField jTex_1;
	private JTextField jTex_2;
	private JTextField jTex_3;

	public MiniCaculatorView() throws HeadlessException {
		this.miniCaculatorModel = new MiniCaculatorMode();
		this.init();
	}

	private void init() {
		this.setTitle("Caculator");
		this.setSize(400, 250);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		
		JPanel jPanel = new JPanel();
		jPanel.setLayout(new GridLayout(4, 1));
		
		//Dong 1
		Font font = new Font("Arial", Font.BOLD, 15);
		
		JLabel jlabel_1 = new JLabel("So 1:");
		jTex_1 = new JTextField(10);
		jTex_1.setFont(font);
		jlabel_1.setFont(font);
		jPanel.add(jlabel_1);
		jPanel.add(jTex_1);
		
		//Dong 2
		JLabel jlabel_2 = new JLabel("So 2:");
		jlabel_2.setFont(font);
		jTex_2 = new JTextField(10);
		jTex_2.setFont(font);
		jPanel.add(jlabel_2);
		jPanel.add(jTex_2);
		
		//Dong 3
		JLabel jlabel_3 = new JLabel("Ket qua:");
		jlabel_3.setFont(font);
		jTex_3 = new JTextField(10);
		jTex_3.setFont(font);
		jPanel.add(jlabel_3);
		jPanel.add(jTex_3);
		
		//Button phep tinh
		JPanel jpl = new JPanel(new FlowLayout(FlowLayout.CENTER));
		add(jpl);
		
		JButton j1 = new JButton("Cộng");
		JButton j2 = new JButton("Trừ");
		JButton j3 = new JButton("Nhân");
		JButton j4 = new JButton("Chia");
		
		jpl.add(j1);
		jpl.add(j2);
		jpl.add(j3);
		jpl.add(j4);
		
		
		//Button
		JPanel jpanel2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
		add(jpanel2);
		
		JButton jb1 = new JButton("Giải");
		JButton jb2 = new JButton("Xóa");
		JButton jb3 = new JButton("Thoát");
		
		jpanel2.add(jb1);
		jpanel2.add(jb2);
		jpanel2.add(jb3);
		
		//Su kien cua caculator
		MiniCaculatorAction mini = new MiniCaculatorAction(this);
		j1.addActionListener(mini);
		j2.addActionListener(mini);
		j3.addActionListener(mini);
		j4.addActionListener(mini);
		
		this.setLayout(new FlowLayout());
		this.add(jPanel, FlowLayout.LEFT);
		this.setVisible(true);
	}
		public void cong() {
			double firstValue = Double.valueOf(jTex_1.getText());
			double secondValue = Double.valueOf(jTex_2.getText());
			this.miniCaculatorModel.setFirstValue(firstValue);
			this.miniCaculatorModel.setSecondValue(secondValue);
			this.miniCaculatorModel.cong();
			this.jTex_3.setText(this.miniCaculatorModel.getAnswer()+"");
		}
		
		public void tru() {
			double firstValue = Double.valueOf(jTex_1.getText());
			double secondValue = Double.valueOf(jTex_2.getText());
			this.miniCaculatorModel.setFirstValue(firstValue);
			this.miniCaculatorModel.setSecondValue(secondValue);
			this.miniCaculatorModel.tru();
			this.jTex_3.setText(this.miniCaculatorModel.getAnswer()+"");
		}
		
		public void nhan() {
			double firstValue = Double.valueOf(jTex_1.getText());
			double secondValue = Double.valueOf(jTex_2.getText());
			this.miniCaculatorModel.setFirstValue(firstValue);
			this.miniCaculatorModel.setSecondValue(secondValue);
			this.miniCaculatorModel.nhan();
			this.jTex_3.setText(this.miniCaculatorModel.getAnswer()+"");
		}
		
		public void chia() {
			double firstValue = Double.valueOf(jTex_1.getText());
			double secondValue = Double.valueOf(jTex_2.getText());
			this.miniCaculatorModel.setFirstValue(firstValue);
			this.miniCaculatorModel.setSecondValue(secondValue);
			this.miniCaculatorModel.chia();
			this.jTex_3.setText(this.miniCaculatorModel.getAnswer()+"");
		}
		
		
	

	
	
	
	

}
