import java.util.List;

public class PessoaJuridica extends Colaborador {
    private String razaoSocial;
    private String nomeFantasia;
    private String inscricaoMunicipal;
    private String inscricaoEstadual;
    private String cnpj;
    private String website;

    public PessoaJuridica(String nome, String logradouro, int numero, String bairro, String cidade, String uf, 
                        String telefone, String email, List<String> disciplinasQueMinistra, String razaoSocial, 
                        String nomeFantasia, String inscricaoMunicipal, String inscricaoEstadual, 
                        String cnpj, String website) {
        super(nome, logradouro, numero, bairro, cidade, uf, telefone, email, disciplinasQueMinistra);
        this.razaoSocial = razaoSocial;
        this.nomeFantasia = nomeFantasia;
        this.inscricaoMunicipal = inscricaoMunicipal;
        this.inscricaoEstadual = inscricaoEstadual;
        this.cnpj = cnpj;
        this.website = website;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("----- Pessoa Jurídica -----");
        System.out.println("Razão Social: " + razaoSocial);
        System.out.println("Nome Fantasia: " + nomeFantasia);
        System.out.println("Inscrição Municipal: " + inscricaoMunicipal);
        System.out.println("Inscrição Estadual: " + inscricaoEstadual);
        System.out.println("CNPJ: " + cnpj);
        System.out.println("Website: " + website);
        // ... exibir outros atributos comuns
    }
}