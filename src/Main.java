public class Main {
    public static void main(String[] args) {
        Vehiculo camion = new Camion("ABC-123");
        Vehiculo avion = new AvionCarga("AERO-777");


        double distancia = 1200.0;

        System.out.println("Avión (" + avion.getMatricula() + "): " + avion.calcularTiempoViaje(distancia) + " horas.");
        System.out.println("Camión (" + camion.getMatricula() + "): " + camion.calcularTiempoViaje(distancia) + " horas.");
    }

}