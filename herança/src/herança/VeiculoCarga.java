package herança;

public class VeiculoCarga extends Veiculo {
    private double capacidadeCarga; // em kg

    // Construtor da classe VeiculoCarga
    public VeiculoCarga(String placa, String marca, String modelo, int anoModelo, int anoFabricacao,
                        String chassi, String renavam, String procedencia, String corExterna, String corInterna,
                        String tipoCombustivel, String motor, int quilometragem, double consumoMedio, int numeroPortas,
                        double capacidadeCarga) {
        super("Carga", placa, marca, modelo, anoModelo, anoFabricacao, chassi, renavam, procedencia,
                corExterna, corInterna, tipoCombustivel, motor, quilometragem, consumoMedio, numeroPortas);
        this.capacidadeCarga = capacidadeCarga;
    }

    // Getter e Setter para capacidadeCarga
    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    @Override
    public double getCapacidade() {
        return capacidadeCarga; // Capacidade é a capacidade de carga em kg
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