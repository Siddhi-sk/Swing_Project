package swinng;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Font;

public class ProjectFrame extends JFrame implements ActionListener{
	JLabel lblno1,lblno2,lblans;
	JTextField txtno1,txtno2;
	JButton btnplus, btnminus,btnmult, btndiv,btnexit;
	
	public ProjectFrame() {
		getContentPane().setBackground(new Color(0, 255, 64));
		// create all instances
		lblno1 = new JLabel("Enter first number ");
		lblno1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblno1.setBounds(58, 8, 124, 17);
		txtno1=new JTextField();
		txtno1.setBounds(238, 6, 55, 20);
		lblno2=new JLabel("enter second number ");
		lblno2.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblno2.setBounds(58, 46, 149, 14);
		txtno2=new JTextField();
		txtno2.setBounds(248, 43, 55, 20);
		btnminus=new JButton("Subtrction");
		btnminus.setBackground(new Color(0, 255, 255));
		btnminus.setBounds(124, 89, 104, 23);
		btnmult=new JButton("Multiplication");
		btnmult.setBackground(new Color(0, 255, 255));
		btnmult.setBounds(238, 89, 112, 23);
		btndiv=new JButton("Division");
		btndiv.setBackground(new Color(0, 255, 255));
		btndiv.setBounds(360, 89, 69, 23);
		btnexit=new JButton("Exit");
		btnexit.setBackground(new Color(0, 255, 255));
		btnexit.setBounds(434, 89, 90, 23);
		getContentPane().setLayout(null);
		// complete all other components instantiation
		getContentPane().add(lblno1);
		btnplus=new JButton("Addition");
		btnplus.setBackground(new Color(0, 255, 255));
		btnplus.setBounds(23, 89, 93, 23);
		getContentPane().add(btnplus);
		lblans=new JLabel();
		lblans.setSize(55, 20);
		lblans.setLocation(196, 126);
		
		// register the buttons for event handling
		btnplus.addActionListener(this);
		getContentPane().add(lblno2);
		getContentPane().add(txtno1);
		getContentPane().add(txtno2);
		getContentPane().add(btnminus);
		getContentPane().add(btnmult);
		getContentPane().add(btndiv);
		getContentPane().add(btnexit);
		getContentPane().add(lblans);
		btnminus.addActionListener(this);
		btnmult.addActionListener(this);
		btndiv.addActionListener(this);
		btnexit.addActionListener(this);
		// set all settings
		setSize(550,200);
		setVisible(true);
		setLocationRelativeTo(null);
		setTitle("calculator");
		
		System.out.println("Main Project Will Start Here");
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==btnplus) {
			int n1=Integer.parseInt(txtno1.getText());
			int n2=Integer.parseInt(txtno2.getText());
			int ans=n1+n2;
			lblans.setText(String.valueOf(ans));
			//JOptionPane.showMessageDialog(this,ans);
		}
		else if(e.getSource()==btnminus) {
		
			int n1=Integer.parseInt(txtno1.getText());
             int n2=Integer.parseInt(txtno2.getText());
			int ans=n1-n2;
			lblans.setText(String.valueOf(ans));

			//JOptionPane.showMessageDialog(this,ans);
		}
		else if(e.getSource()==btnmult) {
		
			int n1=Integer.parseInt(txtno1.getText());
			int n2=Integer.parseInt(txtno2.getText());
			int ans=n1*n2;
			lblans.setText(String.valueOf(ans));
			//JOptionPane.showMessageDialog(this,ans);
		}
		else if(e.getSource()==btndiv) {
		
			int n1=Integer.parseInt(txtno1.getText());
	        int n2=Integer.parseInt(txtno2.getText());
			int ans=n1/n2;
			lblans.setText(String.valueOf(ans));
			//JOptionPane.showMessageDialog(this,ans);
		}
		else if(e.getSource()==btnexit) {
			this.dispose();
		}
		
		
	}
}

