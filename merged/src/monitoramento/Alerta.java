package monitoramento;

import java.time.LocalDateTime;

public class Alerta {
    private int id;
    private String mensagem;
    private String nivelCriticidade;
    private LocalDateTime dataHora;

    public Alerta(int id, String mensagem, String nivelCriticidade, LocalDateTime dataHora) {
        this.id = id;
        this.mensagem = mensagem;
        this.nivelCriticidade = nivelCriticidade;
        this.dataHora = dataHora;
    }

    public void exibirNotificacao() {
        System.out.println("[" + nivelCriticidade + "] " + dataHora + " - " + mensagem);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getNivelCriticidade() {
        return nivelCriticidade;
    }

    public void setNivelCriticidade(String nivelCriticidade) {
        this.nivelCriticidade = nivelCriticidade;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}
