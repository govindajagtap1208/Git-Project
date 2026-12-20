package com.example.demo.Service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Book;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.BookRepository;
import com.example.demo.Service.Bookservice;

@Service
public class Bookserviceimpl implements Bookservice {
	
	@Autowired
	private BookRepository bookrepo;

	@Override
	public Book add(Book book) {
		
		return bookrepo.save(book);
	}

	@Override
	public List<Book> getall() {
		
		return bookrepo.findAll();
	}

	@Override
	public Book get(int id) {
		
		return bookrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Book details not find "+id));
	}

	@Override
	public Book updatebook(int id, Book book) {
		Book existingbook=bookrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Book details not find "+id));
		existingbook.setName(book.getAuthor());
		return bookrepo.save(existingbook);
	}

}
