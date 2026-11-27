package usuarios;

import chamados.ChamadoAbastecimento;
import comunidade.Comunidade;
import java.util.ArrayList;
import java.util.List;

public class LiderComunitario extends Usuario {
    private List<Comunidade> comunidadesGerenciadas;

    public LiderComunitario(int id, String nome, String telefone, boolean ativo) {
        super(id, nome, telefone, ativo);
        this.comunidadesGerenciadas = new ArrayList<>();
    }

    public void aprovarChamado(ChamadoAbastecimento c) {
        if (c != null) {
            c.aprovar(this);
        }
    }

    public void gerenciarComunidade(Comunidade comunidade) {
        if (comunidade != null && !comunidadesGerenciadas.contains(comunidade)) {
            comunidadesGerenciadas.add(comunidade);
        }
    }

    @Override
    public void exibirMenu() {
        System.out.println("=== Menu do Líder Comunitário: " + getNome() + " ===");
    }

    @Override
    public String getPerfil() {
        return "LiderComunitario";
    }

    public List<Comunidade> getComunidadesGerenciadas() {
        return comunidadesGerenciadas;
    }
}
