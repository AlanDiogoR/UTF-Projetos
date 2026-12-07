// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

// Excecao lancada quando a placa esta vazia, repetida ou nao esta cadastrada
public class PlacaInvalidaException extends Exception {

    public PlacaInvalidaException() {
        super("Placa invalida: vazia, repetida ou nao cadastrada.");
    }

    //Sobrecarga
    public PlacaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
