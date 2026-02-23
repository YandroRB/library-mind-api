package com.yandrocode.sisbook.dto.response;

import com.yandrocode.sisbook.model.Book;

import java.util.List;

public record BookResponse(
        Long id,
        String titulo,
        String author,
        String isbn,
        Integer cantidadEjemplares
) {
    public static BookResponse fromEntity(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitulo(),
                book.getAuthor(),
                book.getIsbn(),
                book.getCantidadEjemplares()
        );
    }
    public static List<BookResponse> fromEntity(List<Book> books) {
        return books.stream().map(BookResponse::fromEntity).toList();
    }
}
