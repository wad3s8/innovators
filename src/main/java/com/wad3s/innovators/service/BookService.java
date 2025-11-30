package com.wad3s.innovators.service;

import com.wad3s.innovators.entity.Book;
import com.wad3s.innovators.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Book findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Book create(Book book) {
        return repository.save(book);
    }

    public Book update(Long id, Book bookData) {
        return repository.findById(id)
                .map(book -> {
                    book.setTitle(bookData.getTitle());
                    book.setAuthor(bookData.getAuthor());
                    return repository.save(book);
                })
                .orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
