// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class Conta {

    private int numero;
    private String titular;
    private double saldo;

    // Construtor default: inicializa de acordo com o tipo de cada atributo
    public Conta() {
        System.out.println("Construtor DEFAULT de Conta");
        this.numero = 0;
        this.titular = "";
        this.saldo = 0.0;
    }

    // Construtor sobrecarregado: o objeto ja nasce com numero e titular validos
    public Conta(int numero, String titular) {
        System.out.println("Construtor SOBREC1 de Conta");
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public Conta(int numero, String titular, double saldoInicial) {
        this(numero, titular);
        System.out.println("Construtor SOBREC2 de Conta");
        if (saldoInicial > 0) {
            this.saldo = saldoInicial;
        }
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public void printDados() {
        System.out.println("Conta: " + numero + " | Titular: " + titular + " | Saldo: R$ " + saldo);
    }
}
