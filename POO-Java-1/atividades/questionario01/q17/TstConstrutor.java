// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class TstConstrutor {

    public static void main(String[] args) {
        System.out.println("===== new Conta() =====");
        Conta c1 = new Conta();
        c1.printDados();

        System.out.println();
        System.out.println("===== new Conta(101, \"Alan\") =====");
        Conta c2 = new Conta(101, "Alan");
        c2.printDados();

        System.out.println();
        System.out.println("===== new Conta(102, \"Diogo\", 500.0) =====");
        Conta c3 = new Conta(102, "Diogo", 500.0);
        c3.depositar(250.0);
        c3.printDados();
    }
}
