package com.yandrocode.sisbook.service;

import com.yandrocode.sisbook.dto.request.BookRequest;
import com.yandrocode.sisbook.dto.response.BookResponse;
import com.yandrocode.sisbook.model.Book;
import com.yandrocode.sisbook.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public BookResponse saveBook(BookRequest bookRequest) {
        if(bookRepository.existsByIsbn(bookRequest.isbn())){
            throw new RuntimeException("El libro ya se encuentra registrado");
        }
        Book book=BookRequest.getBook(bookRequest);
        Book savedBook=bookRepository.save(book);
        return BookResponse.fromEntity(savedBook);
    }

    public List<BookResponse> findAllBooks() {
        List<Book> books=bookRepository.findAll();
        return BookResponse.fromEntity(books);
    }

}
