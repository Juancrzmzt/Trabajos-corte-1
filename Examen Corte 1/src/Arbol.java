public class Arbol extends Planta {
    public Arbol(String nombre, int edad ,String tipo){
        super(nombre, edad, tipo);
    }
    @Override
    public String realizarAccion(){
        return "Crece alto y produce sombra";
    }
}
