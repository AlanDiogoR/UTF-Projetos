// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.format.DateTimeFormatter;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Relatorio geral: clientes, veiculos, vagas e tickets.
public class FormRelatorioGeral extends JFrame {

    private static FormRelatorioGeral instancia;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private DefaultTableModel modeloCliente;
    private DefaultTableModel modeloVeiculo;
    private DefaultTableModel modeloVaga;
    private DefaultTableModel modeloTicket;

    private FormRelatorioGeral() {
        setTitle("Relatorio geral");
        setSize(820, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                instancia = null;
            }
        });
        modeloCliente = tabela(new String[]{"Nome", "Telefone"});
        modeloVeiculo = tabela(new String[]{"Tipo", "Placa", "Modelo", "Proprietario"});
        modeloVaga = tabela(new String[]{"Numero", "Tipo", "Situacao"});
        modeloTicket = tabela(new String[]{"Codigo", "Placa", "Vaga", "Entrada", "Valor"});
        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Clientes", new JScrollPane(new JTable(modeloCliente)));
        abas.addTab("Veiculos", new JScrollPane(new JTable(modeloVeiculo)));
        abas.addTab("Vagas", new JScrollPane(new JTable(modeloVaga)));
        abas.addTab("Tickets", new JScrollPane(new JTable(modeloTicket)));
        add(abas, BorderLayout.CENTER);
        atualizar();
    }

    //MÉTODO SINGLETON
    public static FormRelatorioGeral getInstancia() {
        if (instancia == null) {
            instancia = new FormRelatorioGeral();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private DefaultTableModel tabela(String[] colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void atualizar() {
        modeloCliente.setRowCount(0);
        for (Cliente c : BDCliente.getInstancia().listar()) {
            modeloCliente.addRow(new Object[]{c.getNome(), c.getTelefone()});
        }
        modeloVeiculo.setRowCount(0);
        for (Veiculo v : BDVeiculo.getInstancia().listar()) {
            String dono = v.getProprietario().getNome(); //Reflexividade
            modeloVeiculo.addRow(new Object[]{v.getClass().getSimpleName(), v.getPlaca(), v.getModelo(), dono});
        }
        modeloVaga.setRowCount(0);
        for (Vaga v : BDVaga.getInstancia().listar()) {
            modeloVaga.addRow(new Object[]{v.getNumero(), v.getTipoVaga(), v.isOcupada() ? "OCUPADA" : "LIVRE"});
        }
        modeloTicket.setRowCount(0);
        for (Ticket t : BDTicket.getInstancia().listar()) {
            String placa = t.getVeiculo().getPlaca(); //Reflexividade
            int numero = t.getVaga().getNumero(); //Reflexividade
            String valor = t.getSaida() == null ? "em aberto" : String.format("%.2f", t.getValor());
            modeloTicket.addRow(new Object[]{t.getCodigo(), placa, numero, t.getEntrada().format(FORMATO), valor});
        }
    }
}
