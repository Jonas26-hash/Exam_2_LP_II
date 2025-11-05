package pe.edu.upeu.chavez.Carreras.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.chavez.Carreras.entity.Carrera;
import pe.edu.upeu.chavez.Carreras.entity.Estudiantes;
import pe.edu.upeu.chavez.Carreras.exception.BadRequestException;
import pe.edu.upeu.chavez.Carreras.exception.ResourceNotFoundException;
import pe.edu.upeu.chavez.Carreras.repository.CarreraRepository;
import pe.edu.upeu.chavez.Carreras.repository.EstudiantesRepository;
import pe.edu.upeu.chavez.Carreras.service.EstudiantesService;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EstudiantesServiceImpl implements EstudiantesService {

    private final EstudiantesRepository repo;
    private final CarreraRepository carreraRepo;

    @Override
    public List<Estudiantes> listar() {
        return repo.findAllWithCarrera(); // 👈 ya viene carrera cargada
    }

    @Override
    public Estudiantes buscar(Long id) {
        return repo.findByIdWithCarrera(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado"));
    }

    @Override
    @Transactional
    public Estudiantes guardar(Estudiantes e) {
        validarAlumno(e, true);
        Carrera carrera = carreraRepo.findById(e.getCarrera().getCodigo())
                .orElseThrow(() -> new ResourceNotFoundException("Carrera no encontrada"));
        e.setId(null);
        e.setNombre(e.getNombre().trim());
        e.setApellido(e.getApellido().trim());
        e.setCarrera(carrera);
        return repo.save(e);
    }

    @Override
    @Transactional
    public Estudiantes actualizar(Long id, Estudiantes e) {
        validarAlumno(e, false);
        Estudiantes existente = buscar(id);

        Carrera carrera = existente.getCarrera();
        if (e.getCarrera() == null || e.getCarrera().getCodigo() == null) {
            throw new BadRequestException("Debe especificar la carrera");
        }
        if (carrera == null || !e.getCarrera().getCodigo().equals(carrera.getCodigo())) {
            carrera = carreraRepo.findById(e.getCarrera().getCodigo())
                    .orElseThrow(() -> new ResourceNotFoundException("Carrera no encontrada"));
        }

        existente.setNombre(e.getNombre().trim());
        existente.setApellido(e.getApellido().trim());
        existente.setFechaNacimiento(e.getFechaNacimiento());
        existente.setCarrera(carrera);

        return repo.save(existente);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        try {
            repo.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Estudiante no encontrado");
        }
    }

    private void validarAlumno(Estudiantes e, boolean crear) {
        if (e == null) throw new BadRequestException("Datos de estudiante requeridos");

        if (e.getNombre() == null || e.getNombre().trim().isEmpty()) {
            throw new BadRequestException("El nombre es obligatorio");
        }
        if (e.getApellido() == null || e.getApellido().trim().isEmpty()) {
            throw new BadRequestException("El apellido es obligatorio");
        }
        if (e.getFechaNacimiento() == null) {
            throw new BadRequestException("La fecha de nacimiento es obligatoria");
        }
        if (e.getFechaNacimiento().isAfter(LocalDate.now())) {
            throw new BadRequestException("La fecha de nacimiento no puede ser futura");
        }
        if (e.getCarrera() == null || e.getCarrera().getCodigo() == null) {
            throw new BadRequestException("Debe especificar la carrera");
        }
    }
}
