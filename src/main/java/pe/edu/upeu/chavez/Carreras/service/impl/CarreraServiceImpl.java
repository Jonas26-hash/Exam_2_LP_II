package pe.edu.upeu.chavez.Carreras.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.chavez.Carreras.entity.Carrera;
import pe.edu.upeu.chavez.Carreras.exception.BadRequestException;
import pe.edu.upeu.chavez.Carreras.exception.ResourceNotFoundException;
import pe.edu.upeu.chavez.Carreras.repository.CarreraRepository;
import pe.edu.upeu.chavez.Carreras.service.CarreraService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CarreraServiceImpl implements CarreraService {

    private final CarreraRepository repo;

    @Override
    public List<Carrera> listar() {
        return repo.findAll();
    }

    @Override
    public Carrera buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Carrera no encontrada"));
    }

    @Override
    @Transactional
    public Carrera guardar(Carrera c) {
        if (c == null) throw new BadRequestException("Datos de carrera requeridos");
        if (c.getNombre() == null || c.getNombre().trim().isEmpty()) {
            throw new BadRequestException("El nombre de la carrera es obligatorio");
        }
        c.setCodigo(null);
        c.setNombre(c.getNombre().trim());
        return repo.save(c);
    }

    @Override
    @Transactional
    public Carrera actualizar(Long id, Carrera c) {
        if (c == null) throw new BadRequestException("Datos de carrera requeridos");
        var existente = buscar(id);
        if (c.getNombre() == null || c.getNombre().trim().isEmpty()) {
            throw new BadRequestException("El nombre de la carrera es obligatorio");
        }
        existente.setNombre(c.getNombre().trim());
        return repo.save(existente);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        try {
            repo.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Carrera no encontrada");
        }
    }
}
