package interfaces;

import javax.swing.JOptionPane;

public class AvaliacaoAluno implements SituacaoAluno {
    public static void main(String[] args) {
        // Solicita a nota do aluno
        String input = JOptionPane.showInputDialog("Digite a nota do aluno (em formato decimal):");

        // Converte a nota para double
        double nota = Double.parseDouble(input);

        // Avalia a situação do aluno
        String situacao = avaliarSituacao(nota);

        // Exibe a mensagem correspondente
        JOptionPane.showMessageDialog(null, situacao);
    }

    // Método para avaliar a situação do aluno com base na nota
    private static String avaliarSituacao(double nota) {
        if (nota >= 9.0) {
            return EXCELENTE;
        } else if (nota >= 7.0) {
            return SATISFATORIO;
        } else {
            return INSUFICIENTE;
        }
    }
}