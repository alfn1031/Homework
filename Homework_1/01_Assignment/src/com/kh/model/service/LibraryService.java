package com.kh.model.service;

import java.util.ArrayList;
import java.util.List;

import com.kh.model.dao.BookDao;
import com.kh.model.dto.BookDto;
import com.kh.model.vo.Book;

public class LibraryService {
	private List<Book> list = new ArrayList<>();
	private int id = 0;
	{
		list.add(new Book(++id, "홍길동전", "홍길동", "붉은동전출판사"));
		list.add(new Book(++id, "심청전", "심청", "인당수출판사"));
		list.add(new Book(++id, "별주부전", "자라", "용궁출판사"));
	}
	
	public void addBook(int id, String title, String author, String publisher) {
		Book addBook = new Book(id, title, author, publisher);
		list.add(addBook);
		System.out.println(addBook.getBookTitle());
		
	}
	
	public List<Book> selectAll() {
		return list;
	}
	
	public Book addBook(BookDto fpd) {
		list.add(new Book(++id, fpd.getTitle(), fpd.getAuthor(), fpd.getPublisher()));
		return list.get(list.size() - 1);
	}
	
	public Boolean idCheck(int id) {
		for(Book book : list) {
			if(list.get(0).getBookId() == id) {
				return indexOf(id) != -1;
		}
	}
		return false;
}
	
	private int indexOf(int id) {
		int index = -1;
		for(int i = 0; i < list.size(); i++) {
			if(list.get(i).getBookId() == id) {
				return i;
			}
			index = i;
			break;
		}
		return index;
	}
	
	private boolean vaildateBook(BookDto fpd) {
		return true;
	}
	
	
	public void updateBook(int id, BookDto book) {
		int index = indexOf(id);
		Boolean result = vaildateBook(book);
		if(result) {
			list.set(index, new Book(id, book.getTitle(), book.getAuthor(), book.getPublisher()));
		}
	}
	
	public String deleteBook(int id) {
		int index = indexOf(id);
		if(index != -1) {
			return list.remove(index).getBookTitle();
		}
		return null;
	}
	
	public void saveFile() {
		BookDao bd = new BookDao();
		bd.outputBook(list);
		System.out.println("데이터를 book.txt에 저장했습니다.");
	}
	
}
