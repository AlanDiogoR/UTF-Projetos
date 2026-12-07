// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Entidade que guarda a entrada e a saida de um veiculo
public class Ticket {

    private int codigo;
    private Veiculo veiculo;
    private Vaga vaga;
    private LocalDateTime entrada;
    private LocalDateTime saida;
    private double valor;

    public Ticket() {
        this.codigo = 0;
        this.veiculo = null;
        this.vaga = new Vaga();
        this.entrada = null;
        this.saida = null;
        this.valor = 0.0;
    }

    //Sobrecarga
    public Ticket(int codigo, Veiculo veiculo, Vaga vaga, LocalDateTime entrada) {
        this();
        this.codigo = codigo;
        this.veiculo = veiculo;
        this.vaga = vaga;
        this.entrada = entrada;
        this.saida = null;
        this.valor = 0.0;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public Vaga getVaga() {
        return vaga;
    }

    public void setVaga(Vaga vaga) {
        this.vaga = vaga;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public void setEntrada(LocalDateTime entrada) {
        this.entrada = entrada;
    }

    public LocalDateTime getSaida() {
        return saida;
    }

    public void setSaida(LocalDateTime saida) {
        this.saida = saida;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override

    //Sobrescrita
    public String toString() {
        if (getVeiculo() == null || getVaga() == null || getEntrada() == null) {
            return "Ticket " + getCodigo();
        }
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String textoSaida = "em aberto";
        if (getSaida() != null) {
            textoSaida = getSaida().format(f) + " | Valor: R$ " + String.format("%.2f", getValor());
        }
        String placa = getVeiculo().getPlaca(); //Reflexividade
        int numeroVaga = getVaga().getNumero(); //Reflexividade
        return "Ticket " + getCodigo() + " | Placa: " + placa
                + " | Vaga: " + numeroVaga
                + " | Entrada: " + getEntrada().format(f) + " | Saida: " + textoSaida;
    }
}
