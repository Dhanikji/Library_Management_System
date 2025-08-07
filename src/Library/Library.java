package Library;

import java.util.ArrayList;
import java.util.List;

public class Library {
	private List<Book> books;
	private List<User> users;

	public Library() {
		books = new ArrayList<>();
		users = new ArrayList<>();
	}

	// Add book to library
	public void addBook(Book book) {
		books.add(book);
		System.out.println("Book added: " + book.getTitle());
	}

	// Add user to library
	public void addUser(User user) {
		users.add(user);
		System.out.println("User added: " + user.getName());
	}

	// Issue book to user by title
	public void issueBook(String bookTitle, String userName) {
		for (Book book : books) {
			if (book.getTitle().equalsIgnoreCase(bookTitle)) {
				if (!book.isIssued()) {
					book.issueBook();
					System.out.println("Book issued to: " + userName);
				} else {
					System.out.println("Book is already issued.");
				}
				return;
			}
		}
		System.out.println("Book not found.");
	}

	// Return book by title
	public void returnBook(String bookTitle) {
		for (Book book : books) {
			if (book.getTitle().equalsIgnoreCase(bookTitle)) {
				book.returnBook();
				return;
			}
		}
		System.out.println("Book not found.");
	}

	// View all books
	public void viewBooks() {
		System.out.println("\n Library Books:\n");

		for (Book book : books) {
			System.out.println("Title     : " + book.getTitle());
			System.out.println("Author    : " + book.getAuthor());
			System.out.println("Issued    : " + (book.isIssued() ? "Yes" : "No"));
			System.out.println("Issue Date: " + (book.getIssueDate() != null ? book.getIssueDate() : "-"));
			System.out.println("-------------------------------------");
		}
	}

}
