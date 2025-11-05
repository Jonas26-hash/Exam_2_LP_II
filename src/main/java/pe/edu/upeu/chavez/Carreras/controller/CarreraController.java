package pe.edu.upeu.chavez.Carreras.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.chavez.Carreras.entity.Carrera;
import pe.edu.upeu.chavez.Carreras.service.CarreraService;

import java.util.List;

@RestController
@RequestMapping("/api/carreras")
@RequiredArgsConstructor
public class CarreraController {
    private final CarreraService service;

    @GetMapping
    public List<Carrera> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Carrera buscar(@PathVariable Long id) { return service.buscar(id); }

    @PostMapping
    public Carrera guardar(@RequestBody Carrera c) { return service.guardar(c); }

    @PutMapping("/{id}")
    public Carrera actualizar(@PathVariable Long id, @RequestBody Carrera c) { return service.actualizar(id, c); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}
