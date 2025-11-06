public class Quadrado {
    //Toda* classe terá atributos e métodos
    //Atributos são as caracteristicas (variáveis)
    //Métodos são as ações (funções)
    //Classificamos esses métodos de acordo com
    //as suas caracteristicas:
    //Métodos Construtor: Quando for instanciado um novo objeto, ele será 'constriído' conforme
    //definido no métodos construtor (imagine esse método como a 'fabrica' da csua classe)
    //Métodos get e set:
    //get (pegar) -> utilizando para ver qual o valor atual do atributo.
    //set (colocar) -> insere/altera o valor do atributo
    //Métodos 'próprios': Métodos que criamos para dar mais ações para a nossa classe.

    //Atributos da classe quadrado:]
    double lado;
    double area;
    double perímetro;

    //métodos
    //método construtor:
    public Quadrado(double lado){
        this.lado = lado;
    }
    //métodos próprios
    //Calcular separdo
    public double CalcularArea(){
        this.area = this.lado * this.lado;
    }
    
    public void CalcularPerimetro(){
        this.perímetro = this.lado * 4;
    }

    public void imprimir(){
        System.out.println("Lado: " + this.lado);
        System.out.println("Área: " + this.area);
        System.out.println("Perímentro: " + this.perímetro);
    }
}
