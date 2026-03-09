package com.yandrocode.sisbook.annotations;

import com.yandrocode.sisbook.exceptios.ErrorDetails;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@ApiResponse(
        responseCode = "422",
        description = "El recurso no se encuentra disponible por el momento",
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetails.class))
)
public @interface ApiUnavailableResponse {
}
