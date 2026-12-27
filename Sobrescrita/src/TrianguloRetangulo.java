public class TrianguloRetangulo extends FiguraGeometrica {
    private double base;
    private double altura;

    public TrianguloRetangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}