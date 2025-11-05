package pe.edu.upeu.chavez.Carreras.service;

import pe.edu.upeu.chavez.Carreras.entity.Estudiantes;
import java.util.List;

public interface EstudiantesService {
    List<Estudiantes> listar();
    Estudiantes buscar(Long id);
    Estudiantes guardar(Estudiantes e);
    Estudiantes actualizar(Long id, Estudiantes e);
    void eliminar(Long id);
}
