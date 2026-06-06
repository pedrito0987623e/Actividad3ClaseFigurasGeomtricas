public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        super();
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        // Fórmula: Pi * Radio al cuadrado
        return Math.PI * this.radio * this.radio;
    }

    @Override
    public double calcularPerimetro() {
        // Fórmula: 2 * Pi * Radio
        return 2 * Math.PI * this.radio;
    }

    public double getRadio() { return radio; }
    public void setRadio(double radio) { this.radio = radio; }
}