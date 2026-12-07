// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

// Carro: R$ 6,00 por hora (ou fracao), diaria R$ 40,00. SUV paga R$ 1,00 a mais por hora
public class Carro extends Veiculo implements Tarifavel {

    private int numPortas;
    private String tipoCarroceria;

    public Carro() {
        super();
        this.numPortas = 0;
        this.tipoCarroceria = "";
    }

    //Sobrecarga
    public Carro(String placa, String modelo, String cor, Cliente proprietario, int numPortas, String tipoCarroceria) {
        super(placa, modelo, cor, proprietario);
        this.numPortas = numPortas;
        this.tipoCarroceria = tipoCarroceria;
    }

    public int getNumPortas() {
        return numPortas;
    }

    public void setNumPortas(int numPortas) {
        this.numPortas = numPortas;
    }

    public String getTipoCarroceria() {
        return tipoCarroceria;
    }

    public void setTipoCarroceria(String tipoCarroceria) {
        this.tipoCarroceria = tipoCarroceria;
    }

    @Override

    //Sobrescrita
    public String getTipoVaga() {
        return "CARRO";
    }

    @Override

    //Sobrescrita
    public double calcularTarifa(int minutos) {
        if (minutos <= TOLERANCIA_MINUTOS) {
            return 0;
        }
        int horas = (minutos + 59) / 60;
        double valorHora = 6.0;
        if (getTipoCarroceria() != null && getTipoCarroceria().equalsIgnoreCase("SUV")) {
            valorHora = 7.0;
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
        return dias * 40.0;
    }

    @Override

    //Sobrescrita
    public String toString() {
        return "[Carro] " + super.toString() + " | Portas: " + getNumPortas()
                + " | Carroceria: " + getTipoCarroceria();
    }
}
