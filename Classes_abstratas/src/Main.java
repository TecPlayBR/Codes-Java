import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ... solicitar dados da Pessoa Física
        List<String> disciplinasPessoaFisica = Arrays.asList("Matemática", "Física");
        PessoaFisica pessoaFisica = new PessoaFisica(
            null, null, 0, null, null, null, null, null, // ... passar os dados recebidos pelo scanner
            disciplinasPessoaFisica, null, null, 0, null
        );

        // ... solicitar dados da Pessoa Jurídica
        List<String> disciplinasPessoaJuridica = Arrays.asList("Gestão", "Marketing");
        PessoaJuridica pessoaJuridica = new PessoaJuridica(
            null, null, 0, null, null, null, null, null, // ... passar os dados recebidos pelo scanner
            disciplinasPessoaJuridica, null, null, null, null, null, null
        );

        pessoaFisica.exibirInformacoes();
        pessoaJuridica.exibirInformacoes();

        scanner.close();
    }
}