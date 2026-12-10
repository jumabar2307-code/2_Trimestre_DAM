package POO.ejercicioEscuela;

import java.util.Scanner;

public class UnidadDeControl {
    public static void main(String[] args) {
        Alumno alumnoA = new Alumno("Eusebio","2345682B",1,67);
        alumnoA.setEdad(87);
        alumnoA.curso = 2;
        System.out.println(alumnoA);
        Util.maximoAlumnos = 50;
    }

    public static void crearAlumno(){
        Alumno nuevoAlumno = new Alumno("","",0,0);
        Scanner entrada = new Scanner(System.in);
        String respuesta = "";
        System.out.print("Introduce un nombre -> ");
    }
}
