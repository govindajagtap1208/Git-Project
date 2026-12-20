package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Book;
import com.example.demo.Service.Bookservice;

@RestController
@RequestMapping("/books")
public class BookController {

	@Autowired
	private Bookservice bookservice;
	
	@PostMapping("/save")
	public ResponseEntity<Book> createbook(@RequestBody Book books){
		return new ResponseEntity<Book>(bookservice.add(books),HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Book> getbook(@PathVariable int id){
		return new ResponseEntity<Book>(bookservice.get(id),HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Book>> getallbook(){
		return new ResponseEntity<>(bookservice.getall(),HttpStatus.OK);
		
	}
}
