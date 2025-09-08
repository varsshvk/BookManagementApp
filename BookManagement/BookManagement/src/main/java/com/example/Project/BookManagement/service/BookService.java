package com.example.Project.BookManagement.service;

import java.util.List;

import com.example.Project.BookManagement.model.Book;

public interface BookService {
	//get all books
    List<Book> getAllBooks();
    //get book by id
    Book getBookById(Long id);
    // post new book
    Book saveBook(Book book);
    // update book details
    Book updateBook(Long id, Book book);
    // delete book
	void deleteBook(Long id);
}

