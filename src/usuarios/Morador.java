package usuarios;

import chamados.ChamadoAbastecimento;
import comunidade.Cisterna;
import comunidade.Comunidade;

public class Morador extends Usuario {
    private String endereco;
    private Comunidade comunidade;

    public Morador(int id, String nome, String telefone, boolean ativo, String endereco, Comunidade comunidade) {
        super(id, nome, telefone, ativo);
        this.endereco = endereco;
        this.comunidade = comunidade;
    }

    public double consultarNivel(Cisterna c) {
        if (c == null) {
            return 0.0;
        }
        return c.getNivelAtualLitros();
    }

    public ChamadoAbastecimento abrirChamado(int idChamado, double volumeSolicitado, int prioridade, Cisterna cisterna) {
        return new ChamadoAbastecimento(idChamado, volumeSolicitado, prioridade, "ABERTO", this, cisterna);
    }

    @Override
    public void exibirMenu() {
        System.out.println("=== Menu do Morador: " + getNome() + " ===");
    }

    @Override
    public String getPerfil() {
        return "Morador";
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Comunidade getComunidade() {
        return comunidade;
    }

    public void setComunidade(Comunidade comunidade) {
        this.comunidade = comunidade;
    }
}
