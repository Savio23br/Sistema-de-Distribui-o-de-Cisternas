package monitoramento;

import comunidade.Cisterna;

public class SensorIoT {
    private int id;
    private String modelo;
    private boolean ativo;
    private Cisterna cisternaMonitorada;

    public SensorIoT(int id, String modelo, boolean ativo, Cisterna cisternaMonitorada) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do sensor inválido.");
        }
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("Modelo do sensor inválido.");
        }
        this.id = id;
        this.modelo = modelo.trim();
        this.ativo = ativo;
        setCisternaMonitorada(cisternaMonitorada);
    }

    public SensorIoT(int id, String modelo, boolean ativo) {
        this(id, modelo, ativo, null);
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
        if (id <= 0) {
            throw new IllegalArgumentException("ID do sensor inválido.");
        }
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("Modelo do sensor inválido.");
        }
        this.modelo = modelo.trim();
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
        if (cisternaMonitorada != null && cisternaMonitorada.getSensor() != this) {
            cisternaMonitorada.setSensor(this);
        }
    }

    public Cisterna getCisternaAlvo() {
        return getCisternaMonitorada();
    }

    public void setCisternaAlvo(Cisterna cisternaAlvo) {
        setCisternaMonitorada(cisternaAlvo);
    }
}