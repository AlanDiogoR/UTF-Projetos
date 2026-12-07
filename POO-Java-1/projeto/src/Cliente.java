// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

// Entidade que representa o dono do veiculo
public class Cliente {

    private String nome;
    private String telefone;

    public Cliente() {
        this.nome = "";
        this.telefone = "";
    }

    //Sobrecarga
    public Cliente(String nome, String telefone) {
        this();
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override

    //Sobrescrita
    public String toString() {
        return "Cliente: " + getNome() + " | Telefone: " + getTelefone();
    }
}
