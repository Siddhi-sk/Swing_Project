package swinng;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegistrationFrame extends JFrame implements ActionListener{
	JLabel lblname,lbladdress,lblemail,lblphone,lblusername,lblpassword;
	JTextField txtname,txtaddress,txtemail,txtphone,txtusername;
	JPasswordField txtpassword;
	private JButton btnregister;
	
	public RegistrationFrame() {
		lblname = new JLabel("Enter Name ");
		lblname.setBounds(80, 22, 89, 36);
		lblname.setBackground(new Color(240, 240, 240));
		lbladdress = new JLabel("Enter Address ");
		lbladdress.setBounds(80, 63, 134, 36);
		lblemail = new JLabel("Enter Email ");
		lblemail.setBounds(80, 105, 121, 20);
		lblphone = new JLabel("Enter Phone ");
		lblphone.setBounds(80, 142, 134, 20);
		lblusername = new JLabel("Enter User Name ");
		lblusername.setBounds(80, 167, 109, 20);
		lblpassword = new JLabel("Enter Password ");
		lblpassword.setBounds(80, 200, 122, 14);
		
		txtname = new JTextField();
		txtname.setBounds(244, 30, 168, 20);
		txtaddress = new JTextField();
		txtaddress.setBounds(244, 71, 168, 20);
		txtemail = new JTextField();
		txtemail.setBounds(254, 105, 168, 20);
		txtphone = new JTextField();
		txtphone.setBounds(264, 136, 168, 20);
		txtusername = new JTextField();
		txtusername.setBounds(274, 167, 168, 20);
		txtpassword= new JPasswordField();
		txtpassword.setBounds(284, 197, 168, 20);
		getContentPane().setLayout(null);
		
		getContentPane().add(lblname);
		getContentPane().add(txtname);
		getContentPane().add(lbladdress);
		getContentPane().add(txtaddress);
		getContentPane().add(lblemail);
		getContentPane().add(txtemail);
		getContentPane().add(lblphone);
		getContentPane().add(txtphone);
		getContentPane().add(lblusername);
		getContentPane().add(txtusername);
		getContentPane().add(lblpassword);
		getContentPane().add(txtpassword);
		
		btnregister = new JButton("Register");
		btnregister.setBounds(167, 242, 89, 23);
		getContentPane().add(btnregister);
		
		btnregister.addActionListener(this);
		
		setSize(600,500);
		setVisible(true);
		setTitle("Registration ");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==btnregister) {
			this.dispose();
			new LoginFrame();
		}
		
	}
}
