import java.util.Scanner;

public class Gestiondepersonas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántas personas desea registrar? ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        Persona[] listaPersonas = new Persona[cantidad];

        int totalHombres = 0;
        int totalMujeres = 0;
        int totalMenores = 0;
        int totalAdultos = 0;

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingresar Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingresar Edad: ");
            int edad = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Ingresar Género (Hombre/Mujer): ");
            String genero = scanner.nextLine();

            listaPersonas[i] = new Persona(nombre, edad, genero);

            if (genero.equalsIgnoreCase("Hombre")) {
                totalHombres++;
            } else if (genero.equalsIgnoreCase("Mujer")) {
                totalMujeres++;
            }

            if (edad < 18) {
                totalMenores++;
            } else {
                totalAdultos++;
            }
        }

        System.out.println("Lista de personas registradas:");
        for (Persona p : listaPersonas) {

            System.out.println(p.toString());
        }

        System.out.println("Total de hombres: " + totalHombres);
        System.out.println("Total de menores: " + totalMenores);
        System.out.println("Total de adultos: " + totalAdultos);
        System.out.println("Total de mujeres: " + totalMujeres);

        scanner.close();
    }
}