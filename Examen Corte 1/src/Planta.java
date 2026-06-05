public abstract class
Planta extends SerVivo {
    private String tipo;

    public Planta(String nombre, int edad, String tipo) {
        super(nombre, edad);
         this.tipo = tipo;
    }

    @Override
    public abstract String realizarAccion();
}