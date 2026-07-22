package logica;

public class Multa {
    private int idMulta;
    private double monto;
    private int diasRetraso;

    public Multa() {
    }

    public Multa(int idMulta, double monto, int diasRetraso) {
        this.idMulta = idMulta;
        this.monto = monto;
        this.diasRetraso = diasRetraso;
    }

    public int getIdMulta() {
        return idMulta;
    }

    public void setIdMulta(int idMulta) {
        this.idMulta = idMulta;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public int getDiasRetraso() {
        return diasRetraso;
    }

    public void setDiasRetraso(int diasRetraso) {
        this.diasRetraso = diasRetraso;
    }

    public void calcularMulta() {
        this.monto = diasRetraso * 1.5; // ejemplo simple
    }
}
