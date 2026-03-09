package com.yandrocode.sisbook.controller;


import com.yandrocode.sisbook.annotations.ApiAlreadyExistsResponse;
import com.yandrocode.sisbook.annotations.ApiNotFoundResponse;
import com.yandrocode.sisbook.annotations.ApiOkResponse;
import com.yandrocode.sisbook.annotations.ApiUnavailableResponse;
import com.yandrocode.sisbook.dto.response.LoanResponse;
import com.yandrocode.sisbook.enums.EstadoPrestamo;
import com.yandrocode.sisbook.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@ApiOkResponse(responseType = LoanResponse.class)
@RequiredArgsConstructor
public class LoanController {
    private final LoanService loanService;

    @Operation(summary = "Prestar un libro a un usuario a traves del ID del libro y el ID del Usuario")
    @ApiNotFoundResponse
    @ApiUnavailableResponse
    @PostMapping("/{bookId}/{profileId}")
    public ResponseEntity<LoanResponse> prestarLibro
            (@PathVariable Long bookId,@PathVariable Long profileId) {
        LoanResponse response=loanService.prestarLibro(bookId,profileId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Devuelve un libro a traves del ID del préstamo")
    @ApiNotFoundResponse
    @ApiAlreadyExistsResponse
    @PutMapping("/{loanId}/return")
    public ResponseEntity<LoanResponse> devolverLibro(@PathVariable Long loanId) {
        LoanResponse response=loanService.devolverLibro(loanId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Lista los prestamos a traves del ID de un usuario y el estado del préstamo")
    @ApiNotFoundResponse
    @GetMapping("/user/{profileId}")
    public List<LoanResponse> listarPrestamos(
            @PathVariable Long profileId,
            @RequestParam EstadoPrestamo estadoPrestamo) {
        return loanService.listarPrestamosUsuario(profileId, estadoPrestamo);
    }
}
