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
        return bookPage.map(this::convertToDto);
    }

    public Page<BookDto> searchBooks(String title, Pageable pageable) {
        Page<Book> bookPage = bookRepository.findByTitleContainingIgnoreCase(title, pageable);
        return bookPage.map(this::convertToDto);
    }

    public Optional<BookDto> getBookById(Long id) {
        return bookRepository.findById(id).map(this::convertToDto);
    }

    public BookDto createBook(BookDto bookDto) {
        Book book = convertToEntity(bookDto);
        Book savedBook = bookRepository.save(book);
        return convertToDto(savedBook);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    private BookDto convertToDto(Book book) {
        return new BookDto(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn());
    }

    private Book convertToEntity(BookDto bookDto) {
        Book book = new Book();
        book.setId(bookDto.getId());
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setIsbn(bookDto.getIsbn());
        return book;
    }
}