// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

// Classe final: nenhuma outra classe pode estender Circulo
public final class Circulo extends Forma {

    // Constante: static + final
    public static final double PI = 3.14159;

    private double raio;

    public Circulo(double raio) {
        super("Circulo");
        this.raio = raio;
    }

    @Override
    public double area() {
        return PI * raio * raio;
    }
}
