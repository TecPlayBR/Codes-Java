package herança;

import java.util.List;
import java.util.ArrayList;

public class Frota {
    private List<Veiculo> veiculos;

    // Construtor da classe Frota
    public Frota(List<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }

    // Método para adicionar um veículo à frota
    public void adicionarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
    }

    // Método para obter a lista de veículos da frota
    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    // Método main dentro da classe Frota
    public static void main(String[] args) {
        // Crie instâncias de VeiculoPassageiro e VeiculoCarga
        VeiculoPassageiro passageiro = new VeiculoPassageiro("ABC1234", "Fiat", "Uno", 2020, 2020, "1234567890",
                "9876543210", "Nacional", "Prata", "Preto", "Gasolina", "1.0", 10000, 10.5, 4, 5);

        VeiculoCarga carga = new VeiculoCarga("DEF5678", "Ford", "Cargo", 2018, 2018, "9876543210",
                "1234567890", "Importado", "Branco", "Cinza", "Diesel", "2.5", 50000, 8.0, 2, 1000);

        // Crie uma instância da classe Frota
        List<Veiculo> veiculos = new ArrayList<>();
        Frota frota = new Frota(veiculos);

        // Adicione os veículos à frota
        frota.adicionarVeiculo(passageiro);
        frota.adicionarVeiculo(carga);

        // Imprima as informações dos veículos
        for (Veiculo veiculo : frota.getVeiculos()) {
            System.out.println("Placa: " + veiculo.getPlaca());
            System.out.println("Espécie: " + veiculo.getEspecie());
            System.out.println("Capacidade: " + veiculo.getCapacidade());
            System.out.println("--------------------");
        }
    }
}