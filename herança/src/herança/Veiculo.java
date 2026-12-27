package herança;

// Classe base para Veículos
public abstract class Veiculo {
    // Espécie do veículo
    private String especie;

    // Informações do veículo
    private String placa;
    private String marca;
    private String modelo;
    private int anoModelo;
    private int anoFabricacao;
    private String chassi;
    private String renavam;
    private String procedencia;

    // Características do veículo
    private String corExterna;
    private String corInterna;
    private String tipoCombustivel;
    private String motor;
    private int quilometragem;
    private double consumoMedio;
    private int numeroPortas;

    // Construtor da classe Veiculo
    public Veiculo(String especie, String placa, String marca, String modelo, int anoModelo, int anoFabricacao,
                   String chassi, String renavam, String procedencia, String corExterna, String corInterna,
                   String tipoCombustivel, String motor, int quilometragem, double consumoMedio, int numeroPortas) {
        this.especie = especie;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anoModelo = anoModelo;
        this.anoFabricacao = anoFabricacao;
        this.chassi = chassi;
        this.renavam = renavam;
        this.procedencia = procedencia;
        this.corExterna = corExterna;
        this.corInterna = corInterna;
        this.tipoCombustivel = tipoCombustivel;
        this.motor = motor;
        this.quilometragem = quilometragem;
        this.consumoMedio = consumoMedio;
        this.numeroPortas = numeroPortas;
    }

    // Getters e Setters para os atributos da classe Veiculo
    // ... (Implemente os getters e setters para todos os atributos)

    // Método abstrato para obter a capacidade do veículo
    public abstract double getCapacidade();

	protected abstract String getPlaca();

	protected abstract String getEspecie();
}

