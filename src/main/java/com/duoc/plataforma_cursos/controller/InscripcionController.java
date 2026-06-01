package com.duoc.plataforma_cursos.controller;

import com.duoc.plataforma_cursos.dto.InscripcionRequest;
import com.duoc.plataforma_cursos.dto.InscripcionResponse;
import com.duoc.plataforma_cursos.service.InscripcionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    private final InscripcionService inscripcionService;

    public InscripcionController(InscripcionService inscripcionService) {
        this.inscripcionService = inscripcionService;
    }

    @PostMapping
    public InscripcionResponse inscribir(@Valid @RequestBody InscripcionRequest request) {
        return inscripcionService.inscribirEstudiante(request);
    }
}