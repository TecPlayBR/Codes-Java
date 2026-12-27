import java.util.List;

public abstract class Colaborador {
    // Atributos comuns
    protected String nome;
    protected String logradouro;
    protected int numero;
    protected String bairro;
    protected String cidade;
    protected String uf;
    protected String telefone;
    protected String email;
    protected List<String> disciplinasQueMinistra;

    public Colaborador(String nome, String logradouro, int numero, String bairro, String cidade, String uf, 
                      String telefone, String email, List<String> disciplinasQueMinistra) {
        this.nome = nome;
        this.logradouro = logradouro;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.uf = uf;
        this.telefone = telefone;
        this.email = email;
        this.disciplinasQueMinistra = disciplinasQueMinistra;
    }

    public abstract void exibirInformacoes();
}