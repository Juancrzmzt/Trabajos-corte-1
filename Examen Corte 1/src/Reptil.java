public class Reptil extends Animal {
    public Reptil(String nombre, int edad,String tipo){
        super(nombre, edad, tipo);
    }
    @Override
    public String realizarAccion(){
        return "Se alimenta de pequeños animales";
    }
}
