public class Rectangulo extends Figura {
    // Atributos privados
    private double base;
    private double altura;

    // Constructor para recibir los datos
    public Rectangulo(double base, double altura) {
        super(); // Llama al constructor de la clase Figura
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return this.base * this.altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (this.base + this.altura);
    }

    // Getters y Setters sencillos por si acaso
    public double getBase() { return base; }
    public void setBase(double base) { this.base = base; }
    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
}