package com.duoc.plataforma_cursos.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "INSCRIPCIONES")
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaInscripcion;

    private Double totalPagar;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    @ManyToMany
    @JoinTable(
            name = "INSCRIPCION_CURSOS",
            joinColumns = @JoinColumn(name = "inscripcion_id"),
            inverseJoinColumns = @JoinColumn(name = "curso_id")
    )
    private List<Curso> cursos;

    public Inscripcion() {
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }

    public Double getTotalPagar() {
        return totalPagar;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFechaInscripcion(LocalDateTime fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public void setTotalPagar(Double totalPagar) {
        this.totalPagar = totalPagar;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }
}