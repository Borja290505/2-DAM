package iesch.org.EjCocheConsultas.service;

import iesch.org.EjCocheConsultas.modelo.Cliente;
import iesch.org.EjCocheConsultas.modelo.Coche;
import iesch.org.EjCocheConsultas.repositorio.ClienteRepositorio;
import iesch.org.EjCocheConsultas.repositorio.CocheRepositorio;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ConsultasService {
    private ClienteRepositorio clienteRepositorio;
    private CocheRepositorio cocheRepositorio;

    public ConsultasService(ClienteRepositorio clienteRepositorio, CocheRepositorio cocheRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
        this.cocheRepositorio = cocheRepositorio;
    }


    public List<Cliente> clientesPorColor(String color) {
        return clienteRepositorio.findDistinctByCochesColorIgnoreCase(color);
    }

    public List<Cliente> clientesPorPrecioMayorQue(BigDecimal precio) {
        return clienteRepositorio.findDistinctByCochesPrecioGreaterThan(precio);
    }

    public List<Cliente> clientesConMasCoches(){
        return clienteRepositorio.clientesConMasCoches();
    }

    public List<Coche> cochesConMenosRevisiones() {
        return cocheRepositorio.cochesConMenosRevisiones();
    }

    public List<Object[]> revisionesPorCoche() {
        return cocheRepositorio.revisionesPorCoche();
    }

    public Optional<Cliente> clientePorMatricula(String matricula){
        return clienteRepositorio.findByCochesMatricula(matricula);
    }

    public Optional<Cliente> clientePorCodigoRevision(String codigo) {
        return clienteRepositorio.findByCochesRevisionesCodigo(codigo);
    }

    public void resumenPorCodigoRevision(String codigo) {
        Optional<Cliente> opt = clienteRepositorio.findByCochesRevisionesCodigo(codigo);
        if (opt.isEmpty()){
            System.out.println("No existe ese codigo");
        }

        Cliente c = opt.get();
        int totalCoches = c.getCoches().size();

        Double totalGastado = c.getCoches().stream().mapToDouble(Coche::getPrecio).sum();

        System.out.println(c.getNombre() + " (" + c.getNif() + ") -> "
                + totalCoches + " coches, total " + totalGastado + " €");

    }
}
