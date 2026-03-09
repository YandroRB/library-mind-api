package com.yandrocode.sisbook.controller;

import com.yandrocode.sisbook.annotations.ApiAlreadyExistsResponse;
import com.yandrocode.sisbook.annotations.ApiOkResponse;
import com.yandrocode.sisbook.dto.request.ProfileRequest;
import com.yandrocode.sisbook.dto.response.ProfileResponse;
import com.yandrocode.sisbook.service.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@ApiOkResponse(responseType =  ProfileResponse.class)
public class ProfileController {
    private final ProfileService profileService;

    @Operation(summary = "Crea un usuario para poder prestar un libro")
    @ApiAlreadyExistsResponse
    @PostMapping
    public ResponseEntity<ProfileResponse> createUser(@Valid @RequestBody ProfileRequest profileRequest){
        ProfileResponse response = profileService.createUser(profileRequest);
        return ResponseEntity.ok(response);
    }

}
