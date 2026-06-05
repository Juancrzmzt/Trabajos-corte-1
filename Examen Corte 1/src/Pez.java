public class Pez extends Animal {
    public Pez(String nombre, int edad, String tipo) {
        super(nombre, edad, tipo);
    }

    @Override
    public String realizarAccion() {
        return "Se alimenta en el agua";
    }
}