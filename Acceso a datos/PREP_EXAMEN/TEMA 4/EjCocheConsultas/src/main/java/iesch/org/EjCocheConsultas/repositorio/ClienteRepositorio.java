package iesch.org.EjCocheConsultas.repositorio;

import iesch.org.EjCocheConsultas.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente,Long> {

    List<Cliente> findDistinctByCochesColorIgnoreCase(String color);

    List<Cliente> findDistinctByCochesPrecioGreaterThan(BigDecimal precio);

    @Query("select c from Cliente c where size(c.coches) >= all (select size(c2.coches) from Cliente c2)")
    List<Cliente> clientesConMasCoches();

    Optional<Cliente> findByCochesMatricula(String matricula);

    Optional<Cliente> findByCochesRevisionesCodigo(String codigo);

}
