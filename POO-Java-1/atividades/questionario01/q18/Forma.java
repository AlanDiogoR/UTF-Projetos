// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

// Classe abstrata: nao pode ser instanciada, serve de modelo para as filhas
public abstract class Forma {

    // Atributo final: recebe valor uma unica vez (aqui, no construtor)
    private final String nome;

    public Forma(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // Metodo abstrato: so a assinatura; cada filha e obrigada a implementar
    public abstract double area();

    // Metodo final: as filhas herdam, mas nao podem sobrescrever
    public final void printDados() {
        System.out.printf("%s -> area = %.2f%n", nome, area());
    }
}
