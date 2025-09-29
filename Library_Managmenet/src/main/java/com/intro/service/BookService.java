package com.intro.service;

import org.springframework.stereotype.Service;

import com.intro.Entity.Book;
import com.intro.repository.BookRepo;

@Service
public class BookService {
	
	private final BookRepo bookrepo;
	
	public BookService(BookRepo bookrepo) {
		this.bookrepo=bookrepo;
	}
	
	public Book saveBook(Book book) {
		return bookrepo.save(book);
	}

}
