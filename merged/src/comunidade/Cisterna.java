package comunidade;

import monitoramento.Alerta;
import monitoramento.SensorIoT;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Cisterna {
    private int id;
    private double capacidadeLitros;
    private double nivelAtualLitros;
    private String status;
    private SensorIoT sensor;
    private List<Alerta> alertas;

    public Cisterna(int id, double capacidadeLitros, double nivelAtualLitros, String status) {
        this.id = id;
        this.capacidadeLitros = capacidadeLitros;
        this.nivelAtualLitros = nivelAtualLitros;
        this.status = status;
        this.alertas = new ArrayList<>();
    }

    public Alerta atualizarNivel(double v) {
        this.nivelAtualLitros = Math.max(0.0, Math.min(v, this.capacidadeLitros));
        double percentual = (capacidadeLitros > 0) ? (nivelAtualLitros / capacidadeLitros) * 100.0 : 0.0;

        if (percentual <= 15.0) {
            this.status = "CRITICO";
            Alerta alerta = new Alerta(
                this.alertas.size() + 1,
                "Nível crítico na cisterna #" + this.id + ": " + nivelAtualLitros + "L",
                "ALTO",
                LocalDateTime.now()
            );
            this.alertas.add(alerta);
            return alerta;
        } else if (percentual <= 30.0) {
            this.status = "BAIXO";
        } else {
            this.status = "NORMAL";
        }
        return null;
    }

    public double calcularAutonomia() {
        double consumoMedioDiario = 200.0;
        if (consumoMedioDiario <= 0) {
            return 0.0;
        }
        return nivelAtualLitros / consumoMedioDiario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getCapacidadeLitros() {
        return capacidadeLitros;
    }

    public void setCapacidadeLitros(double capacidadeLitros) {
        this.capacidadeLitros = capacidadeLitros;
    }

    public double getNivelAtualLitros() {
        return nivelAtualLitros;
    }

    public void setNivelAtualLitros(double nivelAtualLitros) {
        this.nivelAtualLitros = nivelAtualLitros;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public SensorIoT getSensor() {
        return sensor;
    }

    public void setSensor(SensorIoT sensor) {
        this.sensor = sensor;
    }

    public List<Alerta> getAlertas() {
        return alertas;
    }
}
