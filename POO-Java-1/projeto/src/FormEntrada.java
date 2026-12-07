// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// Entrada do veiculo na vaga. Lista os veiculos para o usuario escolher.
public class FormEntrada extends JFrame {

    private static FormEntrada instancia;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private JComboBox<String> comboPlaca;
    private JList<String> listaVeiculos;
    private DefaultListModel<String> modeloLista;
    private JTextField txtData;
    private JLabel lblDetalhe;

    private FormEntrada() {
        setTitle("Registrar entrada");
        setSize(640, 460);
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
    public static FormEntrada getInstancia() {
        if (instancia == null) {
            instancia = new FormEntrada();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private void montarTela() {
        JPanel campos = new JPanel(new GridLayout(3, 2, 8, 8));
        campos.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        campos.add(new JLabel("Veiculo (placa):"));
        comboPlaca = new JComboBox<String>();
        comboPlaca.addActionListener(e -> mostrarDetalhe());
        campos.add(comboPlaca);
        campos.add(new JLabel("Data/hora de entrada (dd/mm/aaaa hh:mm):"));
        txtData = new JTextField();
        campos.add(txtData);
        campos.add(new JLabel("Proprietario:"));
        lblDetalhe = new JLabel("-");
        campos.add(lblDetalhe);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRegistrar = new JButton("Registrar entrada");
        btnRegistrar.addActionListener(e -> registrar());
        botoes.add(btnRegistrar);

        modeloLista = new DefaultListModel<String>();
        listaVeiculos = new JList<String>(modeloLista);
        listaVeiculos.addListSelectionListener(e -> escolherDaLista());

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(campos, BorderLayout.CENTER);
        norte.add(botoes, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);
        add(new JScrollPane(listaVeiculos), BorderLayout.CENTER);
    }

    private void registrar() {
        String placa = (String) comboPlaca.getSelectedItem();
        if (placa == null) {
            JOptionPane.showMessageDialog(this, "Nao ha veiculo cadastrado.");
            return;
        }
        Veiculo veiculo;
        try {
            veiculo = BDVeiculo.getInstancia().consultar(placa);
        } catch (PlacaInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return;
        }
        if (veiculo.getHoraEntrada() != null) {
            JOptionPane.showMessageDialog(this, "Este veiculo ja esta no patio.");
            return;
        }
        LocalDateTime entrada;
        try {
            entrada = LocalDateTime.parse(txtData.getText().trim(), FORMATO);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Data invalida. Use dd/mm/aaaa hh:mm.");
            return;
        }
        try {
            Ticket ticket = BDTicket.getInstancia().inserir(veiculo, entrada);
            int numero = ticket.getVaga().getNumero(); //Reflexividade
            String tipo = ticket.getVaga().getTipoVaga(); //Reflexividade
            JOptionPane.showMessageDialog(this, "Entrada registrada. Vaga " + numero + " (" + tipo + ") ocupada.");
        } catch (VagaIndisponivelException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
        atualizar();
    }

    private void escolherDaLista() {
        String item = listaVeiculos.getSelectedValue();
        if (item == null) {
            return;
        }
        String placa = item.split(" \\| ")[0];
        comboPlaca.setSelectedItem(placa);
    }

    private void mostrarDetalhe() {
        String placa = (String) comboPlaca.getSelectedItem();
        if (placa == null) {
            lblDetalhe.setText("-");
            return;
        }
        try {
            Veiculo v = BDVeiculo.getInstancia().consultar(placa);
            String nome = v.getProprietario().getNome(); //Reflexividade
            String telefone = v.getProprietario().getTelefone(); //Reflexividade
            lblDetalhe.setText(nome + " | " + telefone);
        } catch (PlacaInvalidaException ex) {
            lblDetalhe.setText("-");
        }
    }

    private void atualizar() {
        comboPlaca.removeAllItems();
        modeloLista.clear();
        for (Veiculo v : BDVeiculo.getInstancia().listar()) {
            comboPlaca.addItem(v.getPlaca());
            String nome = v.getProprietario().getNome(); //Reflexividade
            modeloLista.addElement(v.getPlaca() + " | " + v.getModelo() + " | " + nome);
        }
        txtData.setText(LocalDateTime.now().format(FORMATO));
        mostrarDetalhe();
    }
}
