package pe.edu.upeu.chavez.Carreras.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.edu.upeu.chavez.Carreras.entity.Estudiantes;
import java.util.List;
import java.util.Optional;

public interface EstudiantesRepository extends JpaRepository<Estudiantes, Long> {

    @Query("select e from Estudiantes e join fetch e.carrera")
    List<Estudiantes> findAllWithCarrera();

    @Query("select e from Estudiantes e join fetch e.carrera where e.id = :id")
    Optional<Estudiantes> findByIdWithCarrera(Long id);
}
