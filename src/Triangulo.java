public class Triangulo extends Figura {
    private double base;
    private double altura;
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double base, double altura, double lado1, double lado2, double lado3) {
        super();
        this.base = base;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    @Override
    public double calcularArea() {
        // Fórmula: (Base * Altura) / 2
        return (this.base * this.altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        // Fórmula: Lado + Lado + Lado
        return this.lado1 + this.lado2 + this.lado3;
    }

    // Getters y Setters rápidos
    public double getBase() { return base; }
    public void setBase(double base) { this.base = base; }
    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
}