// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

// Entidade que representa uma vaga do patio
public class Vaga {

    private int numero;
    private String tipoVaga;
    private boolean ocupada;

    public Vaga() {
        this.numero = 0;
        this.tipoVaga = "";
        this.ocupada = false;
    }

    //Sobrecarga
    public Vaga(int numero, String tipoVaga) {
        this();
        this.numero = numero;
        this.tipoVaga = tipoVaga;
        this.ocupada = false;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipoVaga() {
        return tipoVaga;
    }

    public void setTipoVaga(String tipoVaga) {
        this.tipoVaga = tipoVaga;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }

    @Override

    //Sobrescrita
    public String toString() {
        return "Vaga " + getNumero() + " | Tipo: " + getTipoVaga() + " | " + (isOcupada() ? "OCUPADA" : "LIVRE");
    }
}
