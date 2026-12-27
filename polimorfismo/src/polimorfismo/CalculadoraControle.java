package polimorfismo;

import java.util.Scanner;

public class CalculadoraControle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        double num2 = scanner.nextDouble();

        System.out.print("Selecione a operação (+, -, *, /): ");
        char operacao = scanner.next().charAt(0);

        OperacaoMatematica operacaoMatematica = null;

        switch (operacao) {
            case '+':
                operacaoMatematica = new Soma();
                break;
            case '-':
                operacaoMatematica = new Subtracao();
                break;
            case '*':
                operacaoMatematica = new Multiplicacao();
                break;
            case '/':
                operacaoMatematica = new Divisao();
                break;
            default:
                System.out.println("Operação inválida.");
                scanner.close();
                return;
        }

        double resultado = operacaoMatematica.calcular(num1, num2);
        System.out.println("Resultado: " + resultado);

        scanner.close();
    }
}