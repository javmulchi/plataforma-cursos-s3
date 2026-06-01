package com.duoc.plataforma_cursos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.plataforma_cursos.model.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
}