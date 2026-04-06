package com.kh.model.dao;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.kh.model.vo.Book;

public class BookDao {
	
	public void outputBook(List<Book> list) {
		try(BufferedWriter wr = new BufferedWriter(new FileWriter("book.txt"))) {
			wr.write("\t\t\t책 목 록");
			wr.newLine();
			wr.newLine();
			wr.newLine();			
			for(Book book : list) {
				wr.write(book.getBookId() + "번 : \t" + book.getBookTitle() + "\t\t\t" + book.getBookAuthor() + "\t\t\t" + book.getPublisher() + "번");
				wr.newLine();
			}
		} catch(IOException e) {
			e.printStackTrace();
		}
	} 

}
