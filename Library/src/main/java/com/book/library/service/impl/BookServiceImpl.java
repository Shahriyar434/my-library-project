package com.book.library.service.impl;

import com.book.library.entity.Book;
import com.book.library.repository.BookRepository;
import com.book.library.service.interfaces.BookService;

import java.util.List;

public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book create(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public List<Book> getAll() {
        return List.of();
    }

    @Override
    public Book getById(Long id) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
