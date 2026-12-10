package Atomo;

import java.util.Scanner;

public class Laboratorio {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Atomos atomo1 = new Atomos(" ",10);
        String respuesta = "";

        atomo1.alimentar(1);
        atomo1.acariciar(3);
        atomo1.quemar(5);
        System.out.println("Menu");
        System.out.println("                                 ");
        System.out.println("                                 ");
        System.out.println("                 .               ");
        System.out.println("                                 ");
        System.out.println("                                 ");
        System.out.println("                                 ");
        System.out.println("Ese Puntito que ves ahi es un atomo");
        System.out.print("Como lo vas a llamar? ---> ");
        atomo1.setNombre(entrada.nextLine());
        while (atomo1.getVida()>0){
            System.out.println(atomo1.getNombre() +" tiene "+ atomo1.getVida() +" puntos de masa atomica");
            System.out.println("Genial, que quieres hacer con el?");
            System.out.println("(1) Alimentar.");
            System.out.println("(2) Acariciar.");
            System.out.println("(3) Quemar.");
            System.out.println("(4) Pisotear.");
            System.out.print("----> ");
            respuesta = entrada.nextLine();
            if (respuesta.equals("1")){
                atomo1.alimentar(1);
                System.out.println("Alimentado");
            }
            if (respuesta.equals("2")) {
                atomo1.acariciar(1);
                System.out.println("Acariciado");
            }
            if (respuesta.equals("3")) {
                atomo1.quemar(1);
                System.out.println("Quemado");
            }
            if (respuesta.equals("4")) {
                atomo1.aplastar(1);
                System.out.println("Pisoteado");
            }
        }

        System.out.println("Tu atomo se ha desintegrado");

    }
}
