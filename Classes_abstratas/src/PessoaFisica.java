import java.util.List;

public class PessoaFisica extends Colaborador {
    private String cpf;
    private String rg;
    private int idade;
    private String titulacao;

    public PessoaFisica(String nome, String logradouro, int numero, String bairro, String cidade, String uf, 
                        String telefone, String email, List<String> disciplinasQueMinistra, String cpf, 
                        String rg, int idade, String titulacao) {
        super(nome, logradouro, numero, bairro, cidade, uf, telefone, email, disciplinasQueMinistra);
        this.cpf = cpf;
        this.rg = rg;
        this.idade = idade;
        this.titulacao = titulacao;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("----- Pessoa Física -----");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("RG: " + rg);
        System.out.println("Idade: " + idade);
        System.out.println("Titulação: " + titulacao);
        // ... exibir outros atributos comuns
    }
}