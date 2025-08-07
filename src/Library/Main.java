package Library;

public class Main {
	public static void main(String[] args) {
		Library library = new Library();
		User u1 = new User("Sachin", "sachindhanik@gmail.com", "123456789");
		library.addUser(u1);
		Book b1 = new Book("Java Basics", "James Gosling", false);
		Book b2 = new Book("Data Structure", "Mark Allen", false);
		library.addBook(b1);
		library.addBook(b2);
		
		library.issueBook("Java Basics", "Sachin");
		
		library.viewBooks();
		
		library.returnBook("Java Basics");
		
		library.viewBooks();

	}

}
