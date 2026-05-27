package ecopoints.model;

import java.util.Date;

public class AcaoSustentavel {

    private int idAcao;
    private String tipoAcao;
    private Date data;
    private String local;
    private int idCid;

    public AcaoSustentavel() {}

    public AcaoSustentavel(int idAcao, String tipoAcao, Date data, String local, int idCid) {
        this.idAcao = idAcao;
        this.tipoAcao = tipoAcao;
        this.data = data;
        this.local = local;
        this.idCid = idCid;
    }

    public void registrar() {
        System.out.println("Ação '" + tipoAcao + "' registrada em " + local);
    }

    public int getIdAcao() { return idAcao; }
    public void setIdAcao(int idAcao) { this.idAcao = idAcao; }

    public String getTipoAcao() { return tipoAcao; }
    public void setTipoAcao(String tipoAcao) { this.tipoAcao = tipoAcao; }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public int getIdCid() { return idCid; }
    public void setIdCid(int idCid) { this.idCid = idCid; }

    @Override
    public String toString() {
        return "AcaoSustentavel{id=" + idAcao + ", tipo='" + tipoAcao +
               "', local='" + local + "', idCidadao=" + idCid + "}";
    }
}