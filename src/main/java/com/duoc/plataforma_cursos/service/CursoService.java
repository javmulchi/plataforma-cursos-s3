package com.duoc.plataforma_cursos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.plataforma_cursos.model.Curso;
import com.duoc.plataforma_cursos.repository.CursoRepository;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    public Curso agregarCurso(Curso curso) {
        return cursoRepository.save(curso);
    }
}