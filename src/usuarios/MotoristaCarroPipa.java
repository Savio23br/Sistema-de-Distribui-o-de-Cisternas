package usuarios;

import logistica.Rota;
import java.util.ArrayList;
import java.util.List;

public class MotoristaCarroPipa extends Usuario {
    private String cnh;
    private List<Rota> rotasExecutadas;

    public MotoristaCarroPipa(int id, String nome, String telefone, boolean ativo, String cnh) {
        super(id, nome, telefone, ativo);
        this.cnh = cnh;
        this.rotasExecutadas = new ArrayList<>();
    }

    public void executarRota(Rota rota) {
        if (rota != null) {
            rota.setStatus("EM_ANDAMENTO");
            if (!rotasExecutadas.contains(rota)) {
                rotasExecutadas.add(rota);
            }
        }
    }

    @Override
    public void exibirMenu() {
        System.out.println("=== Menu do Motorista de Carro-Pipa: " + getNome() + " ===");
    }

    @Override
    public String getPerfil() {
        return "MotoristaCarroPipa";
    }

    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }

    public List<Rota> getRotasExecutadas() {
        return rotasExecutadas;
    }
}
