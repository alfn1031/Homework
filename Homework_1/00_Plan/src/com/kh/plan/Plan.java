package com.kh.plan;

public class Plan {}

/*
 * 도서관에서 책을 등록하고 조회하고 수정, 삭제하는 프로그램이 어떨까...
 *
 */

/*
 * Class Book
 * - int id
 * - String title
 * - String author
 * - boolean isAvailable
 * + Book(id, title, author)
 * + getId() int 
 * + getTitle() String
 * + getAuthor() String
 * + getPublisher() String
 * + toString() String
 */

/*
 * Class LibraryService
 * - List<Book> bookList
 * + addBook(Book) void
 * + findAllBooks() List
 * + findBookById(int) Book
 * + updateBook(int, String, String) boolean
 * + deleteBook(int) boolean
 */


/*
 * class LibraryController {
 * -LibraryService service
 * -Scanner scanner
 * +start() void
 * -viewMenu() void 
 */

/* class LibraryView 
 * -Scanner scanner
 * + mainMenu() int
 * + inputBookData() Book
 * + inputBookId(String message) int
 * + inputUpdateData() String[]
 * + displayBooks(List~Book~ books) void
 * + displayBook(Book book) void
 * + showMessage(String message) void
 */














