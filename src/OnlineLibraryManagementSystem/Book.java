package OnlineLibraryManagementSystem;

public class Book {

	int Bid;
	String Bname;
	String AuthorName;
	
	public Book(int bid, String bname, String authorname) {
		super();
		Bid = bid;
		Bname = bname;
		AuthorName = authorname;
		}
	public int getBid() {
		return Bid;
	}
	public void setBid(int bid) {
		Bid = bid;
	}
	public String getBname() {
		return Bname;
	}
	public void setBname(String bname) {
		Bname = bname;
	}
	public String getAuthorName() {
		return AuthorName;
	}
	public void setAuthorName(String authorname) {
		AuthorName = authorname;
	}
}
