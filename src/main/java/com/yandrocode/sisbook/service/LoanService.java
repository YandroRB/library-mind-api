package com.yandrocode.sisbook.service;

import com.yandrocode.sisbook.dto.request.LoanRequest;
import com.yandrocode.sisbook.dto.response.LoanResponse;
import com.yandrocode.sisbook.model.Book;
import com.yandrocode.sisbook.model.Loan;
import com.yandrocode.sisbook.model.Profile;
import com.yandrocode.sisbook.repository.BookRepository;
import com.yandrocode.sisbook.repository.LoanRepository;
import com.yandrocode.sisbook.repository.ProfileRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookService bookService;
    private final ProfileRepository profileRepository;

    @Transactional
    public LoanResponse prestarLibro(Long bookId,Long profileId) {
        Profile perfil=profileRepository.findProfileById(profileId)
                .orElseThrow(()->new RuntimeException("Usuario no encontrado"));
        Book libro=bookService.restarEjemplares(bookId);
        Loan prestar=new Loan();
        prestar.setBook(libro);
        prestar.setProfile(perfil);
        prestar.setFechaPrestamo(LocalDate.now());
        Loan saved=loanRepository.save(prestar);
        return LoanResponse.fromEntity(saved);
    }
}
