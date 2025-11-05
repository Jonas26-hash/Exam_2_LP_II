package pe.edu.upeu.chavez.Carreras.dto;

import lombok.*;
import java.time.LocalDate;

@Data @NoArgsConstructor @AllArgsConstructor
public class EstudiantesDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private Long carreraCodigo;
    private String carreraNombre;
}
