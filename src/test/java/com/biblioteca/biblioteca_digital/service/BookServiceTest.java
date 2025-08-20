package com.biblioteca.biblioteca_digital.service;
import com.biblioteca.bibliotecadigital.model.Book;
import com.biblioteca.bibliotecadigital.repository.BookRepository;
import com.biblioteca.bibliotecadigital.service.BookService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void shouldReturnBookWhenFoundById() {
        // Given
        Book book = new Book();
        book.setId(1L);
        book.setTitle("El Señor de los Anillos");

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        // When
        Optional<Book> foundBook = bookService.getBookById(1L);

        // Then
        assertThat(foundBook).isPresent();
        assertThat(foundBook.get().getTitle()).isEqualTo("El Señor de los Anillos");
    }
}