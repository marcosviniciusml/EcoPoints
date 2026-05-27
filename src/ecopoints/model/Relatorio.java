package ecopoints.model;

import java.util.Date;

public class Relatorio {

    private int idRelatorio;
    private String tipo;
    private Date data;
    private int idAdmin;

    public Relatorio() {}

    public Relatorio(int idRelatorio, String tipo, Date data, int idAdmin) {
        this.idRelatorio = idRelatorio;
        this.tipo = tipo;
        this.data = data;
        this.idAdmin = idAdmin;
    }

    public void gerar() {
        System.out.println("Relatório '" + tipo + "' gerado em " + data);
    }

    public void listar() {
        System.out.println("Listando relatório: " + this);
    }

    public int getIdRelatorio() { return idRelatorio; }
    public void setIdRelatorio(int idRelatorio) { this.idRelatorio = idRelatorio; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public int getIdAdmin() { return idAdmin; }
    public void setIdAdmin(int idAdmin) { this.idAdmin = idAdmin; }

    @Override
    public String toString() {
        return "Relatorio{id=" + idRelatorio + ", tipo='" + tipo +
               "', data=" + data + ", idAdmin=" + idAdmin + "}";
    }
}