import java.util.Scanner;

public class CalculadoraArea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a base do retângulo: ");
        double baseRetangulo = scanner.nextDouble();
        System.out.println("Digite a altura do retângulo: ");
        double alturaRetangulo = scanner.nextDouble();

        Retangulo retangulo = new Retangulo(baseRetangulo, alturaRetangulo);
        System.out.println("Área do retângulo: " + retangulo.calcularArea());

        System.out.println("Digite a base do triângulo retângulo: ");
        double baseTriangulo = scanner.nextDouble();
        System.out.println("Digite a altura do triângulo retângulo: ");
        double alturaTriangulo = scanner.nextDouble();

        TrianguloRetangulo triangulo = new TrianguloRetangulo(baseTriangulo, alturaTriangulo);
        System.out.println("Área do triângulo retângulo: " + triangulo.calcularArea());

        scanner.close();
    }
}