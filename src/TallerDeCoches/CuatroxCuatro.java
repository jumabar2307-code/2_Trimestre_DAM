package TallerDeCoches;

public class CuatroxCuatro extends Coche {
    private int ruedasRadio;
    private boolean pickup;

    public CuatroxCuatro(Carroceria carroceria, Motor motor, String nombre, int ruedasRadio, boolean pickup) {
        super(carroceria, motor, nombre);
        this.ruedasRadio = ruedasRadio;
        this.pickup = pickup;
    }

    public int getRuedasRadio() {
        return ruedasRadio;
    }

    public void setRuedasRadio(int ruedasRadio) {
        this.ruedasRadio = ruedasRadio;
    }

    public boolean isPickup() {
        return pickup;
    }

    public void setPickup(boolean pickup) {
        this.pickup = pickup;
    }

    @Override
    public String toString() {
        return "4x4{" +
                "Nombre=" + super.getNombre() + "\n" +
                ", Motor=" + super.getMotor() + "\n" +
                "Carroceria=" + super.getCarroceria() + "\n" +
                ", Matricula=" + super.getMatricula() + "\n" +
                "ruedasRadio=" + ruedasRadio + "\n" +
                ", pickup=" + pickup +
                '}';
    }
}
