package pe.edu.upeu.chavez.Carreras.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.chavez.Carreras.dto.EstudiantesDTO;
import pe.edu.upeu.chavez.Carreras.entity.Estudiantes;

@Component
public class EstudiantesMapper {
    public EstudiantesDTO toDTO(Estudiantes e) {
        return new EstudiantesDTO(
                e.getId(),
                e.getNombre(),
                e.getApellido(),
                e.getFechaNacimiento(),
                e.getCarrera().getCodigo(),
                e.getCarrera().getNombre()
        );
    }
}
