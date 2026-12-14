package OnlineLibraryManagementSystem;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LoginForm extends JFrame {

	private JPanel contentPane;
	private JTextField Txtname;
	private JPasswordField Txtpassword;
	static DefaultTableModel model;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginForm frame = new LoginForm();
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
	public LoginForm() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Login to Library");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));
		lblNewLabel.setBounds(111, 22, 226, 41);
		contentPane.add(lblNewLabel);
		
		JLabel username = new JLabel("Username");
		username.setFont(new Font("Times New Roman", Font.BOLD, 20));
		username.setBounds(75, 89, 119, 30);
		contentPane.add(username);
		
		JLabel password = new JLabel("Password");
		password.setFont(new Font("Times New Roman", Font.BOLD, 20));
		password.setBounds(75, 136, 119, 30);
		contentPane.add(password);
		
		Txtname = new JTextField();
		Txtname.setFont(new Font("Times New Roman", Font.BOLD, 20));
		Txtname.setBounds(204, 92, 173, 30);
		contentPane.add(Txtname);
		Txtname.setColumns(10);
		
		Txtpassword = new JPasswordField();
		Txtpassword.setFont(new Font("Times New Roman", Font.BOLD, 20));
		Txtpassword.setBounds(204, 139, 173, 30);
		contentPane.add(Txtpassword);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String username = Txtname.getText();
				String password = Txtpassword.getText();
				if(username.equals("Yami")&&password.equals("ANS")) {
					JOptionPane.showMessageDialog(null, "Login Successful");
					UserMainForm us = new UserMainForm();
					us.setVisible(true);
					dispose();
				}
				else if (!username.equals("Yami")&&password.equals("ANS")) {
					JOptionPane.showMessageDialog(null, "Invalid  Username");
				}
				else if (username.equals("Yami")&&!password.equals("ANS")) {
					JOptionPane.showMessageDialog(null, "Invalid  Password");
				}
				else {
					JOptionPane.showMessageDialog(null, "Invalid  Username & Password");
				}
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton.setBounds(109, 203, 85, 30);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Reset");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Txtname.setText("");
		        Txtpassword.setText("");
			}

		
		});
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton_1.setBounds(222, 203, 85, 30);
		contentPane.add(btnNewButton_1);
	}
}
