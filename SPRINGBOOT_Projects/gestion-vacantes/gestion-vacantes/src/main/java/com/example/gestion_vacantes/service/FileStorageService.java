package com.example.gestion_vacantes.service;


import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

/**
 * Interface del servicio de almacenamiento de archivos.
 */
public interface FileStorageService {

    String guardarArchivo(MultipartFile file, String nombreCustom) throws Exception;

    Resource cargarArchivo(String nombreArchivo);

    void eliminarArchivo(String nombreArchivo);
}