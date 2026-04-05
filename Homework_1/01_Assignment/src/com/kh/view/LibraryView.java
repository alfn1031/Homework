package com.kh.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.kh.controller.LibraryController;
import com.kh.model.dto.BookDto;
import com.kh.model.vo.Book;

public class LibraryView {
	private Scanner sc = new Scanner(System.in);
	private LibraryController lc = new LibraryController();
	
	
	public void mainMenu() {
		
		while(true) {
		System.out.println("도서관 관리 프로그램입니다");
		System.out.println("===================");
		System.out.println("1. 책 조회하기");
		System.out.println("2. 책 등록하기");
		System.out.println("3. 책 수정하기");
		System.out.println("4. 책 삭제하기");
		System.out.println("0. 프로그램 종료하기");
		System.out.println("===================");
		System.out.print("메뉴를 선택해주세요 > ");
		
		int menu = 0;
		try {
			menu = sc.nextInt();
			sc.nextLine();
		} catch(InputMismatchException e) {
			System.out.println("숫자만 입력해주세요");
			sc.nextLine();
			continue;
		}
		switch(menu) {
		case 1 : selectAll(); break;
		case 2 : addBook(); break;
		case 3 : updateBook(); break;
		case 4 : deleteBook(); break;
		case 0 : System.out.println("프로그램을 종료합니다"); sc.close(); return;
		default : System.out.println("없는 메뉴입니다");
		}
	}
}
	private void selectAll() {
		List<Book> list = lc.selectAll();
		
		for(Book bo : list) {
			System.out.println("책 정보");
			System.out.println("==========================");
			System.out.println("아이디 : " + bo.getBookId());
			System.out.println("책 제목 : " + bo.getBookTitle());
			System.out.println("글쓴이 : " + bo.getBookAuthor());
			System.out.println("출판사 : " + bo.getPublisher());
			System.out.println("==========================");
		}
	}
	
	private void addBook() {
		System.out.print("책 제목을 입력해주세요 > ");
		String title = sc.nextLine();
		System.out.print("글쓴이를 입력해주세요 > ");
		String author = sc.nextLine();
		System.out.print("출판사를 입력해주세요 > ");
		String publisher = sc.nextLine();
		
		Book bo = lc.addBook(new BookDto(title, author, publisher));
		if(bo != null) {
			selectAll();
		} else {
			System.out.println("책 등록에 실패했습니다.");
		}
	}
	
	private void updateBook() {
		selectAll();
		System.out.println("무슨 책의 정보를 수정하시겠습니까?");
		System.out.println("책의 아이디를 입력해주세요");
		try {
			int id = Integer.parseInt(sc.nextLine());
			boolean result = lc.idCheck(id);
			if(!result) {
				System.out.println("존재하지 않는 아이디입니다.");
				return;
			}
			System.out.print("변경할 제목을 입력해주세요 > ");
			String title = sc.nextLine();
			System.out.print("변경할 글쓴이 이름을 입력해주세요 > ");
			String author = sc.nextLine();
			System.out.print("변경할 출판사 이름을 입력해주세요 > ");
			String publisher = sc.nextLine();
			lc.updateBook(id, new BookDto(title, author, publisher));
		} catch(NumberFormatException e) {
			System.out.println("올바른 값을 입력해주세요");
			return;
		}
	}
	
	private void deleteBook() {
		System.out.println("등록된 책 정보를 삭제합니다");
		selectAll();
		System.out.println("무슨 책의 정보를 삭제하시겠습니까?");
		int id = 0;
		try {
			id = sc.nextInt();
			sc.nextLine();
		} catch(InputMismatchException e) {
			System.out.println("아이디는 숫자만 입력가능합니다.");
			sc.nextLine();
			return;
		}
		String result = lc.deleteBook(id);
		if(result != null) {
			System.out.println(result + "책의 정보가 삭제되었습니다.");
		} else {
			System.out.println("입력한 아이디를 찾으 수 없습니다.");
		}
	}
	
	
}
