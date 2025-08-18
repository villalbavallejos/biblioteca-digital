package com.biblioteca.bibliotecadigital.service;

import com.biblioteca.bibliotecadigital.dto.BookDto;
import com.biblioteca.bibliotecadigital.model.Book;
import com.biblioteca.bibliotecadigital.repository.BookRepository;
 import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Page<BookDto> getAllBooks(Pageable pageable) {
        Page<Book> bookPage = bookRepository.findAll(pageable);
        return bookPage.map(book -> new BookDto(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn()));
    }

    public Page<BookDto> searchBooks(String title, Pageable pageable) {
        Page<Book> bookPage = bookRepository.findByTitleContainingIgnoreCase(title, pageable);
        return bookPage.map(book -> new BookDto(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn()));
    }
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}