package monitoramento;

import comunidade.Cisterna;

public class SensorIoT {
    private int id;
    private String modelo;
    private boolean ativo;
    private Cisterna cisternaAlvo;

    public SensorIoT(int id, String modelo, boolean ativo) {
        this.id = id;
        this.modelo = modelo;
        this.ativo = ativo;
    }

    public void simularLeitura(double v) {
        if (this.ativo && this.cisternaAlvo != null) {
            Alerta alerta = this.cisternaAlvo.atualizarNivel(v);
            if (alerta != null) {
                alerta.exibirNotificacao();
            }
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Cisterna getCisternaAlvo() {
        return cisternaAlvo;
    }

    public void setCisternaAlvo(Cisterna cisternaAlvo) {
        this.cisternaAlvo = cisternaAlvo;
    }
}
