// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

// Cadastro de clientes, com a tabela dos registros atuais.
public class FormCadastroCliente extends JFrame {

    private static FormCadastroCliente instancia;
    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTable tabela;
    private DefaultTableModel modelo;
    private Cliente selecionado;

    private FormCadastroCliente() {
        setTitle("Cadastro de cliente");
        setSize(640, 480);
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
    public static FormCadastroCliente getInstancia() {
        if (instancia == null) {
            instancia = new FormCadastroCliente();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizarTabela();
        return instancia;
    }

    private void montarTela() {
        JPanel campos = new JPanel(new GridLayout(2, 2, 8, 8));
        campos.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        campos.add(new JLabel("Nome (String):"));
        txtNome = new JTextField();
        campos.add(txtNome);
        campos.add(new JLabel("Telefone (String):"));
        txtTelefone = new JTextField();
        campos.add(txtTelefone);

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

        modelo = new DefaultTableModel(new String[]{"Nome", "Telefone"}, 0) {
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
        if (ajustando) {
            return;
        }
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            return;
        }
        selecionado = BDCliente.getInstancia().consultar(String.valueOf(modelo.getValueAt(linha, 0)));
        if (selecionado != null) {
            txtNome.setText(selecionado.getNome());
            txtTelefone.setText(selecionado.getTelefone());
        }
    }

    private void incluir() {
        String nome = txtNome.getText().trim();
        String telefone = txtTelefone.getText().trim();
        if (nome.isEmpty() || telefone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha nome e telefone.");
            return;
        }
        if (BDCliente.getInstancia().consultar(nome) != null) {
            JOptionPane.showMessageDialog(this, "Ja existe um cliente com este nome.");
            return;
        }
        BDCliente.getInstancia().inserir(new Cliente(nome, telefone));
        JOptionPane.showMessageDialog(this, "Cliente cadastrado.");
        limpar();
        atualizarTabela();
    }

    private void alterar() {
        if (selecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela.");
            return;
        }
        String nome = txtNome.getText().trim();
        String telefone = txtTelefone.getText().trim();
        if (nome.isEmpty() || telefone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha nome e telefone.");
            return;
        }
        Cliente outro = BDCliente.getInstancia().consultar(nome);
        if (outro != null && outro != selecionado) {
            JOptionPane.showMessageDialog(this, "Ja existe um cliente com este nome.");
            return;
        }
        BDCliente.getInstancia().alterar(selecionado, nome, telefone);
        JOptionPane.showMessageDialog(this, "Cliente alterado.");
        limpar();
        atualizarTabela();
    }

    private void excluir() {
        if (selecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela.");
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this, "Excluir este cliente?", "Excluir", JOptionPane.YES_NO_OPTION);
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }
        if (!BDCliente.getInstancia().excluir(selecionado)) {
            JOptionPane.showMessageDialog(this, "Este cliente possui veiculo cadastrado.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Cliente excluido.");
        limpar();
        atualizarTabela();
    }

    private void limpar() {
        selecionado = null;
        txtNome.setText("");
        txtTelefone.setText("");
        tabela.clearSelection();
    }

    private void atualizarTabela() {
        modelo.setRowCount(0);
        for (Cliente c : BDCliente.getInstancia().listar()) {
            modelo.addRow(new Object[]{c.getNome(), c.getTelefone()});
        }
    }
}
