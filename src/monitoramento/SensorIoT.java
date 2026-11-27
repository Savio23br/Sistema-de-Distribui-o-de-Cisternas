package monitoramento;

import comunidade.Cisterna;

public class SensorIoT {
    private int id;
    private String modelo;
    private boolean ativo;
    private Cisterna cisternaMonitorada;

    public SensorIoT(int id, String modelo, boolean ativo, Cisterna cisternaMonitorada) {
        this.id = id;
        this.modelo = modelo;
        this.ativo = ativo;
        this.cisternaMonitorada = cisternaMonitorada;
    }

    public void simularLeitura(double v) {
        if (this.ativo && this.cisternaMonitorada != null) {
            Alerta alerta = this.cisternaMonitorada.atualizarNivel(v);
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

    public Cisterna getCisternaMonitorada() {
        return cisternaMonitorada;
    }

    public void setCisternaMonitorada(Cisterna cisternaMonitorada) {
        this.cisternaMonitorada = cisternaMonitorada;
    }
}
