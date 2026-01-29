package com.example.gestion_vacantes.service.impl;


import com.example.gestion_vacantes.dto.RegistroAspiranteDTO;
import com.example.gestion_vacantes.dto.RegistroEmpleadorDTO;
import com.example.gestion_vacantes.model.Aspirante;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Usuario;
import com.example.gestion_vacantes.model.VerificationToken;
import com.example.gestion_vacantes.model.enums.Role;
import com.example.gestion_vacantes.repository.AspiranteRepository;
import com.example.gestion_vacantes.repository.EmpleadorRepository;
import com.example.gestion_vacantes.repository.UsuarioRepository;
import com.example.gestion_vacantes.repository.VerificationTokenRepository;
import com.example.gestion_vacantes.service.EmailService;
import com.example.gestion_vacantes.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Implementación del servicio de usuarios.
 * Maneja el registro, verificación y autenticación.
 */
@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final AspiranteRepository aspiranteRepository;
    private final EmpleadorRepository empleadorRepository;
    private final VerificationTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Override
    @Transactional
    public Aspirante registrarAspirante(RegistroAspiranteDTO dto) throws Exception {
        // Validar que las contraseñas coincidan
        if (!dto.getContrasena().equals(dto.getConfirmarContrasena())) {
            throw new Exception("Las contraseñas no coinciden");
        }

        // Validar que el correo no exista
        if (usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new Exception("El correo ya está registrado");
        }

        // Crear el aspirante
        Aspirante aspirante = new Aspirante();
        aspirante.setNombre(dto.getNombre());
        aspirante.setCorreo(dto.getCorreo());
        aspirante.setContrasenaHash(passwordEncoder.encode(dto.getContrasena()));
        aspirante.setRol(Role.ASPIRANTE);
        aspirante.setHabilidades(dto.getHabilidades());
        aspirante.setActivo(false);
        aspirante.setVerificado(false);

        // Guardar el aspirante
        aspirante = aspiranteRepository.save(aspirante);

        // Crear token de verificación
        VerificationToken token = new VerificationToken(aspirante);
        tokenRepository.save(token);

        // Enviar correo de verificación
        emailService.enviarCorreoVerificacion(aspirante, token.getToken());

        return aspirante;
    }

    @Override
    @Transactional
    public Empleador registrarEmpleador(RegistroEmpleadorDTO dto) throws Exception {
        // Validar que las contraseñas coincidan
        if (!dto.getContrasena().equals(dto.getConfirmarContrasena())) {
            throw new Exception("Las contraseñas no coinciden");
        }

        // Validar que el correo no exista
        if (usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new Exception("El correo ya está registrado");
        }

        // Crear el empleador
        Empleador empleador = new Empleador();
        empleador.setNombre(dto.getNombre());
        empleador.setCorreo(dto.getCorreo());
        empleador.setContrasenaHash(passwordEncoder.encode(dto.getContrasena()));
        empleador.setRol(Role.EMPLEADOR);
        empleador.setEmpresa(dto.getEmpresa());
        empleador.setActivo(false);
        empleador.setVerificado(false);

        // Guardar el empleador
        empleador = empleadorRepository.save(empleador);

        // Crear token de verificación
        VerificationToken token = new VerificationToken(empleador);
        tokenRepository.save(token);

        // Enviar correo de verificación
        emailService.enviarCorreoVerificacion(empleador, token.getToken());

        return empleador;
    }

    @Override
    @Transactional
    public boolean verificarCorreo(String tokenStr) {
        VerificationToken token = tokenRepository.findByToken(tokenStr)
                .orElse(null);

        if (token == null) {
            return false;
        }

        if (token.isExpirado()) {
            return false;
        }

        Usuario usuario = token.getUsuario();
        usuario.setVerificado(true);
        usuario.setActivo(true);
        usuarioRepository.save(usuario);

        token.setFechaConfirmacion(LocalDateTime.now());
        tokenRepository.save(token);

        return true;
    }

    @Override
    public Usuario obtenerPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo).orElse(null);
    }

    @Override
    @Transactional
    public void reenviarTokenVerificacion(String correo) throws Exception {
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new Exception("Usuario no encontrado"));

        if (usuario.isVerificado()) {
            throw new Exception("El usuario ya está verificado");
        }

        // Eliminar token anterior si existe
        tokenRepository.findByUsuario(usuario).ifPresent(tokenRepository::delete);

        // Crear nuevo token
        VerificationToken nuevoToken = new VerificationToken(usuario);
        tokenRepository.save(nuevoToken);

        // Reenviar correo
        emailService.enviarCorreoVerificacion(usuario, nuevoToken.getToken());
    }
}