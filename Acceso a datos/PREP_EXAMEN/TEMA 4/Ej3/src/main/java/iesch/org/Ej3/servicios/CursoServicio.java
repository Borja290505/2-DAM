package iesch.org.Ej3.servicios;

import iesch.org.Ej3.modelo.Asignatura;
import iesch.org.Ej3.modelo.Estudiante;
import iesch.org.Ej3.repositorios.AsignaturaRepositorio;
import iesch.org.Ej3.repositorios.EstudianteRepositorio;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CursoServicio {
    @Autowired
    private EstudianteRepositorio estudianteRepositorio;
    @Autowired
    private AsignaturaRepositorio asignaturaRepositorio;


    @Transactional
    public void crearEstudiante(String nombre, String s) {
        Estudiante estudiante = new Estudiante();
        estudiante.setNombre(nombre);
        estudiante.setEmail(s);
        estudianteRepositorio.save(estudiante);
    }

    @Transactional
    public void crearAsignatura(String s) {
        Asignatura asignatura = new Asignatura();
        asignatura.setNombre(s);
        asignaturaRepositorio.save(asignatura);
    }


    public void matricular(Long estudiante, Long asignatura) {
        Estudiante e = buscarEstudiante(estudiante);
        Asignatura a = buscarAsignatura(asignatura);

        if (e.getAsignaturas().contains(a)){
            throw new IllegalArgumentException("Ya esta matriculado");
        }else{
            e           
        }
    }

    private Estudiante buscarEstudiante(Long id){
        return estudianteRepositorio.findById(id).orElseThrow(()->new IllegalArgumentException("No existe ese estudiante"));
    }

    private Asignatura buscarAsignatura(Long id){
        return asignaturaRepositorio.findById(id).orElseThrow(()->new IllegalArgumentException("No existe esa asignatura"));
    }
}
