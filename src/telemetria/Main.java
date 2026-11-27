package telemetria;

public class Main {

    public static void main(String[] args) {

        VanEletrica van = new VanEletrica(1, "Mercedes eSprinter", 1500.0, 100.0, "ABC1D23");
        BicicletaEletrica bicicleta = new BicicletaEletrica(2, "Caloi E-Vibe", 25.0, 100.0, 25.0);

        van.registrarViagem(50.0);
        bicicleta.registrarViagem(50.0);

        System.out.println("Nível final de bateria da van: " + van.getAutonomiaBateria() + "%");
        System.out.println("Nível final de bateria da bicicleta: " + bicicleta.getAutonomiaBateria() + "%");
    }
}
