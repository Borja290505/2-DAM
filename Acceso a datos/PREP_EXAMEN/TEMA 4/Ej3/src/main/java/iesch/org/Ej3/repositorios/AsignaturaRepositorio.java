package iesch.org.Ej3.repositorios;
import iesch.org.Ej3.modelo.Asignatura;
import iesch.org.Ej3.modelo.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsignaturaRepositorio extends JpaRepository<Asignatura,Long> {

}
