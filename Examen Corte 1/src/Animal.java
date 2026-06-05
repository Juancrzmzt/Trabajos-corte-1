public abstract class Animal extends SerVivo {
    private String tipo;

    public Animal(String nombre, int edad, String tipo ) {
        super(nombre, edad);
        this.tipo = tipo;
    }

    @Override
    public abstract String realizarAccion();
}