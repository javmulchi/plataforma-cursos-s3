package com.duoc.plataforma_cursos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "CURSOS")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del curso es obligatorio")
    private String nombre;

    @NotBlank(message = "El instructor es obligatorio")
    private String instructor;

    @NotBlank(message = "La duración es obligatoria")
    private String duracion;

    @NotNull(message = "El costo es obligatorio")
    private Double costo;

    public Curso() {
    }

    public Curso(Long id, String nombre, String instructor, String duracion, Double costo) {
        this.id = id;
        this.nombre = nombre;
        this.instructor = instructor;
        this.duracion = duracion;
        this.costo = costo;
    }
    
// Getters y Setters

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getInstructor() {
        return instructor;
    }

    public String getDuracion() {
        return duracion;
    }

    public Double getCosto() {
        return costo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }
}