public class Main {
    public static void main(String[] args) {

        // 1. Creamos un Rectángulo (Base: 5.0, Altura: 10.0)
        Rectangulo miRectangulo = new Rectangulo(5.0, 10.0);

        // 2. Creamos un Círculo (Radio: 3.0)
        Circulo miCirculo = new Circulo(3.0);

        // 3. Creamos un Triángulo (Base: 4.0, Altura: 3.0, Lado1: 4.0, Lado2: 3.0, Lado3: 5.0)
        Triangulo miTriangulo = new Triangulo(4.0, 3.0, 4.0, 3.0, 5.0);

        // --- IMPRIMIR LOS RESULTADOS ---
        System.out.println("=== PRUEBA DE RECTÁNGULO ===");
        System.out.println("Área: " + miRectangulo.calcularArea());
        System.out.println("Perímetro: " + miRectangulo.calcularPerimetro());

        System.out.println("\n=== PRUEBA DE CÍRCULO ===");
        System.out.println("Área: " + miCirculo.calcularArea());
        System.out.println("Perímetro: " + miCirculo.calcularPerimetro());

        System.out.println("\n=== PRUEBA DE TRIÁNGULO ===");
        System.out.println("Área: " + miTriangulo.calcularArea());
        System.out.println("Perímetro: " + miTriangulo.calcularPerimetro());
    }
}