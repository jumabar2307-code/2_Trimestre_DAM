package Tamagochi;

public class Tamagochi {
    private int vida;

    public Tamagochi(int vida) {
        this.vida = vida;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public  void comer(int n){
        if (vida>0){
            this.vida = vida+(n*2);
        } else {
            System.out.println("Tamago no come, porque esta muerto");
        }
    }
    public  void dormir(int n){
        if (vida>0){
            this.vida = vida+(n*1);
        } else {
            System.out.println("Tamago dormira para siempre, porque esta muerto");
        }
    }
    public  void jugar(int n){
        if (vida>0){
            this.vida = vida-(n*1);
        } else {
            System.out.println("Tamago no juega, porque esta muerto");
        }
    }
    public  void fumar(int n){
        if (vida>0){
            this.vida = vida-(n*5);
        } else {
            System.out.println("Tamago no fuma, porque esta muerto");
        }
    }

    @Override
    public String toString() {
        return "Tamagochi{" +
                "vida=" + vida +
                '}';
    }
}
