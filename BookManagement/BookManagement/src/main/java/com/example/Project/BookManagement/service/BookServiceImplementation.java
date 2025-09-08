package com.example.Project.BookManagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Project.BookManagement.model.Book;
import com.example.Project.BookManagement.repository.BookRepository;

@Service
public class BookServiceImplementation implements BookService{
	private final BookRepository bookRepository;
	
	public BookServiceImplementation(BookRepository bookRepository) {
		this.bookRepository=bookRepository;
	}

	@Override
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		return  bookRepository.findAll();
	}

	@Override
	public Book getBookById(Long id) {
		// TODO Auto-generated method stub
		return bookRepository.findById(id).orElse(null);
	}

	@Override
	public Book saveBook(Book book) {
		// TODO Auto-generated method stub
		return bookRepository.save(book);
	}

	@Override
	public Book updateBook(Long id, Book book) {
		Book existing=bookRepository.findById(id).orElse(null);
		if(existing!=null) {
			existing.setTitle(book.getTitle());
			existing.setAuthor(book.getAuthor());
			existing.setYearPublished(book.getYearPublished());
			return bookRepository.save(existing);
		}
		return null;
	}

	@Override
	public void deleteBook(Long id) {
		// TODO Auto-generated method stub
		bookRepository.deleteById(id);
	}
	

}
