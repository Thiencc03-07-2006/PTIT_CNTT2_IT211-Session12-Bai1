package com.session12_bai1.service;

import com.session12_bai1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public BookService() {
        books.add(new Book(idCounter.getAndIncrement(), "Lap trinh Java Co Ban", "Nguyen Van A", 150000.0));
        books.add(new Book(idCounter.getAndIncrement(), "Spring Boot thuc chien", "Tran Thi B", 250000.0));
        books.add(new Book(idCounter.getAndIncrement(), "Clean Code", "Robert C. Martin", 320000.0));
    }

    public List<Book> findAll() {
        return books;
    }

    public Optional<Book> findById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book save(Book book) {
        book.setId(idCounter.getAndIncrement());
        books.add(book);
        return book;
    }

    public Optional<Book> update(Long id, Book newBook) {
        return findById(id).map(existing -> {
            existing.setTitle(newBook.getTitle());
            existing.setAuthor(newBook.getAuthor());
            existing.setPrice(newBook.getPrice());
            return existing;
        });
    }

    public boolean delete(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}
