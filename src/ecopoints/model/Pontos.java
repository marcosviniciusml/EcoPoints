package ecopoints.model;

import java.util.Date;

public class Pontos {

    private int idPontos;
    private int quantidade;
    private Date data;
    private int idAcao;
    private int idCid;

    public Pontos() {}

    public Pontos(int idPontos, int quantidade, Date data, int idAcao, int idCid) {
        this.idPontos = idPontos;
        this.quantidade = quantidade;
        this.data = data;
        this.idAcao = idAcao;
        this.idCid = idCid;
    }

    public void adicionar() {
        System.out.println(quantidade + " pontos adicionados ao cidadão ID " + idCid);
    }

    public int getIdPontos() { return idPontos; }
    public void setIdPontos(int idPontos) { this.idPontos = idPontos; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public int getIdAcao() { return idAcao; }
    public void setIdAcao(int idAcao) { this.idAcao = idAcao; }

    public int getIdCid() { return idCid; }
    public void setIdCid(int idCid) { this.idCid = idCid; }

    @Override
    public String toString() {
        return "Pontos{id=" + idPontos + ", quantidade=" + quantidade +
               ", idAcao=" + idAcao + ", idCidadao=" + idCid + "}";
    }
}