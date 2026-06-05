public class Main {

    public static void main(String[] args) {

        SerVivo miHierba = new Hierba("Albahaca", 1, "Aromatica");
        SerVivo miArbusto = new Arbusto("Lavanda", 2, "Medicinal");
        SerVivo miArbol = new Arbol("Eucalipto", 15, "Perennifolio");
        SerVivo miSuculenta = new Suculenta("Aloe Vera", 3, "Asfodelacea");
        SerVivo miTrepadora = new Trepadora("Jasmin", 2, "Trepadora");

        SerVivo miPez = new Pez("Tiburon", 7, "Escualo");
        SerVivo miAnfibio = new Anfibio("Salamandra", 2, "Urodelo");
        SerVivo miReptil = new Reptil("Cocodrilo", 12, "Crocodilido");
        SerVivo miAve = new Ave("Halcon", 4, "Rapaz");
        SerVivo miMamifero = new Mamifero("Tigre", 6, "Felino");

        System.out.println("\n Acciones de Plantas");
        System.out.println(miHierba.getNombre() + miHierba.realizarAccion());
        System.out.println(miArbusto.getNombre() + miArbusto.realizarAccion());
        System.out.println(miArbol.getNombre() + miArbol.realizarAccion());
        System.out.println(miSuculenta.getNombre() + miSuculenta.realizarAccion());
        System.out.println(miTrepadora.getNombre() + miTrepadora.realizarAccion());

        System.out.println("\n Acciones de Animales");
        System.out.println(miPez.getNombre() + miPez.realizarAccion());
        System.out.println(miAnfibio.getNombre() + miAnfibio.realizarAccion());
        System.out.println(miReptil.getNombre() + miReptil.realizarAccion());
        System.out.println(miAve.getNombre() + miAve.realizarAccion());
        System.out.println(miMamifero.getNombre() + miMamifero.realizarAccion());
    }
}