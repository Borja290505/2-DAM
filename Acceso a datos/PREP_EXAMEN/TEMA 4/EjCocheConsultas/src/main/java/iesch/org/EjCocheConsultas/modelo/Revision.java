package iesch.org.EjCocheConsultas.modelo;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Revision {

    @Id
    private String codigo;

    private boolean cambio_Aceite, cambio_Filtro;

    @ManyToOne
    @JoinColumn(name = "coche_id")
    private Coche coche;


    private BigDecimal coste;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Coche getCoche() {
        return coche;
    }

    public void setCoche(Coche coche) {
        this.coche = coche;
    }

    public boolean isCambio_Aceite() {
        return cambio_Aceite;
    }

    public void setCambio_Aceite(boolean cambio_Aceite) {
        this.cambio_Aceite = cambio_Aceite;
    }

    public boolean isCambio_Filtro() {
        return cambio_Filtro;
    }

    public void setCambio_Filtro(boolean cambio_Filtro) {
        this.cambio_Filtro = cambio_Filtro;
    }

    public BigDecimal getCoste() {
        return coste;
    }

    public void setCoste(BigDecimal coste) {
        this.coste = coste;
    }
}
