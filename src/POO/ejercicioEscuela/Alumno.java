package POO.ejercicioEscuela;

public class Alumno {
    private String nombre;
    private String dni;
    public static int curso;
    private int edad;

    //CONSTRUCTOR
    public Alumno(String nombre, String dni, int curso, int edad) {
        this.nombre = nombre;
        this.dni = dni;
        this.curso = curso;
        this.edad = edad;
    }

    //Agarrar y establacer propiedades
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getCurso() {
        return curso;
    }

    public void setCurso(int curso) {
        this.curso = curso;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", curso=" + curso +
                ", edad=" + edad +
                '}';
    }
}
