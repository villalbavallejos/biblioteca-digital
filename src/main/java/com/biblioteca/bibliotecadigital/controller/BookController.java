package com.biblioteca.bibliotecadigital.controller;

import com.biblioteca.bibliotecadigital.dto.BookDto;
import com.biblioteca.bibliotecadigital.model.Book;
import org.springframework.data.domain.Pageable;
import com.biblioteca.bibliotecadigital.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

 import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "Endpoints para la gestion de libros")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    @Operation(summary = "Obtener todos los libros",
            description = "Retorna una lista paginada y filtrable de todos los libros.")
    @ApiResponse(responseCode = "200", description = "Operacion exitosa")
    public Page<BookDto> getAllBooks(
            @Parameter(description = "Filtro por título de libro")
            @RequestParam(required = false) String title,
            Pageable pageable) {
        if (title != null && !title.isEmpty()) {
            return bookService.searchBooks(title, pageable);
        }
        return bookService.getAllBooks(pageable);
    }

    @PostMapping
    public Book createBook(@RequestBody BookDto bookDto) {
        // En este caso, necesitas convertir el DTO a la entidad antes de guardar
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setIsbn(bookDto.getIsbn());
        return bookService.createBook(book);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> book = bookService.getBookById(id);
        return book.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}