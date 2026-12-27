package herança;

public class VeiculoPassageiro extends Veiculo {
    private int numeroPassageiros;

    // Construtor da classe VeiculoPassageiro
    public VeiculoPassageiro(String placa, String marca, String modelo, int anoModelo, int anoFabricacao,
                            String chassi, String renavam, String procedencia, String corExterna, String corInterna,
                            String tipoCombustivel, String motor, int quilometragem, double consumoMedio, int numeroPortas,
                            int numeroPassageiros) {
        super("Passageiro", placa, marca, modelo, anoModelo, anoFabricacao, chassi, renavam, procedencia,
                corExterna, corInterna, tipoCombustivel, motor, quilometragem, consumoMedio, numeroPortas);
        this.numeroPassageiros = numeroPassageiros;
    }

    // Getter e Setter para numeroPassageiros
    public int getNumeroPassageiros() {
        return numeroPassageiros;
    }

    public void setNumeroPassageiros(int numeroPassageiros) {
        this.numeroPassageiros = numeroPassageiros;
    }

    @Override
    public double getCapacidade() {
        return numeroPassageiros; // Capacidade é o número de passageiros
    }

	@Override
	protected String getPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected String getEspecie() {
		// TODO Auto-generated method stub
		return null;
	}
}