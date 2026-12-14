package OnlineLibraryManagementSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import OnlineLibraryManagementSystem.Book;
import OnlineLibraryManagementSystem.UserMainForm;
import OnlineLibraryManagementSystem.UserMainForm;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BookSearchForm extends JFrame {

	private JPanel contentPane;
	private JTextField textsearch;
	private static JTable table;
	static Book[] library = new Book[20];
	static DefaultTableModel model;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BookSearchForm sef = new BookSearchForm();
					sef.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public BookSearchForm() {
		UserMainForm sef = new UserMainForm();
		library = sef.getlibrary();
		setTitle("Book Search Form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 679, 409);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Choose");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 22));
		lblNewLabel.setBounds(10, 10, 193, 41);
		contentPane.add(lblNewLabel);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"BookName", "AuthorName"}));
		comboBox.setToolTipText("");
		comboBox.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		comboBox.setBounds(10, 61, 193, 48);
		contentPane.add(comboBox);
		
		textsearch = new JTextField();
		textsearch.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		textsearch.setColumns(10);
		textsearch.setBounds(10, 119, 193, 42);
		contentPane.add(textsearch);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (comboBox.getSelectedItem().equals("BookName")) {
					search(library, textsearch.getText());
				} else if (comboBox.getSelectedItem().equals("AuthorName")) {
					search1(library, textsearch.getText());
				} 
			}
		});
		btnSearch.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btnSearch.setBounds(10, 171, 193, 48);
		contentPane.add(btnSearch);
		
		
		JButton btnBack = new JButton("Back");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserMainForm main = new UserMainForm();
				main.setVisible(true);
				dispose();
			}
		});
		btnBack.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btnBack.setBounds(10, 287, 193, 48);
		contentPane.add(btnBack);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(213, 10, 420, 325);
		contentPane.add(scrollPane);
		table = new JTable();
		table.setModel(new DefaultTableModel(new Object[][] {

		}, new String[] { "Book ID", "Book Name", "Author Name"

		}));
		model = (DefaultTableModel) table.getModel();
		for (int i = 0; i < library.length; i++) {
			String id = " " + library[i].getBid() + " ";
			String name = " " + library[i].getBname() + " ";
			String authorname = " " + library[i].getAuthorName() + " ";
	
			String[] data = new String[] { id, name, authorname };
			model.addRow(data);
		}
		scrollPane.setViewportView(table);
		
		JButton btnNewButton = new JButton("Reset");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Reset();
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btnNewButton.setBounds(10, 229, 193, 38);
		contentPane.add(btnNewButton);
	}
	
		public static void search(Book[] library, String bname) {

		model = (DefaultTableModel) table.getModel();
		((DefaultTableModel) table.getModel()).setNumRows(0);
		for (int i = 0; i < library.length; i++) {
			if (library[i].getBname().equals(bname)) {
				String id = " " + library[i].getBid() + " ";
				String name = " " + library[i].getBname() + " ";
				String aname = " " + library[i].getAuthorName() + " ";
				String[] data = new String[] { id, name, aname };
				model.addRow(data);
			}
		}
	}
		public static void search1(Book[] library, String authorname) {

			model = (DefaultTableModel) table.getModel();
			((DefaultTableModel) table.getModel()).setNumRows(0);
			for (int i = 0; i < library.length; i++) {
				if (library[i].getAuthorName().equals(authorname)) {
					String id = " " + library[i].getBid() + " ";
					String name = " " + library[i].getBname() + " ";
					String aname = " " + library[i].getAuthorName() + " ";
					String[] data = new String[] { id, name, aname };
					model.addRow(data);
				}
			}
		}
		
		public static void Reset() {

			model.setRowCount(0);
			UserMainForm sf = new UserMainForm();
			library = sf.getlibrary();
			for (int i = 0; i < library.length; i++) {
				String id = " " + library[i].getBid() + " ";
				String name = " " + library[i].getBname() + " ";
				String aname = " " + library[i].getAuthorName() + " ";

				String[] data = new String[] { id, name, aname };
				model.addRow(data);
			
			}}

	
}
