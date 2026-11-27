package telemetria;

public class VanEletrica extends Veiculo {

    private String placaIdentificacao;

    public VanEletrica(int idVeiculo, String modelo, double capacidadeCarga, double autonomiaBateria, String placaIdentificacao) {
        this.idVeiculo = idVeiculo;
        this.modelo = modelo;
        this.capacidadeCarga = capacidadeCarga;
        setAutonomiaBateria(autonomiaBateria);
        this.placaIdentificacao = placaIdentificacao;
    }

    @Override
    public void registrarViagem(double distancia) {
        double novaBateria = getAutonomiaBateria() - (distancia * 0.5);
        setAutonomiaBateria(novaBateria);
        System.out.println("Van elétrica - distância percorrida: " + distancia + " km | bateria resultante: " + getAutonomiaBateria() + "%");
    }
}
