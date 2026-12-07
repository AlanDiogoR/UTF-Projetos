// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.util.ArrayList;

// Banco em memoria dos clientes. Separado dos formularios.
public class BDCliente {

    private static BDCliente instancia;
    private ArrayList<Cliente> clientes;

    private BDCliente() {
        clientes = new ArrayList<Cliente>();
    }

    //MÉTODO SINGLETON
    public static BDCliente getInstancia() {
        if (instancia == null) {
            instancia = new BDCliente();
        }
        return instancia;
    }

    public void inserir(Cliente cliente) {
        clientes.add(cliente);
    }

    public Cliente consultar(String nome) {
        if (nome == null) {
            return null;
        }
        for (Cliente c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome.trim())) {
                return c;
            }
        }
        return null;
    }

    public void alterar(Cliente cliente, String nome, String telefone) {
        cliente.setNome(nome);
        cliente.setTelefone(telefone);
    }

    public boolean excluir(Cliente cliente) {
        for (Veiculo v : BDVeiculo.getInstancia().listar()) {
            if (v.getProprietario() == cliente) {
                return false;
            }
        }
        return clientes.remove(cliente);
    }

    public ArrayList<Cliente> listar() {
        return clientes;
    }
}
