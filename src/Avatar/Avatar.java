package Avatar;

//Relacion de Herencia
public class Avatar extends Navi {

    //Relacion de Composicion
    private Humano humano;

    public Avatar(String nombre, int edad, double altura, String tribu) {
        super(nombre, edad, altura, tribu);
    }

    public Humano getHumano() {
        return humano;
    }

    public void setHumano(Humano humano) {
        this.humano = humano;
    }

    @Override
    public String toString() {
        return "Avatar{" +
                "humano=" + humano +
                '}';
    }
}
