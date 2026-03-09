package com.yandrocode.sisbook.service;

import com.yandrocode.sisbook.dto.request.BookRequest;
import com.yandrocode.sisbook.dto.response.BookResponse;
import com.yandrocode.sisbook.exceptios.ResourceAlreadyExistsException;
import com.yandrocode.sisbook.exceptios.ResourceNotFoundException;
import com.yandrocode.sisbook.exceptios.ResourceUnavailableException;
import com.yandrocode.sisbook.model.Book;
import com.yandrocode.sisbook.repository.BookRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public BookResponse saveBook(BookRequest bookRequest) {
        if(bookRepository.existsByIsbn(bookRequest.isbn())){
            throw new ResourceAlreadyExistsException("El libro ya se encuentra registrado");
        }
        Book book=BookRequest.getBook(bookRequest);
        Book savedBook=bookRepository.save(book);
        return BookResponse.fromEntity(savedBook);
    }

    public List<BookResponse> findAllBooks() {
        List<Book> books=bookRepository.findAll();
        return BookResponse.fromEntity(books);
    }

    public Book restarEjemplares(@NonNull Long id){
        Book libro=bookRepository.getBooksById(id)
                .orElseThrow(()->new ResourceNotFoundException("Libro no encontrado"));
        if(libro.getCantidadEjemplares()<1){
            throw new ResourceUnavailableException("No hay existencias disponibles");
        }
        libro.setCantidadEjemplares(libro.getCantidadEjemplares()-1);
        return bookRepository.save(libro);
    }
    public Book agregarEjemplares(Long id){
        Book libro= bookRepository.getBooksById(id)
                .orElseThrow(()->new ResourceNotFoundException("Libro no encontrado"));
        libro.setCantidadEjemplares(libro.getCantidadEjemplares()+1);
        return bookRepository.save(libro);
    }

}
