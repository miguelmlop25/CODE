package com.example.gestion_vacantes.controller;


import com.example.gestion_vacantes.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador para descargar archivos (CVs).
 */
@Controller
@RequestMapping("/api/archivos")
@RequiredArgsConstructor
@Slf4j
public class ArchivoController {

    private final FileStorageService fileStorageService;

    @GetMapping("/descargar/{nombreArchivo:.+}")
    public ResponseEntity<Resource> descargarArchivo(@PathVariable String nombreArchivo) {
        try {
            Resource resource = fileStorageService.cargarArchivo(nombreArchivo);

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);

        } catch (Exception e) {
            log.error("Error al descargar archivo", e);
            return ResponseEntity.notFound().build();
        }
    }
}