package com.duoc.plataforma_cursos.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.HeadObjectRequest;
import software.amazon.awssdk.services.s3.model.NoSuchKeyException;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class S3Service {

    private final S3Client s3Client;

    @Value("${aws.s3.bucket}")
    private String bucketName;

    public S3Service(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public String subirResumen(String numeroResumen) throws IOException {

        String nombreArchivo = "resumen_" + numeroResumen + ".txt";
        Path rutaArchivo = Paths.get("resumenes-locales", nombreArchivo);

        if (!Files.exists(rutaArchivo)) {
            throw new FileNotFoundException("Primero debes generar el resumen local.");
        }

        String key = numeroResumen + "/" + nombreArchivo;

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .contentType("text/plain")
                .build();

        s3Client.putObject(request, RequestBody.fromFile(rutaArchivo));

        return "Archivo subido correctamente a S3 en la carpeta: " + numeroResumen;
    }

    public String actualizarResumen(String numeroResumen) throws IOException {
        return subirResumen(numeroResumen);
    }

    public byte[] descargarResumen(String numeroResumen) {

        String nombreArchivo = "resumen_" + numeroResumen + ".txt";
        String key = numeroResumen + "/" + nombreArchivo;

        validarExistenciaArchivo(key);

        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .build();

        ResponseBytes<?> objectBytes = s3Client.getObjectAsBytes(request);

        return objectBytes.asByteArray();
    }

    public String eliminarResumen(String numeroResumen) {

        String nombreArchivo = "resumen_" + numeroResumen + ".txt";
        String key = numeroResumen + "/" + nombreArchivo;

        validarExistenciaArchivo(key);

        DeleteObjectRequest request = DeleteObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .build();

        s3Client.deleteObject(request);

        return "Archivo eliminado correctamente desde S3.";
    }

    private void validarExistenciaArchivo(String key) {
        try {
            HeadObjectRequest request = HeadObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();

            s3Client.headObject(request);

        } catch (NoSuchKeyException e) {
            throw new RuntimeException("El archivo no existe en S3.");

        } catch (S3Exception e) {
            if (e.statusCode() == 404) {
                throw new RuntimeException("El archivo no existe en S3.");
            }
            throw e;
        }
    }
}