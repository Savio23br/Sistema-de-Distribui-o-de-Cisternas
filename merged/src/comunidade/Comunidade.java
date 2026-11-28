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
        this.id = id;
        this.nome = nome;
        this.municipio = municipio;
        this.moradores = new ArrayList<>();
        this.cisternas = new ArrayList<>();
    }

    public void adicionarMorador(Morador m) {
        if (m != null && !moradores.contains(m)) {
            moradores.add(m);
            m.setComunidade(this);
        }
    }

    public void adicionarCisterna(Cisterna c) {
        if (c != null && !cisternas.contains(c)) {
            cisternas.add(c);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public ArrayList<Morador> getMoradores() {
        return moradores;
    }

    public ArrayList<Cisterna> getCisternas() {
        return cisternas;
    }
}
