package Avatar;

import javax.sound.midi.Soundbank;

//Relaciones: Herencia-> Extens Clase Clase, Composicion->Clase{ObjetoClase y Agregacion-> Clase Lista-ObjetosCLase.

public class PrincipalPandora {
    public static void main(String[] args) {
        Humano Jake = new Humano("Jake", 34);
        Avatar Ajake = new Avatar("Jake", 25, 3.90,"Omatikaya");

        Ajake.setHumano(Jake);

        System.out.println("Lista de roles");
        System.out.println(Ajake.getRoles());
        Ajake.asignaRol(0);
        System.out.println(Ajake);
    }
}
