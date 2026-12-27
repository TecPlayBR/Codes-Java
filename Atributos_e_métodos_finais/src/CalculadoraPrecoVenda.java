import java.util.Scanner;

public class CalculadoraPrecoVenda {

    private static final double MARKUP = 1.54; // Markup definido como constante

    public final double calcularPrecoVenda(double precoCompra) {
        return MARKUP * precoCompra;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o preço de compra do produto: ");
        double precoCompra = scanner.nextDouble();

        CalculadoraPrecoVenda calculadora = new CalculadoraPrecoVenda();
        double precoVenda = calculadora.calcularPrecoVenda(precoCompra);

        System.out.println("O preço de venda do produto é: " + precoVenda);

        scanner.close();
    }
}