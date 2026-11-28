package logistica;

import chamados.ChamadoAbastecimento;
import java.util.ArrayList;
import java.util.Comparator;

public class Rota {
    private int id;
    private String status;
    private ArrayList<ChamadoAbastecimento> chamados;
    private Veiculo veiculo;

    public Rota(int id, String status, Veiculo veiculo) {
        this.id = id;
        this.status = status;
        this.veiculo = veiculo;
        this.chamados = new ArrayList<>();
    }

    public Rota(int id, String status) {
        this(id, status, null);
    }

    public void adicionarChamado(ChamadoAbastecimento c) {
        if (c != null && !chamados.contains(c)) {
            chamados.add(c);
        }
    }

    public void ordenarPorPrioridade() {
        chamados.sort(Comparator.comparingInt(ChamadoAbastecimento::getPrioridade));
    }

    public void confirmarEntrega(ChamadoAbastecimento c) {
        if (c != null && chamados.contains(c)) {
            c.setStatus("ENTREGUE");
            if (c.getCisterna() != null) {
                double novoNivel = c.getCisterna().getNivelAtualLitros() + c.getVolumeSolicitado();
                c.getCisterna().atualizarNivel(novoNivel);
            }
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
