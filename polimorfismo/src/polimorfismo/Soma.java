package polimorfismo;

public class Soma implements OperacaoMatematica {
    @Override
    public double calcular(double num1, double num2) {
        return num1 + num2;
    }
}