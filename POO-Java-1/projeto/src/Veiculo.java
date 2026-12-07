// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Classe mae dos veiculos (Carro, Moto e Caminhonete sao um tipo de Veiculo)
public abstract class Veiculo {

    private String placa;
    private String modelo;
    private String cor;
    private LocalDateTime horaEntrada;
    private Cliente proprietario;

    public Veiculo() {
        this.placa = "";
        this.modelo = "";
        this.cor = "";
        this.horaEntrada = null;
        this.proprietario = new Cliente();
    }

    //Sobrecarga
    public Veiculo(String placa, String modelo, String cor, Cliente proprietario) {
        this();
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
        this.horaEntrada = null;
        if (proprietario != null) {
            this.proprietario = proprietario;
        }
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalDateTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public Cliente getProprietario() {
        return proprietario;
    }

    public void setProprietario(Cliente proprietario) {
        this.proprietario = proprietario;
    }

    // cada filha diz qual tipo de vaga ela precisa
    public abstract String getTipoVaga();

    @Override

    //Sobrescrita
    public String toString() {
        String entrada = "fora do patio";
        if (getHoraEntrada() != null) {
            entrada = getHoraEntrada().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        }
        String dono = getProprietario().getNome(); //Reflexividade
        return "Placa: " + getPlaca() + " | Modelo: " + getModelo() + " | Cor: " + getCor()
                + " | Dono: " + dono + " | Entrada: " + entrada;
    }
}
