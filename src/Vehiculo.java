public class Vehiculo {
    private String marca;
    private String linea;
    private int anio;
    private double valorComercial;

    public Vehiculo(String marca, String linea, int anio, double valorComercial) {
        this.marca = marca;
        this.linea = linea;
        this.anio = anio;
        this.valorComercial = valorComercial;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getValorComercial() {
        return valorComercial;
    }

    public void setValorComercial(double valorComercial) {
        this.valorComercial = valorComercial;
    }

    @Override
    public String toString() {
        return marca + " - " + linea + " (" + anio + ") : $" + String.format("%,.2f", valorComercial);
    }
}

