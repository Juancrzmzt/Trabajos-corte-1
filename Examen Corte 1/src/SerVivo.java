public abstract class SerVivo {
    private String nombre;
    private int edad;

    public SerVivo(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public abstract String realizarAccion();

     public String getNombre() { return nombre; }
     public int getEdad() { return edad; }
}