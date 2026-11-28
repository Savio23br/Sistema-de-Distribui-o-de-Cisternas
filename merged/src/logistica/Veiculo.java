package logistica;

public class Veiculo {
    private String placa;
    private double capacidadeLitros;

    public Veiculo(String placa, double capacidadeLitros) {
        this.placa = placa;
        this.capacidadeLitros = capacidadeLitros;
    }

    public boolean verificarCapacidade(double vol) {
        return vol > 0 && vol <= this.capacidadeLitros;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getCapacidadeLitros() {
        return capacidadeLitros;
    }

    public void setCapacidadeLitros(double capacidadeLitros) {
        this.capacidadeLitros = capacidadeLitros;
    }
}
