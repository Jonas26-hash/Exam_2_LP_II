package pe.edu.upeu.chavez.Carreras.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.chavez.Carreras.entity.Estudiantes;
import pe.edu.upeu.chavez.Carreras.service.EstudiantesService;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@RequiredArgsConstructor
public class EstudiantesController {
    private final EstudiantesService service;

    @GetMapping
    public List<Estudiantes> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Estudiantes buscar(@PathVariable Long id) { return service.buscar(id); }

    @PostMapping
    public Estudiantes guardar(@RequestBody Estudiantes e) { return service.guardar(e); }

    @PutMapping("/{id}")
    public Estudiantes actualizar(@PathVariable Long id, @RequestBody Estudiantes e) { return service.actualizar(id, e); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}
