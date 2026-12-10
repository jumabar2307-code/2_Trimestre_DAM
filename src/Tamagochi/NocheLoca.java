package Tamagochi;

import java.util.Scanner;

public class NocheLoca {

    public static void main(String[] args) {
        Tamagochi tamago = new Tamagochi(10);
        Scanner entrada = new Scanner(System.in);
        int respuesta = 0;
        System.out.println("          .........        ");
        System.out.println("         . 0     0 .       ");
        System.out.println("         .    u    .       ");
        System.out.println("          .........        ");
        System.out.println("Este Bicho te pertenece, se llama Tamago");
        System.out.println("(1) Comer  :)");
        System.out.println("(2) Dormir :)");
        System.out.println("(3) Fumar :(");
        System.out.println("(4) Jugar :(");
        System.out.println("(5) Salir <<");
        System.out.print("Que quieres que haga tu bichillo? -> ");
        respuesta = entrada.nextInt();

        if (respuesta==1 && tamago.getVida()>0){
                tamago.comer(1);
                System.out.println("Tamago ha comido");
        }
        else if (respuesta==2 && tamago.getVida()>0){
                tamago.dormir(1);
                System.out.println("Tamago ha dormido");
        }

        else if (respuesta==3 && tamago.getVida()>0){
                tamago.fumar(1);
                System.out.println("Tamago ha fumado");
        }

        else if (respuesta==4 && tamago.getVida()>0){
                tamago.jugar(1);
                System.out.println("Tamago ha jugado");
        }
        else if (respuesta==5) {
            System.out.println("Hasta pronto! Tamago te echara de menos :(");
        }


    }

}
