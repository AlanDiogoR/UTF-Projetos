// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

// Moto: R$ 3,00 por hora (ou fracao), diaria R$ 18,00. Moto com bau paga R$ 0,50 a mais por hora
public class Moto extends Veiculo implements Tarifavel {

    private int cilindradas;
    private boolean temBau;

    public Moto() {
        super();
        this.cilindradas = 0;
        this.temBau = false;
    }

    //Sobrecarga
    public Moto(String placa, String modelo, String cor, Cliente proprietario, int cilindradas, boolean temBau) {
        super(placa, modelo, cor, proprietario);
        this.cilindradas = cilindradas;
        this.temBau = temBau;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public boolean isTemBau() {
        return temBau;
    }

    public void setTemBau(boolean temBau) {
        this.temBau = temBau;
    }

    @Override

    //Sobrescrita
    public String getTipoVaga() {
        return "MOTO";
    }

    @Override

    //Sobrescrita
    public double calcularTarifa(int minutos) {
        if (minutos <= TOLERANCIA_MINUTOS) {
            return 0;
        }
        int horas = (minutos + 59) / 60;
        double valorHora = 3.0;
        if (isTemBau()) {
            valorHora = 3.5;
        }
        return horas * valorHora;
    }

    @Override

    //Sobrecarga
    public double calcularTarifa(int minutos, boolean diaria) {
        if (!diaria) {
            return calcularTarifa(minutos);
        }
        if (minutos <= TOLERANCIA_MINUTOS) {
            return 0;
        }
        int dias = (minutos + 1439) / 1440;
        return dias * 18.0;
    }

    @Override

    //Sobrescrita
    public String toString() {
        return "[Moto] " + super.toString() + " | Cilindradas: " + getCilindradas()
                + " | Bau: " + (isTemBau() ? "sim" : "nao");
    }
}
