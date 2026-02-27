package com.yandrocode.sisbook.repository;

import com.yandrocode.sisbook.model.Profile;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<@NonNull Profile,@NonNull Long> {
    Optional<Profile> findByEmail(String email);
    Boolean existsByEmail(String email);
    Optional<Profile> findProfileById(@NonNull Long id);
}
