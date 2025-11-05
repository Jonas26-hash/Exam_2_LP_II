package pe.edu.upeu.chavez.Carreras.service;

import pe.edu.upeu.chavez.Carreras.entity.Carrera;
import java.util.List;

public interface CarreraService {
    List<Carrera> listar();
    Carrera buscar(Long id);
    Carrera guardar(Carrera c);
    Carrera actualizar(Long id, Carrera c);
    void eliminar(Long id);
}
