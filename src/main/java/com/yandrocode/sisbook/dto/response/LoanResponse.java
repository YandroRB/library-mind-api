package com.yandrocode.sisbook.dto.response;

import com.yandrocode.sisbook.enums.EstadoPrestamo;
import com.yandrocode.sisbook.model.Loan;

import java.time.LocalDate;

public record LoanResponse(
        Long id,
        BookResponse book,
        ProfileResponse profile,
        LocalDate fecha_prestamo,
        LocalDate fecha_devolucion,
        EstadoPrestamo estadoPrestamo
) {
    public static LoanResponse fromEntity(Loan loan) {
        return new LoanResponse(
                loan.getId(),
                BookResponse.fromEntity(loan.getBook()),
                ProfileResponse.fromEntity(loan.getProfile()),
                loan.getFechaPrestamo(),
                loan.getFechaDevolucion(),
                loan.getEstadoPrestamo()
        );
    }
}
