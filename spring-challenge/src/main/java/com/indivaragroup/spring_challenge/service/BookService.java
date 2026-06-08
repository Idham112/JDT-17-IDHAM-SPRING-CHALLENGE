package com.indivaragroup.spring_challenge.service;

import com.indivaragroup.spring_challenge.model.Book;
import com.indivaragroup.spring_challenge.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(String bookName) {
        bookRepository.addBook(new Book(bookName));
    }

    public List<Book> getBooks() {
        return bookRepository.getAllBooks();
    }

    public Book getBook(String bookName) {
        return bookRepository.getBooksByName(bookName).orElse(null);
    }
}
