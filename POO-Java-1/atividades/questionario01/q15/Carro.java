// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

// Especializacao de Veiculo: herda placa, velocidade e rodas e acrescenta portas
public class Carro extends Veiculo {

    private int qtdPortas;

    public Carro() {
        super();
        this.qtdRodas = 4;
        this.qtdPortas = 0;
    }

    public Carro(String placa, int velocMax, int qtdPortas) {
        super(placa, velocMax, 4);
        this.qtdPortas = qtdPortas;
    }

    public int getQtdPortas() {
        return qtdPortas;
    }

    public void setQtdPortas(int qtdPortas) {
        this.qtdPortas = qtdPortas;
    }

    // Sobrescrita: mesma assinatura da classe-mae, comportamento proprio
    @Override
    public String descrever() {
        return "Carro -> " + super.descrever() + ", " + qtdPortas + " portas";
    }
}
