package com.yandrocode.sisbook.exceptios;

import java.time.LocalDateTime;

public record ErrorDetails(
        LocalDateTime timestamp,
        String message,
        Integer status
) {
}
