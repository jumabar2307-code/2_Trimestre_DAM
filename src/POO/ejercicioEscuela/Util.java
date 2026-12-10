package POO.ejercicioEscuela;

public class Util {
    public static int maximoAlumnos = 100;

    public static int mediaEdad(int[] edades){
        int suma = 0;
        for (int i = 0; i < edades.length; i++) {
            suma += edades[i];

        }
        return (int)suma/edades.length;
    }
}
