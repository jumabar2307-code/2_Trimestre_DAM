package Avatar;

import java.util.List;

public class Navi {
    private  String nombre;
    private int edad;
    private double altura;
    private String tribu;
    private String rol;
    private static final List<String> roles = List.of(new String[]{"Guerrero", "Tsahik", "Cazador", "Recolector", "Toruk Makto"});


    //Contructor
    public Navi(String nombre, int edad, double altura, String tribu) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.tribu = tribu;
    }
        //Geters y seters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public String getTribu() {
        return tribu;
    }

    public void setTribu(String tribu) {
        this.tribu = tribu;
    }

    public void getRol(String rol) {
        this.rol = rol;
    }

        //Este motodo recibe desde el main la posicion del rol en la lista que quiere y guarda en rol el String de ese rol.
    public String asignaRol(int pos) {
        return rol = roles.get(pos);
    }


    public List<String> getRoles() {
        return roles;
    }

    @Override
    public String toString() {
        return "Navi{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", altura=" + altura +
                ", tribu='" + tribu + '\'' +
                ", rol='" + rol +
                '}';
    }
}
