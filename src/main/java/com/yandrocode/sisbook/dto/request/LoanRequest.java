package com.yandrocode.sisbook.dto.request;

public record LoanRequest(
        Long idBook,
        Long idProfile
) {
}
