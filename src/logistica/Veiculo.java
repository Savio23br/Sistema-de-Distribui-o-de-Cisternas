package logistica;

public class Veiculo {
    private String placa;
    private double capacidadeLitros;

    public Veiculo(String placa, double capacidadeLitros) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("Placa do veículo inválida.");
        }
        if (capacidadeLitros <= 0) {
            throw new IllegalArgumentException("Capacidade do veículo deve ser maior que zero.");
        }
        this.placa = placa.trim().toUpperCase();
        this.capacidadeLitros = capacidadeLitros;
    }

    public boolean verificarCapacidade(double vol) {
        return vol > 0 && vol <= this.capacidadeLitros;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("Placa do veículo inválida.");
        }
        this.placa = placa.trim().toUpperCase();
    }

    public double getCapacidadeLitros() {
        return capacidadeLitros;
    }

    public void setCapacidadeLitros(double capacidadeLitros) {
        if (capacidadeLitros <= 0) {
            throw new IllegalArgumentException("Capacidade do veículo deve ser maior que zero.");
        }
        this.capacidadeLitros = capacidadeLitros;
    }
}