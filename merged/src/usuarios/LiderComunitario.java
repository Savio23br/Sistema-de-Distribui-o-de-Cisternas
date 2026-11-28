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
        System.out.println("=== MENU LIDER COMUNITARIO ===");
        System.out.println("1. Aprovar chamado");
        System.out.println("2. Priorizar chamado");
        System.out.println("3. Cancelar chamado");
        System.out.println("4. Simular leitura do sensor");
        System.out.println("0. Sair");
    }

    @Override
    public String getPerfil() {
        return "LiderComunitario";
    }

    public List<Comunidade> getComunidadesGerenciadas() {
        return comunidadesGerenciadas;
    }
}
