public class Suculenta extends Planta{
public Suculenta (String nombre, int edad, String tipo){
    super(nombre, edad, tipo);
}
@Override
    public String realizarAccion(){
    return "Almacena agua para sobrevivir";
}
}
