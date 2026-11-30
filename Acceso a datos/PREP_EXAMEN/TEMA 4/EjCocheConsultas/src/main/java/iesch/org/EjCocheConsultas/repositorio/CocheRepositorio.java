package iesch.org.EjCocheConsultas.repositorio;

import iesch.org.EjCocheConsultas.modelo.Cliente;
import iesch.org.EjCocheConsultas.modelo.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CocheRepositorio extends JpaRepository<Coche,Long> {

    @Query("select c from Coche c where size(c.revisiones) >= all (select size(c2.revisiones) from Coche c2)")
    List<Coche> cochesConMenosRevisiones();

    @Query("select c.matricula, count(r) from Coche c left join c.revisiones r group by c.matricula order by c.matricula")
    List<Object[]> revisionesPorCoche();
}
