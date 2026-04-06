package com.kh.run;

import com.kh.model.dao.BookDao;
import com.kh.service.LibraryService;
import com.kh.view.LibraryView;

public class Run {

	public static void main(String[] args) {
		new LibraryView().mainMenu();
		
		LibraryService ls = new LibraryService();
		
		BookDao bd = new BookDao();
		bd.outputBook(ls.selectAll());
		
		System.out.println("파일 생성이 완료되었습니다.");
	}

}
