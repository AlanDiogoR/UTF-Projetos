// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class Pessoa {

    private String nome;
    private int idade;

    // Construtor default: usa this(...) para reaproveitar o construtor sobrecarregado
    public Pessoa() {
        this("Sem nome", 0);
    }

    // this.nome indica o atributo do objeto; nome (sem this) e o parametro
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // this tambem pode ser passado como argumento: o proprio objeto se entrega a outro metodo
    public void apresentar(Leitura leitura) {
        leitura.impDados(this);
    }

    public void printDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }
}
