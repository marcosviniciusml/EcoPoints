package ecopoints.model;

public class EmpresaParceira {

    private int idEmpresa;
    private String razaoSocial;
    private String cnpj;
    private String endereco;
    private String contato;

    public EmpresaParceira() {}

    public EmpresaParceira(int idEmpresa, String razaoSocial, String cnpj,
                           String endereco, String contato) {
        this.idEmpresa = idEmpresa;
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.contato = contato;
    }

    public void cadastrar() {
        System.out.println("Empresa '" + razaoSocial + "' cadastrada.");
    }

    public int getIdEmpresa() { return idEmpresa; }
    public void setIdEmpresa(int idEmpresa) { this.idEmpresa = idEmpresa; }

    public String getRazaoSocial() { return razaoSocial; }
    public void setRazaoSocial(String razaoSocial) { this.razaoSocial = razaoSocial; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getContato() { return contato; }
    public void setContato(String contato) { this.contato = contato; }

    @Override
    public String toString() {
        return "EmpresaParceira{id=" + idEmpresa + ", razaoSocial='" + razaoSocial +
               "', cnpj='" + cnpj + "'}";
    }
}