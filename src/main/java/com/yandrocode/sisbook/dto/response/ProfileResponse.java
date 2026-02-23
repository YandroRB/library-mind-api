package com.yandrocode.sisbook.dto.response;

import com.yandrocode.sisbook.model.Profile;

public record ProfileResponse(
        Long id,
        String nombre,
        String email
) {
    public static ProfileResponse fromEntity(Profile profile) {
        return new ProfileResponse(
                profile.getId()
                , profile.getNombre()
                , profile.getEmail());
    }
}
