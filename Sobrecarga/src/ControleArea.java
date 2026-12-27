public class ControleArea {
    public static void main(String[] args) {
        Area calculadora = new Area();

        // Exemplos de cálculo de áreas
        double areaQuadrado = calculadora.calcularArea(5.0); // lado = 5.0
        double areaRetangulo = calculadora.calcularArea(4.0, 6.0); // base = 4.0, altura = 6.0
        double areaTrapezio = calculadora.calcularArea(7.0, 5.0, 3.0); // baseMaior = 7.0, baseMenor = 5.0, altura = 3.0

        System.out.println("Área do quadrado: " + areaQuadrado);
        System.out.println("Área do retângulo: " + areaRetangulo);
        System.out.println("Área do trapézio: " + areaTrapezio);
    }
}