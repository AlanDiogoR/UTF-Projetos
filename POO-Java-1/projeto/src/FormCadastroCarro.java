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

// Cadastro de carros. A tabela mostra os carros ja gravados.
public class FormCadastroCarro extends JFrame {

    private static FormCadastroCarro instancia;
    private JComboBox<String> comboDono;
    private JTextField txtPlaca;
    private JTextField txtModelo;
    private JTextField txtCor;
    private JTextField txtPortas;
    private JComboBox<String> comboCarroceria;
    private JTable tabela;
    private DefaultTableModel modelo;
    private Carro selecionado;

    private FormCadastroCarro() {
        setTitle("Cadastro de carro");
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
    public static FormCadastroCarro getInstancia() {
        if (instancia == null) {
            instancia = new FormCadastroCarro();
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
        campos.add(new JLabel("Numero de portas (int):"));
        txtPortas = new JTextField();
        campos.add(txtPortas);
        campos.add(new JLabel("Carroceria:"));
        comboCarroceria = new JComboBox<String>(new String[]{"HATCH", "SEDAN", "SUV"});
        campos.add(comboCarroceria);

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

        modelo = new DefaultTableModel(new String[]{"Placa", "Modelo", "Cor", "Portas", "Carroceria", "Proprietario"}, 0) {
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
            if (v instanceof Carro) {
                selecionado = (Carro) v;
                txtPlaca.setText(selecionado.getPlaca());
                txtModelo.setText(selecionado.getModelo());
                txtCor.setText(selecionado.getCor());
                txtPortas.setText(String.valueOf(selecionado.getNumPortas()));
                comboCarroceria.setSelectedItem(selecionado.getTipoCarroceria());
                comboDono.setSelectedItem(selecionado.getProprietario().getNome()); //Reflexividade
            }
        } catch (PlacaInvalidaException ex) {
            selecionado = null;
        }
    }

    private void incluir() {
        Cliente dono = donoSelecionado();
        if (dono == null) {
            return;
        }
        int portas = lerPortas();
        if (portas < 0) {
            return;
        }
        String placa = txtPlaca.getText().trim().toUpperCase();
        String modeloVeiculo = txtModelo.getText().trim();
        String cor = txtCor.getText().trim();
        if (modeloVeiculo.isEmpty() || cor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha modelo e cor.");
            return;
        }
        Carro carro = new Carro(placa, modeloVeiculo, cor, dono, portas, String.valueOf(comboCarroceria.getSelectedItem()));
        try {
            BDVeiculo.getInstancia().inserir(carro);
        } catch (PlacaInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return;
        }
        JOptionPane.showMessageDialog(this, "Carro cadastrado.");
        limpar();
        atualizarTela();
    }

    private void alterar() {
        if (selecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um carro na tabela.");
            return;
        }
        Cliente dono = donoSelecionado();
        if (dono == null) {
            return;
        }
        int portas = lerPortas();
        if (portas < 0) {
            return;
        }
        if (txtModelo.getText().trim().isEmpty() || txtCor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha modelo e cor.");
            return;
        }
        try {
            BDVeiculo.getInstancia().alterar(selecionado, txtPlaca.getText().trim().toUpperCase(),
                    txtModelo.getText().trim(), txtCor.getText().trim(), dono, portas,
                    String.valueOf(comboCarroceria.getSelectedItem()));
        } catch (PlacaInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return;
        }
        JOptionPane.showMessageDialog(this, "Carro alterado.");
        limpar();
        atualizarTela();
    }

    private void excluir() {
        if (selecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um carro na tabela.");
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this, "Excluir este carro?", "Excluir", JOptionPane.YES_NO_OPTION);
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }
        if (!BDVeiculo.getInstancia().excluir(selecionado)) {
            JOptionPane.showMessageDialog(this, "O veiculo esta no patio. Registre a saida antes.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Carro excluido.");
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

    private int lerPortas() {
        try {
            int portas = Integer.parseInt(txtPortas.getText().trim());
            if (portas <= 0) {
                JOptionPane.showMessageDialog(this, "Informe um numero de portas maior que zero.");
                return -1;
            }
            return portas;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Numero de portas deve ser inteiro.");
            return -1;
        }
    }

    private void limpar() {
        selecionado = null;
        txtPlaca.setText("");
        txtModelo.setText("");
        txtCor.setText("");
        txtPortas.setText("");
        tabela.clearSelection();
    }

    private void atualizarTela() {
        comboDono.removeAllItems();
        for (Cliente c : BDCliente.getInstancia().listar()) {
            comboDono.addItem(c.getNome());
        }
        modelo.setRowCount(0);
        for (Veiculo v : BDVeiculo.getInstancia().listar()) {
            if (v instanceof Carro) {
                Carro carro = (Carro) v;
                String dono = carro.getProprietario().getNome(); //Reflexividade
                modelo.addRow(new Object[]{carro.getPlaca(), carro.getModelo(), carro.getCor(),
                    carro.getNumPortas(), carro.getTipoCarroceria(), dono});
            }
        }
    }
}
