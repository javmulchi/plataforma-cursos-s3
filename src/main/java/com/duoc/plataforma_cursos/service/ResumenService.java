package com.duoc.plataforma_cursos.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class ResumenService {

    public String generarArchivoResumen(String numeroResumen) throws IOException {

        String carpeta = "resumenes-locales";
        Files.createDirectories(Paths.get(carpeta));

        String nombreArchivo = "resumen_" + numeroResumen + ".txt";
        Path rutaArchivo = Paths.get(carpeta, nombreArchivo);

        String contenido = """
                RESUMEN DE INSCRIPCIÓN

                Número de resumen: %s

                Plataforma educativa virtual
                Estado de inscripción: Generada correctamente

                Detalle:
                - Modalidad: Virtual
                - Tipo de documento: Resumen de inscripción
                - Archivo generado localmente para ser almacenado en AWS S3

                Este archivo corresponde al resumen físico de inscripción solicitado.
                """.formatted(numeroResumen);

        Files.writeString(rutaArchivo, contenido);

        return rutaArchivo.toAbsolutePath().toString();
    }
}