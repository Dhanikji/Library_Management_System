package Library;

import java.time.LocalDate;

public class Book {
	private String title;
	private String author;
	private boolean isIssued;
	private LocalDate issueDate;

	public Book(String title, String author, boolean isIssued) {
		this.title = title;
		this.author = author;
		this.isIssued = false;
		this.issueDate = null;
	};

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public LocalDate getIssueDate() {
		return issueDate;
	}

	public void issueBook() {
		if (!isIssued) {
			isIssued = true;
			issueDate = LocalDate.now();
			System.out.println("Book is issued on :" + issueDate);
		} else {
			System.out.println("Book is already issued");
		}
	}

	public void returnBook() {
		if (isIssued) {
			isIssued = false;
			issueDate = null;
			System.out.println("Book returned");

		} else {
			System.out.println("Book is not issued");
		}

	}
	public boolean isIssued() {
	    return isIssued;
	}




}
