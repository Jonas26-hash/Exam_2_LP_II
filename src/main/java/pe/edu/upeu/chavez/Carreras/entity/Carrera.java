package pe.edu.upeu.chavez.Carreras.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "CARRERAS")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Carrera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CODIGO")
    private Long codigo;

    @Column(name = "NOMBRE", nullable = false, unique = true, length = 100)
    private String nombre;
}
