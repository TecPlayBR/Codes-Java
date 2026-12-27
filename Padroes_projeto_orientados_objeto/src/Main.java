// Main.java
public class Main {
    public static void main(String[] args) {
        // Instanciando o calculador com a operação de adição
        Calculator calculator = new Calculator(new Addition());

        // Testando a adição de dois números
        double result = calculator.calculate(5, 3);
        System.out.println("5 + 3 = " + result);

        // Mudando a operação para subtração
        calculator = new Calculator(new Subtraction());

        // Testando a subtração de dois números
        result = calculator.calculate(5, 3);
        System.out.println("5 - 3 = " + result);

        // Mudando a operação para multiplicação
        calculator = new Calculator(new Multiplication());

        // Testando a multiplicação de dois números
        result = calculator.calculate(5, 3);
        System.out.println("5 * 3 = " + result);

        // Mudando a operação para divisão
        calculator = new Calculator(new Division());

        // Testando a divisão de dois números
        result = calculator.calculate(6, 3);
        System.out.println("6 / 3 = " + result);
    }
}
