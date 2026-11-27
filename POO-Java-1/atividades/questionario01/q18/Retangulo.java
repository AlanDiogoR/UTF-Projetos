// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class Retangulo extends Forma {

    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        super("Retangulo");
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }
}
