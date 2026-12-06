package com.example.demo.controller;


import com.example.demo.dto.BookResponse;
import com.example.demo.dto.CreateBookRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final List<BookResponse> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @GetMapping
    public List<BookResponse> getAllBooks() {
        return books;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse createBook(@Valid @RequestBody CreateBookRequest request) {
        BookResponse newBook = new BookResponse(
                idGenerator.getAndIncrement(),
                request.title(),
                request.author(),
                request.publishedYear(),
                request.isbn()
        );
        books.add(newBook);
        return newBook;
    }
}
