package com.indivaragroup.spring_challenge.repository;

import com.indivaragroup.spring_challenge.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {
    private final List<Book> books = new ArrayList<>();

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public Optional<Book> getBooksByName(String name) {
        return books.stream()
                .filter(books -> books.getName() == name)
                .findFirst();
    }
}
