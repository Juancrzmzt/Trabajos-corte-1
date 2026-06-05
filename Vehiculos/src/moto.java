public class moto extends vehiculo {
    private int cilindrada;

    public moto(String marca, double costoBase, int cilindrada) {
     super(marca, costoBase);
     this.cilindrada = cilindrada;
    }
    @Override
    public double calcularCosto() {
        return getCostoBase() + (cilindrada * 10);
    }
    public int getCilindrada(){ return cilindrada;}

    }

