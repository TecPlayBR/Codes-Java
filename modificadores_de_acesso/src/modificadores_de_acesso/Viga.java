package modificadores_de_acesso;

import javax.swing.JOptionPane;

public class Viga {
    private double base;
    private double altura;
    private double comprimento;

    // Construtor
    public Viga(double base, double altura, double comprimento) {
        this.base = base;
        this.altura = altura;
        this.comprimento = comprimento;
    }

    // Método para calcular o volume da viga
    public double calcularVolume() {
        return base * altura * comprimento;
    }

    // Método principal
    public static void main(String[] args) {
        // Solicitando os dados via caixa de diálogo
        double base = Double.parseDouble(JOptionPane.showInputDialog("Informe a base da viga:"));
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Informe a altura da viga:"));
        double comprimento = Double.parseDouble(JOptionPane.showInputDialog("Informe o comprimento da viga:"));

        // Criando um objeto Viga com os dados informados
        Viga viga = new Viga(base, altura, comprimento);

        // Calculando o volume da viga
        double volume = viga.calcularVolume();

        // Exibindo o resultado em uma caixa de mensagem
        JOptionPane.showMessageDialog(null, "O volume da viga é: " + volume);
    }
}
