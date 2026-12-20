package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Book;


public interface Bookservice {
   Book add(Book book);
   List<Book> getall();
   Book get(int id);
   Book updatebook(int id,Book book);
   
   
}
