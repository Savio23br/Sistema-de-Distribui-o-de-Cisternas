package comunidade;

import usuarios.Morador;
import java.util.ArrayList;

public class Comunidade {
    private int id;
    private String nome;
    private String municipio;
    private ArrayList<Morador> moradores;
    private ArrayList<Cisterna> cisternas;

    public Comunidade(int id, String nome, String municipio) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da comunidade inválido.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome da comunidade inválido.");
        }
        if (municipio == null || municipio.isBlank()) {
            throw new IllegalArgumentException("Município da comunidade inválido.");
        }
        this.id = id;
        this.nome = nome.trim();
        this.municipio = municipio.trim();
        this.moradores = new ArrayList<>();
        this.cisternas = new ArrayList<>();
    }

    public void adicionarMorador(Morador m) {
        if (m == null) {
            throw new IllegalArgumentException("Morador inválido.");
        }
        if (!moradores.contains(m)) {
            moradores.add(m);
            if (m.getComunidade() != this) {
                m.setComunidade(this);
            }
        }
    }

    public void adicionarCisterna(Cisterna c) {
        if (c == null) {
            throw new IllegalArgumentException("Cisterna inválida.");
        }
        if (!cisternas.contains(c)) {
            cisternas.add(c);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da comunidade inválido.");
        }
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome da comunidade inválido.");
        }
        this.nome = nome.trim();
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        if (municipio == null || municipio.isBlank()) {
            throw new IllegalArgumentException("Município da comunidade inválido.");
        }
        this.municipio = municipio.trim();
    }

    public ArrayList<Morador> getMoradores() {
        return moradores;
    }

    public ArrayList<Cisterna> getCisternas() {
        return cisternas;
    }
}