package ecopoints.model;

import java.util.Date;

public class Recompensa {

    private int idRecompensa;
    private String tipo;
    private double valor;
    private Date dataValidade;
    private int idEmpresa;

    public Recompensa() {}

    public Recompensa(int idRecompensa, String tipo, double valor,
                      Date dataValidade, int idEmpresa) {
        this.idRecompensa = idRecompensa;
        this.tipo = tipo;
        this.valor = valor;
        this.dataValidade = dataValidade;
        this.idEmpresa = idEmpresa;
    }

    public void resgatar() {
        System.out.println("Recompensa '" + tipo + "' no valor de R$ " + valor + " resgatada.");
    }

    public int getIdRecompensa() { return idRecompensa; }
    public void setIdRecompensa(int idRecompensa) { this.idRecompensa = idRecompensa; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public Date getDataValidade() { return dataValidade; }
    public void setDataValidade(Date dataValidade) { this.dataValidade = dataValidade; }

    public int getIdEmpresa() { return idEmpresa; }
    public void setIdEmpresa(int idEmpresa) { this.idEmpresa = idEmpresa; }

    @Override
    public String toString() {
        return "Recompensa{id=" + idRecompensa + ", tipo='" + tipo +
               "', valor=" + valor + "}";
    }
}