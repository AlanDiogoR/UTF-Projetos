// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

// Cadastro de vagas. A tabela mostra as vagas ja gravadas.
public class FormCadastroVaga extends JFrame {

    private static FormCadastroVaga instancia;
    private JTextField txtNumero;
    private JComboBox<String> comboTipo;
    private JTable tabela;
    private DefaultTableModel modelo;
    private Vaga selecionada;

    private FormCadastroVaga() {
        setTitle("Cadastro de vaga");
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
        atualizarTabela();
    }

    //MÉTODO SINGLETON
    public static FormCadastroVaga getInstancia() {
        if (instancia == null) {
            instancia = new FormCadastroVaga();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizarTabela();
        return instancia;
    }

    private void montarTela() {
        JPanel campos = new JPanel(new GridLayout(2, 2, 8, 8));
        campos.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        campos.add(new JLabel("Numero da vaga (int):"));
        txtNumero = new JTextField();
        campos.add(txtNumero);
        campos.add(new JLabel("Tipo da vaga:"));
        comboTipo = new JComboBox<String>(new String[]{"CARRO", "MOTO", "CAMINHONETE"});
        campos.add(comboTipo);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnIncluir = new JButton("Incluir");
        btnIncluir.addActionListener(e -> incluir());
        JButton btnAlterar = new JButton("Alterar");
        btnAlterar.addActionListener(e -> alterar());
        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.addActionListener(e -> excluir());
        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.addActionListener(e -> limpar());
        botoes.add(btnIncluir);
        botoes.add(btnAlterar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);

        modelo = new DefaultTableModel(new String[]{"Numero", "Tipo", "Situacao"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modelo);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getSelectionModel().addListSelectionListener(e -> selecionarLinha(e.getValueIsAdjusting()));

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(campos, BorderLayout.CENTER);
        norte.add(botoes, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    private void selecionarLinha(boolean ajustando) {
        if (ajustando || tabela.getSelectedRow() < 0) {
            return;
        }
        int numero = Integer.parseInt(String.valueOf(modelo.getValueAt(tabela.getSelectedRow(), 0)));
        selecionada = BDVaga.getInstancia().consultar(numero);
        if (selecionada != null) {
            txtNumero.setText(String.valueOf(selecionada.getNumero()));
            comboTipo.setSelectedItem(selecionada.getTipoVaga());
        }
    }

    private void incluir() {
        int numero = lerNumero();
        if (numero < 0) {
            return;
        }
        Vaga vaga = new Vaga(numero, String.valueOf(comboTipo.getSelectedItem()));
        if (!BDVaga.getInstancia().inserir(vaga)) {
            JOptionPane.showMessageDialog(this, "Ja existe uma vaga com esse numero.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Vaga cadastrada.");
        limpar();
        atualizarTabela();
    }

    private void alterar() {
        if (selecionada == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma vaga na tabela.");
            return;
        }
        int numero = lerNumero();
        if (numero < 0) {
            return;
        }
        if (!BDVaga.getInstancia().alterar(selecionada, numero, String.valueOf(comboTipo.getSelectedItem()))) {
            JOptionPane.showMessageDialog(this, "Numero repetido ou vaga ocupada com troca de tipo.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Vaga alterada.");
        limpar();
        atualizarTabela();
    }

    private void excluir() {
        if (selecionada == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma vaga na tabela.");
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this, "Excluir esta vaga?", "Excluir", JOptionPane.YES_NO_OPTION);
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }
        if (!BDVaga.getInstancia().excluir(selecionada)) {
            JOptionPane.showMessageDialog(this, "A vaga esta ocupada.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Vaga excluida.");
        limpar();
        atualizarTabela();
    }

    private int lerNumero() {
        try {
            int numero = Integer.parseInt(txtNumero.getText().trim());
            if (numero <= 0) {
                JOptionPane.showMessageDialog(this, "O numero da vaga deve ser maior que zero.");
                return -1;
            }
            return numero;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Numero da vaga deve ser inteiro.");
            return -1;
        }
    }

    private void limpar() {
        selecionada = null;
        txtNumero.setText("");
        tabela.clearSelection();
    }

    private void atualizarTabela() {
        modelo.setRowCount(0);
        for (Vaga v : BDVaga.getInstancia().listar()) {
            modelo.addRow(new Object[]{v.getNumero(), v.getTipoVaga(), v.isOcupada() ? "OCUPADA" : "LIVRE"});
        }
    }
}
