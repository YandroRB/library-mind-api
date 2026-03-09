package com.yandrocode.sisbook.service;

import com.yandrocode.sisbook.dto.request.LoanRequest;
import com.yandrocode.sisbook.dto.response.LoanResponse;
import com.yandrocode.sisbook.enums.EstadoPrestamo;
import com.yandrocode.sisbook.exceptios.ResourceAlreadyExistsException;
import com.yandrocode.sisbook.exceptios.ResourceNotFoundException;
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
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookService bookService;
    private final ProfileRepository profileRepository;

    @Transactional
    public LoanResponse prestarLibro(Long bookId,Long profileId) {
        Profile perfil=profileRepository.findProfileById(profileId)
                .orElseThrow(()->new ResourceNotFoundException("Usuario no encontrado"));
        Book libro=bookService.restarEjemplares(bookId);
        Loan prestar=new Loan();
        prestar.setBook(libro);
        prestar.setProfile(perfil);
        prestar.setFechaPrestamo(LocalDate.now());
        Loan saved=loanRepository.save(prestar);
        return LoanResponse.fromEntity(saved);
    }

    @Transactional
    public LoanResponse devolverLibro(Long loanId){
        Loan prestamo=loanRepository.findById(loanId)
                .orElseThrow(()->new ResourceNotFoundException("Préstamo no encontrado"));
        if(prestamo.getEstadoPrestamo()==EstadoPrestamo.DEVUELTO){
            throw new ResourceAlreadyExistsException("El libro ya ha sido devuelto");
        }
        bookService.agregarEjemplares(prestamo.getBook().getId());
        prestamo.setEstadoPrestamo(EstadoPrestamo.DEVUELTO);
        prestamo.setFechaDevolucion(LocalDate.now());
        Loan saved=loanRepository.save(prestamo);
        return LoanResponse.fromEntity(saved);
    }

    public List<LoanResponse> listarPrestamosUsuario(Long profileId,EstadoPrestamo estadoPrestamo){
        List<Loan> prestamosActivos=loanRepository.findLoanByProfileIdAndEstadoPrestamo(profileId,estadoPrestamo);
        return LoanResponse.fromEntity(prestamosActivos);
    }
}
