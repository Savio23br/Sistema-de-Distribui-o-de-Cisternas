package logistica;

import chamados.ChamadoAbastecimento;
import comunidade.Cisterna;
import java.util.ArrayList;
import java.util.Comparator;

public class Rota {
    private int id;
    private String status;
    private ArrayList<ChamadoAbastecimento> chamados;
    private Veiculo veiculo;

    public Rota(int id, String status, Veiculo veiculo) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da rota inválido.");
        }
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status da rota inválido.");
        }
        this.id = id;
        this.status = status.trim().toUpperCase();
        this.veiculo = veiculo;
        this.chamados = new ArrayList<>();
    }

    public Rota(int id, String status) {
        this(id, status, null);
    }

    public void adicionarChamado(ChamadoAbastecimento c) {
        if (c == null) {
            throw new IllegalArgumentException("Chamado inválido.");
        }
        if ("CANCELADO".equalsIgnoreCase(c.getStatus()) || "ENTREGUE".equalsIgnoreCase(c.getStatus())) {
            throw new IllegalStateException("Não é possível adicionar chamado cancelado ou já entregue à rota.");
        }
        if (!chamados.contains(c)) {
            chamados.add(c);
        }
    }

    public void ordenarPorPrioridade() {
        chamados.sort(Comparator.comparingInt(ChamadoAbastecimento::getPrioridade));
    }

    public void confirmarEntrega(ChamadoAbastecimento c) {
        if (c == null) {
            throw new IllegalArgumentException("Chamado inválido.");
        }
        if (!chamados.contains(c)) {
            throw new IllegalArgumentException("O chamado não pertence a esta rota.");
        }
        if ("CANCELADO".equalsIgnoreCase(c.getStatus())) {
            throw new IllegalStateException("Não é possível confirmar entrega de um chamado cancelado.");
        }
        if ("ENTREGUE".equalsIgnoreCase(c.getStatus())) {
            throw new IllegalStateException("Este chamado já foi entregue.");
        }
        if (this.veiculo == null) {
            throw new IllegalStateException("Nenhum veículo associado à rota para confirmar a entrega.");
        }
        if (!this.veiculo.verificarCapacidade(c.getVolumeSolicitado())) {
            throw new IllegalStateException("Volume solicitado excede a capacidade do veículo (" + this.veiculo.getCapacidadeLitros() + "L).");
        }

        Cisterna cisterna = c.getCisterna();
        if (cisterna == null) {
            throw new IllegalStateException("O chamado não possui cisterna associada.");
        }

        c.setStatus("ENTREGUE");
        double novoNivel = cisterna.getNivelAtualLitros() + c.getVolumeSolicitado();
        cisterna.atualizarNivel(novoNivel);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da rota inválido.");
        }
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status da rota inválido.");
        }
        this.status = status.trim().toUpperCase();
    }

    public ArrayList<ChamadoAbastecimento> getChamados() {
        return chamados;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }
}