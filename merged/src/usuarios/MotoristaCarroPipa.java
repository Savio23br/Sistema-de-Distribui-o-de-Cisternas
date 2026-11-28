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
        System.out.println("=== MENU MOTORISTA CARRO PIPA ===");
        System.out.println("1. Gerenciar rota e chamados");
        System.out.println("2. Ordenar rota por prioridade");
        System.out.println("3. Confirmar entrega de chamado");
        System.out.println("4. Cadastrar e verificar veiculo");
        System.out.println("0. Sair");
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
