// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

// Especializacao de Veiculo: herda o comum e acrescenta as cilindradas
public class Moto extends Veiculo {

    private int cilindradas;

    public Moto() {
        super();
        this.qtdRodas = 2;
        this.cilindradas = 0;
    }

    public Moto(String placa, int velocMax, int cilindradas) {
        super(placa, velocMax, 2);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    @Override
    public String descrever() {
        return "Moto -> " + super.descrever() + ", " + cilindradas + " cc";
    }
}
