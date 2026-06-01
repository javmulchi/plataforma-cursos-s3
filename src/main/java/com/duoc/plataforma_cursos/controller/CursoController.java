package com.duoc.plataforma_cursos.controller;

import com.duoc.plataforma_cursos.model.Curso;
import com.duoc.plataforma_cursos.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<Curso> listarCursos() {
        return cursoService.listarCursos();
    }

    @PostMapping
    public Curso agregarCurso(@Valid @RequestBody Curso curso) {
        return cursoService.agregarCurso(curso);
    }
}