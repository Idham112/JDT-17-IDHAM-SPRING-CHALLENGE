package com.indivaragroup.spring_challenge.runner;

import com.indivaragroup.spring_challenge.service.BookService;
import org.springframework.stereotype.Component;

@Component
public class BookRunner {
    private final BookService bookService;

    public BookRunner(BookService bookService) {
        this.bookService = bookService;
    }

    public void run(){
        bookService.addBook("Clean Code");
        bookService.addBook("Spring in Action");
        bookService.addBook("Effective Java");

        for(int i = 0; i < bookService.getBooks().size(); i++){
            System.out.println((i + 1) + ". " + bookService.getBooks().get(i).getName());
        }
        var bookByName = bookService.getBook("Spring in Action");
        System.out.println(bookByName.getName());
    }
}
