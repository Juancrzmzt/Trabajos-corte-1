public class Anfibio extends Animal {
    public Anfibio(String nombre, int edad, String tipo) {
        super(nombre, edad, tipo);
    }
    @Override
    public String realizarAccion(){
        return "Se alimenta en agua y tierra";
    }
}
