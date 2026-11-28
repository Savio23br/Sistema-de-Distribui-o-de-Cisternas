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

    public ChamadoAbastecimento(int id, double volumeSolicitado, int prioridade, String status, Morador solicitante, Cisterna cisterna) {
        if (id <= 0 || volumeSolicitado <= 0 || prioridade < 1 || status == null || status.isBlank()) {
            throw new IllegalArgumentException("Dados do chamado inválidos.");
        }
        this.id = id;
        this.volumeSolicitado = volumeSolicitado;
        this.prioridade = prioridade;
        this.status = status;
        this.solicitante = solicitante;
        this.cisterna = cisterna;
    }

    public ChamadoAbastecimento(int id, double volumeSolicitado, int prioridade, String status) {
        this(id, volumeSolicitado, prioridade, status, null, null);
    }

    public void aprovar(LiderComunitario lider) {
        if (lider == null) throw new IllegalArgumentException("Líder comunitário inválido.");
        if ("CANCELADO".equalsIgnoreCase(status)) throw new IllegalStateException("Não é possível aprovar um chamado cancelado.");
        aprovador = lider;
        status = "APROVADO";
    }

    public void priorizar(int prioridade) {
        if ("CANCELADO".equalsIgnoreCase(status)) throw new IllegalStateException("Não é possível priorizar um chamado cancelado.");
        if (prioridade < 1) throw new IllegalArgumentException("Prioridade inválida.");
        this.prioridade = prioridade;
    }

    public void cancelar() {
        if ("CANCELADO".equalsIgnoreCase(status)) throw new IllegalStateException("O chamado já está cancelado.");
        status = "CANCELADO";
    }

    public int getId() { 
        return id; 
    }
    public void setId(int id) { 
        if (id <= 0) throw new IllegalArgumentException("ID inválido."); 
        this.id = id; 
    }
    public double getVolumeSolicitado() { 
        return volumeSolicitado; 
    }
    public void setVolumeSolicitado(double volume) { 
        if (volume <= 0) throw new IllegalArgumentException("O volume deve ser maior que zero."); volumeSolicitado = volume; 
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
        if (status == null || status.isBlank()) throw new IllegalArgumentException("Status inválido.");
        if ("CANCELADO".equalsIgnoreCase(this.status) && !"CANCELADO".equalsIgnoreCase(status)) throw new IllegalStateException("Chamado cancelado não pode mudar de estado.");
        if (!"ABERTO".equalsIgnoreCase(status) && !"PENDENTE".equalsIgnoreCase(status) && !"APROVADO".equalsIgnoreCase(status) && !"CANCELADO".equalsIgnoreCase(status) && !"ENTREGUE".equalsIgnoreCase(status)) throw new IllegalArgumentException("Status inválido.");
        this.status = status;
    }
    public Morador getSolicitante() { 
        return solicitante; 
    }
    public void setSolicitante(Morador solicitante) { 
        if (solicitante == null) throw new IllegalArgumentException("Solicitante inválido."); 
        this.solicitante = solicitante; 
    }
    public LiderComunitario getAprovador() { 
        return aprovador; 
    }
    public void setAprovador(LiderComunitario aprovador) { 
        this.aprovador = aprovador; 
    }
    public Cisterna getCisterna() { 
        return cisterna; 
    }
    public void setCisterna(Cisterna cisterna) { 
        if (cisterna == null) throw new IllegalArgumentException("Cisterna inválida."); 
        this.cisterna = cisterna; 
    }
}
