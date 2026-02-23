package com.yandrocode.sisbook.repository;

import com.yandrocode.sisbook.model.Book;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface BookRepository  extends JpaRepository<@NonNull Book,@NonNull Long> {
    Boolean existsByIsbn(@NonNull String isbn);

}
