package com.yandrocode.sisbook.dto.request;

import com.yandrocode.sisbook.model.Profile;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProfileRequest(
        @NotBlank(message = "El nombre es requerido")
        @Size(min = 2,max = 50,message = "El nombre debe tener entre 2 y 50 caracteres")
        String nombre,
        @NotBlank
        @Email(message = "El formato del correo es incorrecto")
        String email
) {
    public static Profile getUser(ProfileRequest profileRequest) {
        return Profile.builder()
                .nombre(profileRequest.nombre)
                .email(profileRequest.email)
                .build();
    }
}
