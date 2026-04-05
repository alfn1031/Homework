package com.kh.controller;

import java.util.List;

import com.kh.model.dto.BookDto;
import com.kh.model.vo.Book;
import com.kh.service.LibraryService;

public class LibraryController {
	private LibraryService ls = new LibraryService();
	
	public List<Book> selectAll() {
		List<Book> list = ls.selectAll();
		return list;
	}
	
	public void addBook(String title, String athour, String publisher) {
		
	}
	
	public Book addBook(BookDto fpd) {
		return ls.addBook(fpd);
	}
	
	public Boolean idCheck(int id) {
		ls.idCheck(id);
		return ls.idCheck(id);
	}
	
	public void updateBook(int id, BookDto book) {
		ls.updateBook(id, book);
	}
	
	public String deleteBook(int id) {
		return ls.deleteBook(id);
	}
	
}
