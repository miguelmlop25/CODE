package com.example.gestion_vacantes.service;


import com.example.gestion_vacantes.dto.RegistroAspiranteDTO;
import com.example.gestion_vacantes.dto.RegistroEmpleadorDTO;
import com.example.gestion_vacantes.model.Aspirante;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Usuario;

/**
 * Interface del servicio de usuarios.
 */
public interface UsuarioService {

    Aspirante registrarAspirante(RegistroAspiranteDTO dto) throws Exception;

    Empleador registrarEmpleador(RegistroEmpleadorDTO dto) throws Exception;

    boolean verificarCorreo(String token);

    Usuario obtenerPorCorreo(String correo);

    void reenviarTokenVerificacion(String correo) throws Exception;
}
