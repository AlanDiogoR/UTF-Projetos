// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class Aluno extends Pessoa {

    private int ra;
    private String curso;

    public Aluno() {
        super();
        this.ra = 0;
        this.curso = "";
    }

    // super(...) chama o construtor da classe-mae e precisa ser a primeira instrucao
    public Aluno(String nome, int idade, int ra, String curso) {
        super(nome, idade);
        this.ra = ra;
        this.curso = curso;
    }

    public int getRa() {
        return ra;
    }

    public void setRa(int ra) {
        this.ra = ra;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    // super.printDados() executa a versao da classe-mae e depois completa com os dados do Aluno
    @Override
    public void printDados() {
        super.printDados();
        System.out.println("RA: " + this.ra);
        System.out.println("Curso: " + this.curso);
    }
}
