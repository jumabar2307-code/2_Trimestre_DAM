package TallerDeCoches;

public class Coche {

    private String nombre;
    private Motor motor;
    private Carroceria carroceria;
    private int matricula;

    public Coche(Carroceria carroceria, Motor motor, String nombre) {
        this.carroceria = carroceria;
        this.motor = motor;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public Carroceria getCarroceria() {
        return carroceria;
    }

    public void setCarroceria(Carroceria carroceria) {
        this.carroceria = carroceria;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    @Override
    public String toString() {
        return "Coche{" +
                "nombre='" + nombre + '\'' +
                ", motor=" + motor +
                ", carroceria=" + carroceria +
                ", matricula=" + matricula +
                '}';
    }
}




//                                .
//                               . .
//                              .   .
//                             .     .
//                            .       .
//                           ...........