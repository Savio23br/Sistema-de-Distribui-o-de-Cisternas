package chamados;

import comunidade.Cisterna;
import usuarios.LiderComunitario;
import usuarios.Morador;

public class ChamadoAbastecimento {
    private int id;
    private double volumeSolicitado;
    private int prioridade;
    private String status;
    private Morador solicitante;
    private LiderComunitario aprovador;
    private Cisterna cisterna;

    public ChamadoAbastecimento(int id, double volumeSolicitado, int prioridade, String status,Morador solicitante, Cisterna cisterna) {
        this.id = id;
        this.volumeSolicitado = volumeSolicitado;
        this.prioridade = prioridade;
        this.status = status;
        this.solicitante = solicitante;
        this.cisterna = cisterna;
    }

    public void aprovar(LiderComunitario l) {
        if (l != null && !"CANCELADO".equalsIgnoreCase(this.status)) {
            this.aprovador = l;
            this.status = "APROVADO";
        }else{
            throw new IllegalArgumentException("Líder comunitário inválido ou Não é possível aprovar um chamado cancelado ");
        }
    }

    public void priorizar(int p) {
        if (p>=1) {
        this.prioridade = p;        
        }if ("CANCELADO".equalsIgnoreCase(status)) {
            throw new IllegalArgumentException("Não é possível priorizar um chamado cancelado.");
        }else{
            throw new IllegalArgumentException("PRIORIDADE IVALÍDA.");
        }    
    }

    public void cancelar() {
        if ( !"CANCELADO".equalsIgnoreCase(this.status)) {        
            this.status = "CANCELADO";
        }else{
            throw new IllegalArgumentException("jÁ ESTÁ CANCELADO.");
        }
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0) {
           this.id = id;
        }
        throw new IllegalArgumentException("ID inválido.");
    }

    public double getVolumeSolicitado() {
        return volumeSolicitado;
    }

    public void setVolumeSolicitado(double volumeSolicitado) {
        if (volumeSolicitado>0) {
            this.volumeSolicitado = volumeSolicitado;
        }else{
            throw new IllegalArgumentException("O volume deve ser maior que zero.");
        }
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(int prioridade) {
        priorizar(prioridade);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if ("CANCELADO".equalsIgnoreCase(status)||"APROVADO".equalsIgnoreCase(status)) {
            this.status = status;        
        }else{
            throw new IllegalArgumentException("Estatus inválido.");
        }
    }

    public Morador getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Morador solicitante) {
        if (solicitante == null) {
            throw new IllegalArgumentException("Solicitante inválido.");
        }else{
            this.solicitante = solicitante;
        }
    }

    public LiderComunitario getAprovador() {
        return aprovador;
    }

    public Cisterna getCisterna() {
        return cisterna;
    }

    public void setCisterna(Cisterna cisterna) {
        if (solicitante == null) {
            throw new IllegalArgumentException("Solicitante inválido.");
        }else{
            this.cisterna = cisterna;
        }
    }
}
