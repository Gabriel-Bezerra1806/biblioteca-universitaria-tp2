package biblioteca;

public class Multa {
    private long diasAtraso;

    public Multa(long diasAtraso) {
        this.diasAtraso = diasAtraso;
    }

    public long getDiasAtraso() { return diasAtraso; }

    public double calcularValor(double valorPorDia) {
        return diasAtraso * valorPorDia;
    }
}
