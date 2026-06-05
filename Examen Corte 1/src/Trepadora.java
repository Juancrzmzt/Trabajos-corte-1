public class Trepadora extends Planta{
    public Trepadora (String nombre, int edad, String tipo){
        super(nombre, edad, tipo);
    }
    @Override
    public String realizarAccion(){
        return "Crece apoyandose en otras superficies";
    }
}
