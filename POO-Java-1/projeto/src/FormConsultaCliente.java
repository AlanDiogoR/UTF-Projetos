// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

// Consulta individual: mostra os dados de um unico cliente.
public class FormConsultaCliente extends JFrame {

    private static FormConsultaCliente instancia;
    private JComboBox<String> comboNome;
    private JTextArea txtDetalhe;

    private FormConsultaCliente() {
        setTitle("Consulta de cliente");
        setSize(520, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                instancia = null;
            }
        });
        montarTela();
        atualizar();
    }

    //MÉTODO SINGLETON
    public static FormConsultaCliente getInstancia() {
        if (instancia == null) {
            instancia = new FormConsultaCliente();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private void montarTela() {
        JPanel topo = new JPanel(new BorderLayout());
        topo.add(new JLabel("Cliente:"), BorderLayout.WEST);
        comboNome = new JComboBox<String>();
        comboNome.addActionListener(e -> mostrar());
        topo.add(comboNome, BorderLayout.CENTER);
        txtDetalhe = new JTextArea();
        txtDetalhe.setEditable(false);
        txtDetalhe.setLineWrap(true);
        txtDetalhe.setWrapStyleWord(true);
        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(txtDetalhe), BorderLayout.CENTER);
    }

    private void mostrar() {
        String nome = (String) comboNome.getSelectedItem();
        if (nome == null) {
            txtDetalhe.setText("Nenhum cliente cadastrado.");
            return;
        }
        Cliente cliente = BDCliente.getInstancia().consultar(nome);
        if (cliente == null) {
            txtDetalhe.setText("Cliente nao encontrado.");
            return;
        }
        StringBuilder texto = new StringBuilder();
        texto.append("Nome: ").append(cliente.getNome()).append("\n");
        texto.append("Telefone: ").append(cliente.getTelefone()).append("\n\n");
        texto.append("Veiculos:\n");
        boolean achou = false;
        for (Veiculo v : BDVeiculo.getInstancia().listar()) {
            if (v.getProprietario() == cliente) {
                achou = true;
                texto.append("- ").append(v.getPlaca()).append(" | ").append(v.getModelo()).append("\n");
            }
        }
        if (!achou) {
            texto.append("Nenhum veiculo deste cliente.\n");
        }
        txtDetalhe.setText(texto.toString());
    }

    private void atualizar() {
        comboNome.removeAllItems();
        for (Cliente c : BDCliente.getInstancia().listar()) {
            comboNome.addItem(c.getNome());
        }
        mostrar();
    }
}
