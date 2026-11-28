package usuarios;

import chamados.ChamadoAbastecimento;
import comunidade.Cisterna;
import comunidade.Comunidade;

public class Morador extends Usuario {
    private String endereco;
    private Comunidade comunidade;

    public Morador(int id, String nome, String telefone, boolean ativo, String endereco, Comunidade comunidade) {
        super(id, nome, telefone, ativo);
        if (endereco == null || endereco.isBlank()) {
            throw new IllegalArgumentException("Endereço do morador inválido.");
        }
        this.endereco = endereco.trim();
        this.comunidade = comunidade;
    }

    public Morador(int id, String nome, String telefone, boolean ativo, String endereco) {
        this(id, nome, telefone, ativo, endereco, null);
    }

    public double consultarNivel(Cisterna c) {
        if (c == null) {
            return 0.0;
        }
        return c.getNivelAtualLitros();
    }

    public ChamadoAbastecimento abrirChamado(int idChamado, double volumeSolicitado, int prioridade, Cisterna cisterna) {
        if (cisterna == null) {
            throw new IllegalArgumentException("Cisterna obrigatória para abrir chamado.");
        }
        return new ChamadoAbastecimento(idChamado, volumeSolicitado, prioridade, "ABERTO", this, cisterna);
    }

    @Override
    public void exibirMenu() {
        System.out.println("=== MENU MORADOR (" + getNome() + ") ===");
        System.out.println("1. Consultar nivel da cisterna");
        System.out.println("2. Calcular autonomia da cisterna");
        System.out.println("3. Abrir chamado de abastecimento");
        System.out.println("0. Sair");
    }

    @Override
    public String getPerfil() {
        return "Morador";
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        if (endereco == null || endereco.isBlank()) {
            throw new IllegalArgumentException("Endereço do morador inválido.");
        }
        this.endereco = endereco.trim();
    }

    public Comunidade getComunidade() {
        return comunidade;
    }

    public void setComunidade(Comunidade comunidade) {
        this.comunidade = comunidade;
    }
}