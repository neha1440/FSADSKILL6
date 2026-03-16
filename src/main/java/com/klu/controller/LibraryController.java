package com.klu.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klu.model.Book;

@RestController
public class LibraryController 
{

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome
    @GetMapping("/welcome")
    public String welcome()
    {
        return "Welcome to Online Library System";
    }

    // 2 Count
    @GetMapping("/count")
    public int count()
    {
        return 100;
    }

    // 3 Price
    @GetMapping("/price")
    public double price()
    {
        return 499.99;
    }

    // 4 Book titles
    @GetMapping("/books")
    public List<String> books()
    {
        List<String> list = new ArrayList<>();

        list.add("Java Programming");
        list.add("Spring Boot Guide");
        list.add("Data Structures");

        return list;
    }

    // 5 Book details using path variable
    @GetMapping("/books/{id}")
    public String bookDetails(@PathVariable int id)
    {
        return "Book Details for ID: " + id;
    }

    // 6 Search book using request parameter
    @GetMapping("/search")
    public String search(@RequestParam String title)
    {
        return "Searching book with title: " + title;
    }

    // 7 Author name
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name)
    {
        return "Books written by author: " + name;
    }

    // 8 Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book)
    {
        bookList.add(book);
        return "Book Added Successfully";
    }

    // 9 View books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks()
    {
        return bookList;
    }
}