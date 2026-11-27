// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class TstAbstFinal {

    public static void main(String[] args) {
        // Forma f = new Forma("X");            -> nao compila: Forma e abstrata
        // class Elipse extends Circulo {}      -> nao compila: Circulo e final
        // Circulo.PI = 3;                      -> nao compila: PI e final

        Forma[] formas = { new Retangulo(3, 4), new Circulo(2) };
        for (Forma f : formas) {
            f.printDados();
        }
    }
}
