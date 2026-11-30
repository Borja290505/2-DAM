package iesch.org.EjCocheConsultas.repositorio;

import iesch.org.EjCocheConsultas.modelo.Coche;
import iesch.org.EjCocheConsultas.modelo.Revision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevisionRepositorio extends JpaRepository<Revision,Long> {
}