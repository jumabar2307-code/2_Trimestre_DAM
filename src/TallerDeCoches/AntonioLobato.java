package TallerDeCoches;

public class AntonioLobato {
    public static void main(String[] args) {
        Concesionario concesionario = new Concesionario("CochesPepe","Av.riochuelo");

        Motor motorPotente = new Motor(400,16);
        Motor motorLigero = new Motor(200,8);

        Carroceria carroceriaAzul = new Carroceria("Azul","Citroen");
        Carroceria carroceriaVerde = new Carroceria("Verde","Citroen");

        Coche manolete = new Coche(carroceriaAzul,motorPotente,"Manolete");
        Coche pepa = new Coche(carroceriaVerde,motorPotente,"Pepa");
        Coche rodri = new Coche(carroceriaAzul,motorLigero,"Rodri");

        CuatroxCuatro pickup = new CuatroxCuatro(carroceriaVerde, motorPotente, "Terreneitor", 1, true);

        concesionario.agregaCoche(manolete);
        concesionario.agregaCoche(pepa);
        concesionario.agregaCoche(rodri);
        concesionario.agregaCoche(pickup);

        for (Coche cochecin : concesionario.getCoches()){
            System.out.println(cochecin);
        }

    }
}
