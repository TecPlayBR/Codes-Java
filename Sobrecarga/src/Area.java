public class Area {

    // Método para calcular a área do quadrado
    public double calcularArea(double lado) {
        return lado * lado;
    }

    // Método para calcular a área do retângulo
    public double calcularArea(double base, double altura) {
        return base * altura;
    }

    // Método para calcular a área do trapézio
    public double calcularArea(double baseMaior, double baseMenor, double altura) {
        return ((baseMaior + baseMenor) * altura) / 2;
    }
}