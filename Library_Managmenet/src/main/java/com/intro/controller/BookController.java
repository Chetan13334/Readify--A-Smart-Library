package com.intro.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.intro.Entity.Book;
import com.intro.service.BookService;
@RestController
@RequestMapping("/books")
@CrossOrigin(origins = "http://localhost:3000")
public class BookController {
	
	private final BookService bookservice;
	public BookController(BookService bookService) {
		this.bookservice =bookService;
	}
	
	@PostMapping("/savedata")
	public Book CreateBook(@RequestBody Book book) {
		return bookservice.saveBook(book);
	}

}
