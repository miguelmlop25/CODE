package com.example.gestion_vacantes.security;

import com.example.gestion_vacantes.model.Usuario;
import com.example.gestion_vacantes.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

/**
 * Servicio personalizado para cargar usuarios en Spring Security.
 * Implementa la autenticación basada en correo electrónico.
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + correo));

        // Verificar que el usuario esté verificado
        if (!usuario.isVerificado()) {
            throw new UsernameNotFoundException("Cuenta no verificada. Por favor revisa tu correo.");
        }

        if (!usuario.isActivo()) {
            throw new UsernameNotFoundException("Cuenta inactiva");
        }

        return new User(
                usuario.getCorreo(),
                usuario.getContrasenaHash(),
                usuario.isActivo(),
                true,
                true,
                true,
                getAuthorities(usuario)
        );
    }

    private Collection<? extends GrantedAuthority> getAuthorities(Usuario usuario) {
        return Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_" + usuario.getRol().name())
        );
    }
}