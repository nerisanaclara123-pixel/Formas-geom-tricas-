public class Cículo {
    double raio;
    double area;
    double perimetro;

    public Circulo(double raio) {
        this.raio = raio;
        calcularArea();
        calcularPerimetro();
    }

    void calcularArea() {
        this.area = Math.PI * Math.pow(raio, 2);
    }

    void calcularPerimetro() {
        this.perimetro = 2 * Math.PI * raio;
    }

    void imprimir() {
        System.out.println("=== Círculo ===");
        System.out.println("Raio: " + raio);
        System.out.println("Área: " + String.format("%.2f", area));
        System.out.println("Perímetro: " + String.format("%.2f", perimetro));
    }
}