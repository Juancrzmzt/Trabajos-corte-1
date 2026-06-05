public class Main {
    public static void main(String[] args) {

        // Creamos una lista de figuras (Polimorfismo)
        Figura[] figuras = {
                new Circulo("Círculo de Radio 5", 5.0),
                new Rectangulo("Rectángulo de 4x6", 4.0, 6.0),
                new Triangulo("Triángulo Base 4", 3.0, 4.0, 5.0, 4.0, 3.0)
        };

        System.out.println("=== RESULTADOS GEOMÉTRICOS ===");

        for (Figura f : figuras) {
            System.out.println("Figura: " + f.getNombre());
            System.out.println("-> Área: " + String.format("%.2f", f.calcularArea()));
            System.out.println("-> Perímetro: " + String.format("%.2f", f.calcularPerimetro()));
            System.out.println("------------------------------");
        }
    }
}