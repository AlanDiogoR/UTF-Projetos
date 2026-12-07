// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

// Caminhonete: R$ 8,00 por hora (ou fracao), diaria R$ 55,00.
// Carga acima de 1000 kg paga R$ 2,00 a mais por hora; cabine dupla paga R$ 10,00 a mais na diaria
public class Caminhonete extends Veiculo implements Tarifavel {

    private double capacidadeCargaKg;
    private boolean cabineDupla;

    public Caminhonete() {
        super();
        this.capacidadeCargaKg = 0.0;
        this.cabineDupla = false;
    }

    //Sobrecarga
    public Caminhonete(String placa, String modelo, String cor, Cliente proprietario,
            double capacidadeCargaKg, boolean cabineDupla) {
        super(placa, modelo, cor, proprietario);
        this.capacidadeCargaKg = capacidadeCargaKg;
        this.cabineDupla = cabineDupla;
    }

    public double getCapacidadeCargaKg() {
        return capacidadeCargaKg;
    }

    public void setCapacidadeCargaKg(double capacidadeCargaKg) {
        this.capacidadeCargaKg = capacidadeCargaKg;
    }

    public boolean isCabineDupla() {
        return cabineDupla;
    }

    public void setCabineDupla(boolean cabineDupla) {
        this.cabineDupla = cabineDupla;
    }

    @Override

    //Sobrescrita
    public String getTipoVaga() {
        return "CAMINHONETE";
    }

    @Override

    //Sobrescrita
    public double calcularTarifa(int minutos) {
        if (minutos <= TOLERANCIA_MINUTOS) {
            return 0;
        }
        int horas = (minutos + 59) / 60;
        double valorHora = 8.0;
        if (getCapacidadeCargaKg() > 1000) {
            valorHora = 10.0;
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
        double valorDiaria = 55.0;
        if (isCabineDupla()) {
            valorDiaria = 65.0;
        }
        return dias * valorDiaria;
    }

    @Override

    //Sobrescrita
    public String toString() {
        return "[Caminhonete] " + super.toString() + " | Carga: " + getCapacidadeCargaKg()
                + " kg | Cabine dupla: " + (isCabineDupla() ? "sim" : "nao");
    }
}
