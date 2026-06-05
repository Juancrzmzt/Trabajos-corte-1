public class Auto extends vehiculo {
    private int numPuertas;

    public Auto(String marca, double costoBase, int numPuertas) {
        super(marca, costoBase);
        this.numPuertas = numPuertas;
    }

    @Override
    public double calcularCosto() {
        return getCostoBase() + (numPuertas * 100);
    }

    public int getNumPuertas() {
        return numPuertas;
    }
}