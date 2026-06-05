public class Mamifero extends Animal{
    public Mamifero(String nombre,int edad, String tipo){
        super(nombre, edad, tipo);
    }
    @Override
    public String realizarAccion(){
        return "Alimenta a sus crias";
    }
}
