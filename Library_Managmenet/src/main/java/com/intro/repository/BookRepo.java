package com.intro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.intro.Entity.Book;

public interface BookRepo extends JpaRepository<Book, Long> {
	
	

}
