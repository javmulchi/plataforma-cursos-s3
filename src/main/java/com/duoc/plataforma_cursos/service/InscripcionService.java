package com.duoc.plataforma_cursos.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.plataforma_cursos.dto.InscripcionRequest;
import com.duoc.plataforma_cursos.dto.InscripcionResponse;
import com.duoc.plataforma_cursos.model.Curso;
import com.duoc.plataforma_cursos.model.Estudiante;
import com.duoc.plataforma_cursos.model.Inscripcion;
import com.duoc.plataforma_cursos.repository.CursoRepository;
import com.duoc.plataforma_cursos.repository.InscripcionRepository;

@Service
public class InscripcionService {

    private final CursoRepository cursoRepository;
    private final InscripcionRepository inscripcionRepository;

    public InscripcionService(CursoRepository cursoRepository,
                              InscripcionRepository inscripcionRepository) {
        this.cursoRepository = cursoRepository;
        this.inscripcionRepository = inscripcionRepository;
    }

    public InscripcionResponse inscribirEstudiante(InscripcionRequest request) {

        List<Curso> cursos = cursoRepository.findAllById(request.getCursosIds());

        if (cursos.isEmpty()) {
            throw new RuntimeException("No se encontraron cursos válidos para la inscripción");
        }

        Double total = cursos.stream()
                .mapToDouble(Curso::getCosto)
                .sum();

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre(request.getNombreEstudiante());
        estudiante.setCorreo(request.getCorreoEstudiante());

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setEstudiante(estudiante);
        inscripcion.setCursos(cursos);
        inscripcion.setFechaInscripcion(LocalDateTime.now());
        inscripcion.setTotalPagar(total);

        Inscripcion guardada = inscripcionRepository.save(inscripcion);

        List<String> nombresCursos = cursos.stream()
                .map(curso -> curso.getNombre() + " - $" + curso.getCosto())
                .toList();

        return new InscripcionResponse(
                guardada.getId(),
                estudiante.getNombre(),
                estudiante.getCorreo(),
                nombresCursos,
                total,
                "Inscripción realizada correctamente"
        );
    }
}