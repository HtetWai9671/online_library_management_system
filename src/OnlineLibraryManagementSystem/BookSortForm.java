package OnlineLibraryManagementSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import OnlineLibraryManagementSystem.Book;
import OnlineLibraryManagementSystem.UserMainForm;

import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BookSortForm extends JFrame {

	private JPanel contentPane;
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
					BookSortForm ssf = new BookSortForm();
					ssf.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public BookSortForm() {
		setTitle("Book Sort Form");
		UserMainForm sf = new UserMainForm();
		library = sf.getlibrary();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 628, 443);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Book Name", "Author Name"}));
		comboBox.setToolTipText("");
		comboBox.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		comboBox.setBounds(20, 61, 193, 48);
		contentPane.add(comboBox);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnBack_1 = new JButton("Back");
		btnBack_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserMainForm main = new UserMainForm();
				main.setVisible(true);
				dispose();
			}
		});
		btnBack_1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btnBack_1.setBounds(20, 277, 193, 48);
		contentPane.add(btnBack_1);
		
		JButton btnBack = new JButton("Reset");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
Reset();
			}

			private void Reset() {
					model.setRowCount(0);
					UserMainForm sf = new UserMainForm();
					library = sf.getlibrary();
					for (int i = 0; i < library.length; i++) {
						String id = " " + library[i].getBid() + " ";
						String name = " " + library[i].getBname() + " ";
						String aname = " " + library[i].getAuthorName() + " ";

						String[] data = new String[] { id, name, aname };
						model.addRow(data);
					
				}
				
			}
		});
		btnBack.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btnBack.setBounds(20, 216, 193, 48);
		contentPane.add(btnBack);
		
		JButton btnNewButton = new JButton("Sort");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (comboBox.getSelectedItem().equals("Book Name")) {
					sort(library);
					model = (DefaultTableModel) table.getModel();
					((DefaultTableModel) table.getModel()).setNumRows(0);
					for (int i = 0; i < library.length; i++) {
						String id = " " + library[i].getBid() + " ";
						String name = " " + library[i].getBname() + " ";
						String aname = " " + library[i].getAuthorName() + " ";
						String[] data = new String[] { id, name, aname };
						model.addRow(data);
					}
				} else if (comboBox.getSelectedItem().equals("Author Name")) {
					sortauthor(library);
					model = (DefaultTableModel) table.getModel();
					((DefaultTableModel) table.getModel()).setNumRows(0);
					for (int i = 0; i < library.length; i++) {
						String id = " " + library[i].getBid() + " ";
						String name = " " + library[i].getBname() + " ";
						String aname = " " + library[i].getAuthorName() + " ";
						String[] data = new String[] { id, name, aname };
						model.addRow(data);
					}
				}
			}

			private void sortauthor(Book[] library) {
				for (int i = 0; i < library.length; i++) {
					for (int j = 1; j < library.length - i; j++) {
						if (library[j - 1].getAuthorName().compareTo(library[j].getAuthorName()) > 0) {
							Book temp = library[j - 1];
							library[j - 1] = library[j];
							library[j] = temp;
						}
					}
				}
			}

			private void sort(Book[] library) {
				for (int i = 0; i < library.length; i++) {
					for (int j = 1; j < library.length - i; j++) {
						if (library[j - 1].getBname().compareTo(library[j].getBname()) > 0) {
							Book temp = library[j - 1];
							library[j - 1] = library[j];
							library[j] = temp;
						}
					}
				}
				
			}
			});
		btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btnNewButton.setBounds(20, 149, 193, 48);
		contentPane.add(btnNewButton);
		
		
		
		JLabel lblNewLabel = new JLabel("Choose");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 22));
		lblNewLabel.setBounds(20, 10, 193, 41);
		contentPane.add(lblNewLabel);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(251, 26, 363, 312);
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
	}

	}




