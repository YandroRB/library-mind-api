package com.yandrocode.sisbook.service;

import com.yandrocode.sisbook.dto.request.ProfileRequest;
import com.yandrocode.sisbook.dto.response.ProfileResponse;
import com.yandrocode.sisbook.exceptios.ResourceAlreadyExistsException;
import com.yandrocode.sisbook.model.Profile;
import com.yandrocode.sisbook.repository.ProfileRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {
    private final ProfileRepository profileRepository;

    @Transactional
    public ProfileResponse createUser(ProfileRequest profileRequest) {
        if(profileRepository.existsByEmail(profileRequest.email())){
            throw new ResourceAlreadyExistsException("Ya existe un usuario registrado con ese email");
        }
        Profile profile = ProfileRequest.getUser(profileRequest);
        Profile profileSaved = profileRepository.save(profile);
        return ProfileResponse.fromEntity(profileSaved);
    }
}
