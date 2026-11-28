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

    public ChamadoAbastecimento(
            int id,
            double volumeSolicitado,
            int prioridade,
            String status,
            Morador solicitante,
            Cisterna cisterna
    ) {
        if (id <= 0 || volumeSolicitado <= 0 || prioridade < 1 || status == null || status.isBlank()) {
            throw new IllegalArgumentException("Dados do chamado inválidos.");
        }
        this.id = id;
        this.volumeSolicitado = volumeSolicitado;
        this.prioridade = prioridade;
        this.status = normalizarStatus(status);
        this.solicitante = solicitante;
        this.cisterna = cisterna;
    }

    public ChamadoAbastecimento(int id, double volumeSolicitado, int prioridade, String status) {
        this(id, volumeSolicitado, prioridade, status, null, null);
    }

    public void aprovar(LiderComunitario lider) {
        if (lider == null) {
            throw new IllegalArgumentException("Líder comunitário inválido.");
        }
        if ("CANCELADO".equalsIgnoreCase(this.status)) {
            throw new IllegalStateException("Não é possível aprovar um chamado cancelado.");
        }
        if ("ENTREGUE".equalsIgnoreCase(this.status)) {
            throw new IllegalStateException("Não é possível alterar um chamado já entregue.");
        }
        this.aprovador = lider;
        this.status = "APROVADO";
    }

    public void priorizar(int prioridade) {
        if ("CANCELADO".equalsIgnoreCase(this.status) || "ENTREGUE".equalsIgnoreCase(this.status)) {
            throw new IllegalStateException("Não é possível alterar a prioridade de um chamado cancelado ou entregue.");
        }
        if (prioridade < 1) {
            throw new IllegalArgumentException("Prioridade inválida.");
        }
        this.prioridade = prioridade;
    }

    public void cancelar() {
        if ("CANCELADO".equalsIgnoreCase(this.status)) {
            throw new IllegalStateException("O chamado já está cancelado.");
        }
        if ("ENTREGUE".equalsIgnoreCase(this.status)) {
            throw new IllegalStateException("Não é possível cancelar um chamado já entregue.");
        }
        this.status = "CANCELADO";
    }

    private String normalizarStatus(String novoStatus) {
        if (novoStatus == null || novoStatus.isBlank()) {
            throw new IllegalArgumentException("Status inválido.");
        }
        String formatado = novoStatus.trim().toUpperCase();
        switch (formatado) {
            case "ABERTO":
            case "PENDENTE":
            case "APROVADO":
            case "CANCELADO":
            case "ENTREGUE":
                return formatado;
            default:
                throw new IllegalArgumentException("Status inválido: " + novoStatus);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        this.id = id;
    }

    public double getVolumeSolicitado() {
        return volumeSolicitado;
    }

    public void setVolumeSolicitado(double volumeSolicitado) {
        if (volumeSolicitado <= 0) {
            throw new IllegalArgumentException("O volume deve ser maior que zero.");
        }
        this.volumeSolicitado = volumeSolicitado;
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
        String proximoStatus = normalizarStatus(status);
        if ("CANCELADO".equalsIgnoreCase(this.status) && !"CANCELADO".equals(proximoStatus)) {
            throw new IllegalStateException("Chamado cancelado não pode mudar de status.");
        }
        if ("ENTREGUE".equalsIgnoreCase(this.status) && !"ENTREGUE".equals(proximoStatus)) {
            throw new IllegalStateException("Chamado entregue não pode mudar de status.");
        }
        this.status = proximoStatus;
    }

    public Morador getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Morador solicitante) {
        if (solicitante == null) {
            throw new IllegalArgumentException("Solicitante inválido.");
        }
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
        if (cisterna == null) {
            throw new IllegalArgumentException("Cisterna inválida.");
        }
        this.cisterna = cisterna;
    }
}