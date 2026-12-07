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

// Consulta individual: mostra os dados de um unico veiculo.
public class FormConsultaVeiculo extends JFrame {

    private static FormConsultaVeiculo instancia;
    private JComboBox<String> comboPlaca;
    private JTextArea txtDetalhe;

    private FormConsultaVeiculo() {
        setTitle("Consulta de veiculo");
        setSize(560, 320);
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
    public static FormConsultaVeiculo getInstancia() {
        if (instancia == null) {
            instancia = new FormConsultaVeiculo();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private void montarTela() {
        JPanel topo = new JPanel(new BorderLayout());
        topo.add(new JLabel("Placa:"), BorderLayout.WEST);
        comboPlaca = new JComboBox<String>();
        comboPlaca.addActionListener(e -> mostrar());
        topo.add(comboPlaca, BorderLayout.CENTER);
        txtDetalhe = new JTextArea();
        txtDetalhe.setEditable(false);
        txtDetalhe.setLineWrap(true);
        txtDetalhe.setWrapStyleWord(true);
        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(txtDetalhe), BorderLayout.CENTER);
    }

    private void mostrar() {
        String placa = (String) comboPlaca.getSelectedItem();
        if (placa == null) {
            txtDetalhe.setText("Nenhum veiculo cadastrado.");
            return;
        }
        try {
            Veiculo v = BDVeiculo.getInstancia().consultar(placa);
            String telefone = v.getProprietario().getTelefone(); //Reflexividade
            txtDetalhe.setText(v.toString() + "\nTelefone do proprietario: " + telefone);
        } catch (PlacaInvalidaException ex) {
            txtDetalhe.setText(ex.getMessage());
        }
    }

    private void atualizar() {
        comboPlaca.removeAllItems();
        for (Veiculo v : BDVeiculo.getInstancia().listar()) {
            comboPlaca.addItem(v.getPlaca());
        }
        mostrar();
    }
}
