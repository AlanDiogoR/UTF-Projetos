// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

// Classe generica (generalizacao): reune o que Carro e Moto tem em comum
public class Veiculo {

    // private: so a propria classe acessa; o resto do sistema usa get/set
    private String placa;
    private int velocMax;

    // protected: visivel para as classes-filhas (e para o mesmo pacote)
    protected int qtdRodas;

    // public: qualquer classe pode acessar
    public static final int VELOC_LIMITE = 250;

    public Veiculo() {
        this.placa = "";
        this.velocMax = 0;
        this.qtdRodas = 0;
    }

    public Veiculo(String placa, int velocMax, int qtdRodas) {
        this.placa = placa;
        setVelocMax(velocMax);
        this.qtdRodas = qtdRodas;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getVelocMax() {
        return velocMax;
    }

    // O set protege o atributo: valores fora do limite nao entram no objeto
    public void setVelocMax(int velocMax) {
        if (velocMax < 0 || velocMax > VELOC_LIMITE) {
            System.out.println("Velocidade invalida, usando 100 Km/h");
            this.velocMax = 100;
        } else {
            this.velocMax = velocMax;
        }
    }

    public int getQtdRodas() {
        return qtdRodas;
    }

    // Metodo que sera sobrescrito pelas classes-filhas
    public String descrever() {
        return "Veiculo placa " + placa + ", " + qtdRodas + " rodas, ate " + velocMax + " Km/h";
    }

    // Sobrecarga: mesmo nome, assinaturas diferentes
    public double calcTempo(int distanciaKm) {
        return (double) distanciaKm / velocMax;
    }

    public double calcTempo(double distanciaKm) {
        return distanciaKm / velocMax;
    }

    public double calcTempo(int distanciaKm, int paradasMin) {
        return calcTempo(distanciaKm) + paradasMin / 60.0;
    }
}
