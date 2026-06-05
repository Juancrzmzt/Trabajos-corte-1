class Triangulo extends Figura {
    private double lado1, lado2, lado3;
    private double base, altura;

    public Triangulo(String nombre, double l1, double l2, double l3, double b, double h) {
        super(nombre);
        this.lado1 = l1;
        this.lado2 = l2;
        this.lado3 = l3;
        this.base = b;
        this.altura = h;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}