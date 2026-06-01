package com.duoc.plataforma_cursos.dto;

import java.util.List;

public class InscripcionResponse {

    private final Long idInscripcion;
    private final String estudiante;
    private final String correo;
    private final List<String> cursosSeleccionados;
    private final Double totalPagar;
    private final String mensaje;

    public InscripcionResponse(Long idInscripcion, String estudiante, String correo,
                               List<String> cursosSeleccionados, Double totalPagar, String mensaje) {
        this.idInscripcion = idInscripcion;
        this.estudiante = estudiante;
        this.correo = correo;
        this.cursosSeleccionados = cursosSeleccionados;
        this.totalPagar = totalPagar;
        this.mensaje = mensaje;
    }

    public Long getIdInscripcion() {
        return idInscripcion;
    }

    public String getEstudiante() {
        return estudiante;
    }

    public String getCorreo() {
        return correo;
    }

    public List<String> getCursosSeleccionados() {
        return cursosSeleccionados;
    }

    public Double getTotalPagar() {
        return totalPagar;
    }

    public String getMensaje() {
        return mensaje;
    }
}