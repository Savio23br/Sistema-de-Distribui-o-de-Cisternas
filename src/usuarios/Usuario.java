package usuarios;

public abstract class Usuario {
    private int id;
    private String nome;
    private String telefone;
    private boolean ativo;

    public Usuario(int id, String nome, String telefone, boolean ativo) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do usuário inválido.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do usuário inválido.");
        }
        if (telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException("Telefone do usuário inválido.");
        }
        this.id = id;
        this.nome = nome.trim();
        this.telefone = telefone.trim();
        this.ativo = ativo;
    }

    public abstract void exibirMenu();

    public abstract String getPerfil();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do usuário inválido.");
        }
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do usuário inválido.");
        }
        this.nome = nome.trim();
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException("Telefone do usuário inválido.");
        }
        this.telefone = telefone.trim();
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}