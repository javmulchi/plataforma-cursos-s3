package com.duoc.plataforma_cursos.controller;

import com.duoc.plataforma_cursos.service.ResumenService;
import com.duoc.plataforma_cursos.service.S3Service;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/resumenes")
public class ResumenController {

    private final ResumenService resumenService;
    private final S3Service s3Service;

    public ResumenController(ResumenService resumenService, S3Service s3Service) {
        this.resumenService = resumenService;
        this.s3Service = s3Service;
    }

    @PostMapping("/{numeroResumen}/generar")
    public ResponseEntity<String> generarResumen(@PathVariable String numeroResumen) throws IOException {
        String ruta = resumenService.generarArchivoResumen(numeroResumen);

        return ResponseEntity.ok("Resumen generado correctamente en: " + ruta);
    }

    @PostMapping("/{numeroResumen}/subir")
    public ResponseEntity<String> subirResumen(@PathVariable String numeroResumen) throws IOException {
        String respuesta = s3Service.subirResumen(numeroResumen);

        return ResponseEntity.ok(respuesta);
    }

    @PutMapping("/{numeroResumen}/actualizar")
    public ResponseEntity<String> actualizarResumen(@PathVariable String numeroResumen) throws IOException {
        String respuesta = s3Service.actualizarResumen(numeroResumen);

        return ResponseEntity.ok("Resumen actualizado/reemplazado correctamente. " + respuesta);
    }

    @GetMapping("/{numeroResumen}/descargar")
    public ResponseEntity<byte[]> descargarResumen(@PathVariable String numeroResumen) {

        byte[] archivo = s3Service.descargarResumen(numeroResumen);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=resumen_" + numeroResumen + ".txt")
                .contentType(MediaType.TEXT_PLAIN)
                .body(archivo);
    }

    @DeleteMapping("/{numeroResumen}/eliminar")
    public ResponseEntity<String> eliminarResumen(@PathVariable String numeroResumen) {
        String respuesta = s3Service.eliminarResumen(numeroResumen);

        return ResponseEntity.ok(respuesta);
    }
}