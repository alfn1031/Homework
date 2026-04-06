package com.kh.model.vo;

public class Book {
	private int bookId;
	private String bookTitle;
	private String bookAuthor;
	private String publisher;
	public Book() {
		super();
	}
	public Book(int bookId, String bookTitle, String bookAuthor, String publisher) {
		super();
		this.bookId = bookId;
		this.bookTitle = bookTitle;
		this.bookAuthor = bookAuthor;
		this.publisher = publisher;
	}
	public int getBookId() {
		return bookId;
	}
	public String getBookTitle() {
		return bookTitle;
	}
	public String getBookAuthor() {
		return bookAuthor;
	}
	public String getPublisher() {
		return publisher;
	}
	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", bookTitle=" + bookTitle + ", bookAuthor=" + bookAuthor + ", publisher="
				+ publisher + "]";
	}
	
	
}

