// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

// Excecao lancada quando nao existe vaga livre do tipo do veiculo
public class VagaIndisponivelException extends Exception {

    public VagaIndisponivelException() {
        this("Nao ha vaga livre para este tipo de veiculo.");
    }

    //Sobrecarga
    public VagaIndisponivelException(String mensagem) {
        super(mensagem);
    }
}
