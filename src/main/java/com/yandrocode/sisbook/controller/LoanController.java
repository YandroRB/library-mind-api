package com.yandrocode.sisbook.controller;


import com.yandrocode.sisbook.dto.response.LoanResponse;
import com.yandrocode.sisbook.enums.EstadoPrestamo;
import com.yandrocode.sisbook.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loan")
@RequiredArgsConstructor
public class LoanController {
    private final LoanService loanService;

    @PostMapping("/{bookId}/{profileId}")
    public ResponseEntity<LoanResponse> prestarLibro
            (@PathVariable Long bookId,@PathVariable Long profileId) {
        LoanResponse response=loanService.prestarLibro(bookId,profileId);
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{loanId}")
    public ResponseEntity<LoanResponse> devolverLibro(@PathVariable Long loanId) {
        LoanResponse response=loanService.devolverLibro(loanId);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{profileId}")
    public List<LoanResponse> listarPrestamos(
            @PathVariable Long profileId,
            @RequestParam EstadoPrestamo estadoPrestamo) {
        return loanService.listarPrestamosUsuario(profileId, estadoPrestamo);
    }
}
