package com.example.Project.BookManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Project.BookManagement.model.Book;
import com.example.Project.BookManagement.service.BookService;

@RestController
@RequestMapping("api/books")
public class BookController {
	
	@Autowired
	private final BookService bookService;
	
	public BookController(BookService bookService) {
		this.bookService=bookService;
	}
	
	@GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }
	
	@GetMapping("/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable Long id){
		Book book=bookService.getBookById(id);
		if(book!=null) {
			return ResponseEntity.ok(book);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/{id}")
	public ResponseEntity<String> addBook(@RequestBody Book book) {
		 bookService.saveBook(book);
		 return ResponseEntity.ok("Book inserted successfully!!");
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateBook(@PathVariable Long id,@RequestBody Book book){
		Book updated=bookService.updateBook(id, book);
		if(updated!=null) {
			return ResponseEntity.ok("Book updated!!");
		}
		else {
			return ResponseEntity.status(404).body("Book not found.");
		}
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteBook(@PathVariable Long id) {
	    Book book = bookService.getBookById(id); // fetch the book first
	    if (book != null) {
	        bookService.deleteBook(id); // delete after fetching
	        return ResponseEntity.ok("Deleted book: " + book.getTitle());
	    } else {
	        return ResponseEntity.status(404).body("Book not found!");
	    }
	}

}
