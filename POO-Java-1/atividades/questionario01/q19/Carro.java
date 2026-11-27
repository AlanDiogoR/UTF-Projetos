// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

// Uma classe pode implementar varias interfaces (Java nao tem heranca multipla de classes)
public class Carro implements Tarifavel, Imprimivel {

    private String placa;

    public Carro(String placa) {
        this.placa = placa;
    }

    @Override
    public double calcTarifa(int horas) {
        return TAXA_FIXA + horas * 8.0;
    }

    @Override
    public void printDados() {
        System.out.println("Carro " + placa + " | 3h = R$ " + calcTarifa(3));
    }
}
