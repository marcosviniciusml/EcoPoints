package ecopoints.model;

public class Cidadao {

    private int idCidadao;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String endereco;
    private String senha;

    public Cidadao() {}

    public Cidadao(int idCidadao, String nome, String cpf, String email,
                   String telefone, String endereco, String senha) {
        this.idCidadao = idCidadao;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
        this.senha = senha;
    }

    public void cadastrar() {
        System.out.println("Cidadão " + nome + " cadastrado com sucesso.");
    }

    public int getIdCidadao() { return idCidadao; }
    public void setIdCidadao(int idCidadao) { this.idCidadao = idCidadao; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    @Override
    public String toString() {
        return "Cidadao{id=" + idCidadao + ", nome='" + nome + "', cpf='" + cpf +
               "', email='" + email + "'}";
    }
}