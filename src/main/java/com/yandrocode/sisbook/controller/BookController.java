package com.yandrocode.sisbook.controller;

import com.yandrocode.sisbook.dto.request.BookRequest;
import com.yandrocode.sisbook.dto.response.BookResponse;
import com.yandrocode.sisbook.service.BookService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResponseEntity<@NonNull BookResponse> saveBook(@RequestBody @Valid BookRequest bookRequest){
        BookResponse response=bookService.saveBook(bookRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> findAllBooks(){
        List<BookResponse> response=bookService.findAllBooks();
        return ResponseEntity.ok(response);
    }
}
