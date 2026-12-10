package Atomo;

public class Atomos {
    private String nombre;
    private int vida;

    public Atomos(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void alimentar(int particulas){
        this.vida = vida+(particulas*2);
    }

    public void quemar(int calor){
        this.vida = vida-(calor);
    }

    public void acariciar(int caricias){
        this.vida = vida+(caricias*1);
    }

    public void aplastar(int pisotones){
        this.vida = vida-(pisotones*5);
    }

    @Override
    public String toString() {
        return "Atomos{" +
                "nombre='" + nombre + '\'' +
                ", vida=" + vida +
                '}';
    }
}
