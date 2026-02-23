package com.yandrocode.sisbook.dto.request;

import com.yandrocode.sisbook.model.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record BookRequest(
        @NotBlank(message = "El titulo del libro es requerido")
        @Size(max = 50,message = "El nombre titulo del libro debe tener maximo 50 caracteres")
        String titulo,
        @NotBlank(message = "El nombre del autor es requerido")
        @Size(max = 150,message = "La cadena de nombres de autores debe tener maximo 150 caracteres")
        String author,
        @NotBlank(message = "El isbn es requerido")
        @Size(min = 10,max = 14,message = "El isbn debe tener entre 10 y 13 caracteres")
        String isbn,
        @NotNull(message = "Debe especificar la cantidad de ejemplares disponibles")
        Integer cantidadEjemplares
) {
    public static Book getBook(BookRequest bookRequest) {
        return Book.builder()
                .titulo(bookRequest.titulo)
                .author(bookRequest.author)
                .isbn(bookRequest.isbn)
                .cantidadEjemplares(bookRequest.cantidadEjemplares)
                .build();
    }
}
