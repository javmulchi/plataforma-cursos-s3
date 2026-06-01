package com.duoc.plataforma_cursos.repository;

import com.duoc.plataforma_cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
