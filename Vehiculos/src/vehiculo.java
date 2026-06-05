public class vehiculo {

    private String marca;
    private double costoBase;

    public vehiculo(String marca, double costoBase) {
        this.marca = marca;
        this.costoBase = costoBase;
    }
    public double calcularCosto(){
        return costoBase;
    }

    public String getMarca() {
        return marca;
    }

    public double getCostoBase() {
        return costoBase;
    }
}