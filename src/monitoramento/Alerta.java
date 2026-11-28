package monitoramento;

import java.time.LocalDateTime;

public class Alerta {
    private int id;
    private String mensagem;
    private String nivelCriticidade;
    private LocalDateTime dataHora;

    public Alerta(int id, String mensagem, String nivelCriticidade, LocalDateTime dataHora) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do alerta inválido.");
        }
        if (mensagem == null || mensagem.isBlank()) {
            throw new IllegalArgumentException("Mensagem do alerta inválida.");
        }
        if (nivelCriticidade == null || nivelCriticidade.isBlank()) {
            throw new IllegalArgumentException("Nível de criticidade inválido.");
        }
        this.id = id;
        this.mensagem = mensagem.trim();
        this.nivelCriticidade = nivelCriticidade.trim().toUpperCase();
        this.dataHora = (dataHora != null) ? dataHora : LocalDateTime.now();
    }

    public void exibirNotificacao() {
        System.out.println("[" + nivelCriticidade + "] (" + dataHora + ") " + mensagem);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do alerta inválido.");
        }
        this.id = id;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        if (mensagem == null || mensagem.isBlank()) {
            throw new IllegalArgumentException("Mensagem do alerta inválida.");
        }
        this.mensagem = mensagem.trim();
    }

    public String getNivelCriticidade() {
        return nivelCriticidade;
    }

    public void setNivelCriticidade(String nivelCriticidade) {
        if (nivelCriticidade == null || nivelCriticidade.isBlank()) {
            throw new IllegalArgumentException("Nível de criticidade inválido.");
        }
        this.nivelCriticidade = nivelCriticidade.trim().toUpperCase();
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = (dataHora != null) ? dataHora : LocalDateTime.now();
    }
}