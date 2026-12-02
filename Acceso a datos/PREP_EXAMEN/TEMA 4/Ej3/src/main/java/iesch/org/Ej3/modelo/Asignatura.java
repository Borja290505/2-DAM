package iesch.org.Ej3.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Asignatura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String nombre;

    @ManyToMany(mappedBy = "asignaturas", fetch=FetchType.EAGER)
    private Set<Estudiante> estudiantes = new HashSet<>();

    public Asignatura(String nombre) {
        this.nombre = nombre;
    }

    private void matricular(Estudiante estudiante){
        estudiantes.add(estudiante);
        estudiante.getAsignaturas().add(this);

    }
}
