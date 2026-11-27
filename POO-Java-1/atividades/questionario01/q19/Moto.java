// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class Moto implements Tarifavel, Imprimivel {

    private String placa;

    public Moto(String placa) {
        this.placa = placa;
    }

    @Override
    public double calcTarifa(int horas) {
        return TAXA_FIXA + horas * 4.0;
    }

    @Override
    public void printDados() {
        System.out.println("Moto " + placa + " | 3h = R$ " + calcTarifa(3));
    }
}
