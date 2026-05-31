package com.universidad.despliege.controller;

import com.universidad.despliege.model.Curso;
import com.universidad.despliege.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {
    private final CursoService cursoService;

    public CursoController(CursoService c) {
        this.cursoService = c;
    }

    @GetMapping
    public ResponseEntity<List<Curso>> listar() {
        return ResponseEntity.ok(cursoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        try {
            Curso curso = cursoService.buscarPorId(id);
            return ResponseEntity.ok(curso);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Curso> crear(@Valid @RequestBody Curso curso) {
        Curso creado = cursoService.guardar(curso);
        URI location = URI.create("/api/cursos/" + creado.getId());
        return ResponseEntity.created(location).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Curso curso) {
        try {
            curso.setId(id);
            Curso guardado = cursoService.guardar(curso);
            return ResponseEntity.ok(guardado);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @PostMapping("/{cursoId}/inscribir/{estudianteId}")
    public ResponseEntity<?> inscribir(@PathVariable Long cursoId,
                                       @PathVariable Long estudianteId) {
        try {
            cursoService.inscribirEstudiante(cursoId, estudianteId);
            return ResponseEntity.ok(Map.of("message", "Estudiante inscrito"));
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @PostMapping("/{cursoId}/desinscribir/{estudianteId}")
    public ResponseEntity<?> desinscribir(@PathVariable Long cursoId,
                                          @PathVariable Long estudianteId) {
        try {
            cursoService.desinscribirEstudiante(cursoId, estudianteId);
            return ResponseEntity.ok(Map.of("message", "Estudiante desinscrito"));
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}