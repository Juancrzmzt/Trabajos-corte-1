public class Ave extends Animal {
    public Ave(String nombre, int edad, String tipo){
        super(nombre, edad, tipo);
    }
    @Override
    public String realizarAccion(){
        return "Se alimenta y puede volar";
    }
}
