// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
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

// Cadastro de motos. A tabela mostra as motos ja gravadas.
public class FormCadastroMoto extends JFrame {

    private static FormCadastroMoto instancia;
    private JComboBox<String> comboDono;
    private JTextField txtPlaca;
    private JTextField txtModelo;
    private JTextField txtCor;
    private JTextField txtCilindradas;
    private JCheckBox chkBau;
    private JTable tabela;
    private DefaultTableModel modelo;
    private Moto selecionada;

    private FormCadastroMoto() {
        setTitle("Cadastro de moto");
        setSize(760, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                instancia = null;
            }
        });
        montarTela();
        atualizarTela();
    }

    //MÉTODO SINGLETON
    public static FormCadastroMoto getInstancia() {
        if (instancia == null) {
            instancia = new FormCadastroMoto();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizarTela();
        return instancia;
    }

    private void montarTela() {
        JPanel campos = new JPanel(new GridLayout(6, 2, 8, 8));
        campos.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        campos.add(new JLabel("Proprietario:"));
        comboDono = new JComboBox<String>();
        campos.add(comboDono);
        campos.add(new JLabel("Placa (String):"));
        txtPlaca = new JTextField();
        campos.add(txtPlaca);
        campos.add(new JLabel("Modelo (String):"));
        txtModelo = new JTextField();
        campos.add(txtModelo);
        campos.add(new JLabel("Cor (String):"));
        txtCor = new JTextField();
        campos.add(txtCor);
        campos.add(new JLabel("Cilindradas (int):"));
        txtCilindradas = new JTextField();
        campos.add(txtCilindradas);
        campos.add(new JLabel("Tem bau?"));
        chkBau = new JCheckBox("Sim");
        campos.add(chkBau);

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

        modelo = new DefaultTableModel(new String[]{"Placa", "Modelo", "Cor", "Cilindradas", "Bau", "Proprietario"}, 0) {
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
        try {
            Veiculo v = BDVeiculo.getInstancia().consultar(String.valueOf(modelo.getValueAt(tabela.getSelectedRow(), 0)));
            if (v instanceof Moto) {
                selecionada = (Moto) v;
                txtPlaca.setText(selecionada.getPlaca());
                txtModelo.setText(selecionada.getModelo());
                txtCor.setText(selecionada.getCor());
                txtCilindradas.setText(String.valueOf(selecionada.getCilindradas()));
                chkBau.setSelected(selecionada.isTemBau());
                comboDono.setSelectedItem(selecionada.getProprietario().getNome()); //Reflexividade
            }
        } catch (PlacaInvalidaException ex) {
            selecionada = null;
        }
    }

    private void incluir() {
        Cliente dono = donoSelecionado();
        if (dono == null) {
            return;
        }
        int cilindradas = lerCilindradas();
        if (cilindradas < 0) {
            return;
        }
        String modeloVeiculo = txtModelo.getText().trim();
        String cor = txtCor.getText().trim();
        if (modeloVeiculo.isEmpty() || cor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha modelo e cor.");
            return;
        }
        Moto moto = new Moto(txtPlaca.getText().trim().toUpperCase(), modeloVeiculo, cor, dono, cilindradas, chkBau.isSelected());
        try {
            BDVeiculo.getInstancia().inserir(moto);
        } catch (PlacaInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return;
        }
        JOptionPane.showMessageDialog(this, "Moto cadastrada.");
        limpar();
        atualizarTela();
    }

    private void alterar() {
        if (selecionada == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma moto na tabela.");
            return;
        }
        Cliente dono = donoSelecionado();
        if (dono == null) {
            return;
        }
        int cilindradas = lerCilindradas();
        if (cilindradas < 0) {
            return;
        }
        if (txtModelo.getText().trim().isEmpty() || txtCor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha modelo e cor.");
            return;
        }
        try {
            BDVeiculo.getInstancia().alterar(selecionada, txtPlaca.getText().trim().toUpperCase(),
                    txtModelo.getText().trim(), txtCor.getText().trim(), dono, cilindradas, chkBau.isSelected());
        } catch (PlacaInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return;
        }
        JOptionPane.showMessageDialog(this, "Moto alterada.");
        limpar();
        atualizarTela();
    }

    private void excluir() {
        if (selecionada == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma moto na tabela.");
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this, "Excluir esta moto?", "Excluir", JOptionPane.YES_NO_OPTION);
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }
        if (!BDVeiculo.getInstancia().excluir(selecionada)) {
            JOptionPane.showMessageDialog(this, "O veiculo esta no patio. Registre a saida antes.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Moto excluida.");
        limpar();
        atualizarTela();
    }

    private Cliente donoSelecionado() {
        String nome = (String) comboDono.getSelectedItem();
        if (nome == null) {
            JOptionPane.showMessageDialog(this, "Cadastre um cliente antes.");
            return null;
        }
        return BDCliente.getInstancia().consultar(nome);
    }

    private int lerCilindradas() {
        try {
            int cilindradas = Integer.parseInt(txtCilindradas.getText().trim());
            if (cilindradas <= 0) {
                JOptionPane.showMessageDialog(this, "Informe as cilindradas.");
                return -1;
            }
            return cilindradas;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cilindradas deve ser um inteiro.");
            return -1;
        }
    }

    private void limpar() {
        selecionada = null;
        txtPlaca.setText("");
        txtModelo.setText("");
        txtCor.setText("");
        txtCilindradas.setText("");
        chkBau.setSelected(false);
        tabela.clearSelection();
    }

    private void atualizarTela() {
        comboDono.removeAllItems();
        for (Cliente c : BDCliente.getInstancia().listar()) {
            comboDono.addItem(c.getNome());
        }
        modelo.setRowCount(0);
        for (Veiculo v : BDVeiculo.getInstancia().listar()) {
            if (v instanceof Moto) {
                Moto moto = (Moto) v;
                String dono = moto.getProprietario().getNome(); //Reflexividade
                modelo.addRow(new Object[]{moto.getPlaca(), moto.getModelo(), moto.getCor(),
                    moto.getCilindradas(), moto.isTemBau() ? "sim" : "nao", dono});
            }
        }
    }
}
