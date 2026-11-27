// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class TstThisSuper {

    public static void main(String[] args) {
        Leitura leitura = new Leitura();

        System.out.println("===== PESSOA (construtor default com this(...)) =====");
        Pessoa p = new Pessoa();
        p.apresentar(leitura);

        System.out.println();
        System.out.println("===== ALUNO (construtor com super(...) e super.printDados()) =====");
        Aluno a = new Aluno("Alan", 20, 2809311, "Engenharia de Software");
        a.apresentar(leitura);
    }
}
