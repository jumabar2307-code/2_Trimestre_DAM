package POO.ejercicioEscuela;

import java.util.List;

public class Escuela {

    private String nombre;
    private List<Alumno> matriculados;

    public Escuela(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Alumno> getMatriculados() {
        return matriculados;
    }

    public void setMatriculados(List<Alumno> matriculados) {
        this.matriculados = matriculados;
    }

    @Override
    public String toString() {
        return "Escuela{" +
                "nombre='" + nombre + '\'' +
                ", matriculados=" + matriculados +
                '}';
    }

    public boolean insertarAlumno(Alumno nuevo){
        return this.matriculados.add(nuevo);
    }

    public boolean borrarAlumno(Alumno nuevo){
        return this.matriculados.remove(nuevo);
    }
}
