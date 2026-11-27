package telemetria;

public class BicicletaEletrica extends Veiculo {

    private double limiteVelocidadeAssistida;

    public BicicletaEletrica(int idVeiculo, String modelo, double capacidadeCarga, double autonomiaBateria, double limiteVelocidadeAssistida) {
        this.idVeiculo = idVeiculo;
        this.modelo = modelo;
        this.capacidadeCarga = capacidadeCarga;
        setAutonomiaBateria(autonomiaBateria);
        this.limiteVelocidadeAssistida = limiteVelocidadeAssistida;
    }

    @Override
    public void registrarViagem(double distancia) {
        double novaBateria = getAutonomiaBateria() - (distancia * 0.2);
        setAutonomiaBateria(novaBateria);
        System.out.println("Bicicleta elétrica - distância percorrida: " + distancia + " km | bateria resultante: " + getAutonomiaBateria() + "%");
    }
}