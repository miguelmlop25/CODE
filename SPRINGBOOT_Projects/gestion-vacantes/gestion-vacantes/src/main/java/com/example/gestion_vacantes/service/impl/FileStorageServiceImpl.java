package com.example.gestion_vacantes.service.impl;


import com.example.gestion_vacantes.service.FileStorageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * Implementación del servicio de almacenamiento de archivos.
 * Guarda archivos en el sistema de archivos local.
 */
@Service
@Slf4j
public class FileStorageServiceImpl implements FileStorageService {

    private final Path fileStorageLocation;

    public FileStorageServiceImpl(@Value("${file.upload-dir}") String uploadDir) {
        this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo crear el directorio de almacenamiento", e);
        }
    }

    @Override
    public String guardarArchivo(MultipartFile file, String nombreCustom) throws Exception {
        if (file.isEmpty()) {
            throw new Exception("El archivo está vacío");
        }

        // Validar tipo de archivo (solo PDF)
        String contentType = file.getContentType();
        if (contentType == null || !contentType.equals("application/pdf")) {
            throw new Exception("Solo se permiten archivos PDF");
        }

        // Limpiar el nombre del archivo
        String nombreOriginal = StringUtils.cleanPath(file.getOriginalFilename());
        String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf("."));

        // Generar nombre único
        String nombreArchivo = nombreCustom + "_" + UUID.randomUUID().toString() + extension;

        try {
            // Copiar archivo al directorio de destino
            Path targetLocation = this.fileStorageLocation.resolve(nombreArchivo);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            log.info("Archivo guardado: {}", nombreArchivo);
            return nombreArchivo;

        } catch (IOException e) {
            log.error("Error al guardar archivo", e);
            throw new Exception("No se pudo guardar el archivo: " + nombreArchivo, e);
        }
    }

    @Override
    public Resource cargarArchivo(String nombreArchivo) {
        try {
            Path filePath = this.fileStorageLocation.resolve(nombreArchivo).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists()) {
                return resource;
            } else {
                throw new RuntimeException("Archivo no encontrado: " + nombreArchivo);
            }
        } catch (Exception e) {
            throw new RuntimeException("Archivo no encontrado: " + nombreArchivo, e);
        }
    }

    @Override
    public void eliminarArchivo(String nombreArchivo) {
        try {
            Path filePath = this.fileStorageLocation.resolve(nombreArchivo).normalize();
            Files.deleteIfExists(filePath);
            log.info("Archivo eliminado: {}", nombreArchivo);
        } catch (IOException e) {
            log.error("Error al eliminar archivo", e);
        }
    }
}