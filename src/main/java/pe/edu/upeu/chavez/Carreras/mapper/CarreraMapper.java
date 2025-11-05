package pe.edu.upeu.chavez.Carreras.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.chavez.Carreras.dto.CarreraDTO;
import pe.edu.upeu.chavez.Carreras.entity.Carrera;

@Component
public class CarreraMapper {
    public CarreraDTO toDTO(Carrera c) {
        return new CarreraDTO(c.getCodigo(), c.getNombre());
    }
}
