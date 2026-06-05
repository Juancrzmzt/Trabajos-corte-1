public class Arbusto extends Planta {
    public Arbusto(String nombre, int edad, String tipo) {
        super(nombre, edad, tipo);
    }
    @Override
    public String realizarAccion(){
        return "Crece con varios tallos";
    }
}
