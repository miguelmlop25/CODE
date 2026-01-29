package com.example.gestion_vacantes.repository;


import com.example.gestion_vacantes.model.Usuario;
import com.example.gestion_vacantes.model.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {

    Optional<VerificationToken> findByToken(String token);

    Optional<VerificationToken> findByUsuario(Usuario usuario);

    void deleteByUsuario(Usuario usuario);
}