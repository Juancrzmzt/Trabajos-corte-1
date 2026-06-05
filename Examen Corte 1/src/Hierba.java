public class Hierba extends Planta {
    public Hierba(String nombre, int edad, String tipo) {
        super(nombre,edad,tipo);
    }
    @Override
    public String realizarAccion(){
        return "Crece rapidamente y es pequeña";
    }
}
