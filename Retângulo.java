public class Retângulo {
    double base;
    double altura;
    double area;
    double perimetro;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
        calcularArea();
        calcularPerimetro();
    }

    void calcularArea() {
        this.area = base * altura;
    }

    void calcularPerimetro() {
        this.perimetro = 2 * (base + altura);
    }

    void imprimir() {
        System.out.println("=== Retângulo ===");
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + area);
        System.out.println("Perímetro: " + perimetro);
    }
}