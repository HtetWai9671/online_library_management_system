package OnlineLibraryManagementSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UserMainForm extends JFrame {

	private JPanel contentPane;
	private JTextField txtUserMainForm;
	Book[] library=new Book[20];
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UserMainForm frame = new UserMainForm();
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
	public UserMainForm() {
		
		library [0]=new Book(1, "To Kill a Mockingbird", "Harper Lee");
		library [1]=new Book(2, "1984", "George Orwell");
		library [2]=new Book(3, "Pride and Prejudice", "Jane Austen");
		library [3]=new Book(4, "The Great Gatsby", "F. Scott Fitzgerald");
		library [4]=new Book(5, "Harry Potter and the Sorcerer's Stone", "J.K. Rowling");
		library [5]=new Book(6, "The Lord of the Rings", "J.R.R. Tolkien");
		library [6]=new Book(7, "The Catcher in the Rye", "J.D. Salinger");
		library [7]=new Book(8, "The Hobbit", "J.R.R. Tolkien");
		library [8]=new Book(9, "Brave New World", "Aldous Huxley");
		library [9]=new Book(10, "To the Lighthouse", "Virginia Woolf");
		library [10]=new Book(11, "Fahrenheit 451", "Ray Bradbury");
		library [11]=new Book(12, "Crime and Punishment", "Fyodor Dostoevsky");
		library [12]=new Book(13, "Moby-Dick", "Herman Melville");
		library [13]=new Book(14, "The Adventures of Huckleberry Finn", "Mark Twain");
		library [14]=new Book(15, "One Hundred Years of Solitude", "Gabriel Garcia Marquez");
		library [15]=new Book(16, "The Divine Comedy", "Dante Alighieri");
		library [16]=new Book(17, "The Picture of Dorian Gray", "Oscar Wilde");
		library [17]=new Book(18, "The Chronicles of Narnia", "C.S. Lewis");
		library [18]=new Book(19, "Jane Eyre", "Charlotte Bronte");
		library [19]=new Book(20, "The Alchemist", "Paulo Coelho");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 647, 410);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtUserMainForm = new JTextField();
		txtUserMainForm.setHorizontalAlignment(SwingConstants.CENTER);
		txtUserMainForm.setFont(new Font("Times New Roman", Font.PLAIN, 24));
		txtUserMainForm.setText("User Main Form");
		txtUserMainForm.setBounds(0, 0, 645, 53);
		contentPane.add(txtUserMainForm);
		txtUserMainForm.setColumns(10);
		
		JButton btnNewButton = new JButton("Book Search Form");
		btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				BookSearchForm sef = new BookSearchForm();
				sef.setVisible(true);
				dispose();
			}
		});
		btnNewButton.setBounds(83, 180, 184, 43);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Book Sort Form");
		btnNewButton_1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				BookSortForm ssf = new BookSortForm();
				ssf.setVisible(true);
				dispose();
			}
		});
		btnNewButton_1.setBounds(350, 180, 184, 43);
		contentPane.add(btnNewButton_1);
	}
	public Book[] getlibrary() {
		return library;
	}
}