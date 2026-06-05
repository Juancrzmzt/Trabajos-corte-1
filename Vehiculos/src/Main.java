public class Main {
    public static void main(String[] args) {

        vehiculo[] vehiculos = {
                new Auto("Lamborghini Huracán Performante", 280000.0, 2),

                new Auto("McLaren Senna", 1000000.0, 2),

                new moto("Kawasaki Z1100", 9000.0, 1100),

                new moto("BMW G 310 R", 5500.0, 310)
        };

        System.out.println("=== LISTADO DE COSTOS DE VEHÍCULOS ===");

        for (vehiculo v : vehiculos) {
            System.out.println("vehículo: " + v.getMarca());
            System.out.println("-> costo Base: $" + String.format("%.2f", v.getCostoBase()));

            System.out.println("-> costo Total (Con regla de negocio): $" + String.format("%.2f", v.calcularCosto()));
            System.out.println("----------------------------------------");
        }
    }
}