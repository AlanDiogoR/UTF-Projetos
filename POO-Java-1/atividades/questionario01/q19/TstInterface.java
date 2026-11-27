// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class TstInterface {

    public static void main(String[] args) {
        // A variavel e do tipo da interface; o objeto pode ser de qualquer classe que a implemente
        Imprimivel[] itens = { new Carro("ABC1D23"), new Moto("MOT0A12") };
        for (Imprimivel i : itens) {
            i.printDados();
        }

        Tarifavel t = new Carro("XYZ9K87");
        System.out.println("Tarifa de 5h via interface Tarifavel: R$ " + t.calcTarifa(5));
    }
}
