// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.format.DateTimeFormatter;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Relatorio em grupo dos tickets.
public class FormRelatorioTicket extends JFrame {

    private static FormRelatorioTicket instancia;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private DefaultTableModel modelo;

    private FormRelatorioTicket() {
        setTitle("Relatorio de tickets");
        setSize(760, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                instancia = null;
            }
        });
        modelo = new DefaultTableModel(new String[]{"Codigo", "Placa", "Vaga", "Entrada", "Saida", "Valor"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        atualizar();
    }

    //MÉTODO SINGLETON
    public static FormRelatorioTicket getInstancia() {
        if (instancia == null) {
            instancia = new FormRelatorioTicket();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private void atualizar() {
        modelo.setRowCount(0);
        for (Ticket t : BDTicket.getInstancia().listar()) {
            String placa = t.getVeiculo().getPlaca(); //Reflexividade
            int vaga = t.getVaga().getNumero(); //Reflexividade
            String saida = "em aberto";
            String valor = "-";
            if (t.getSaida() != null) {
                saida = t.getSaida().format(FORMATO);
                valor = String.format("%.2f", t.getValor());
            }
            modelo.addRow(new Object[]{t.getCodigo(), placa, vaga, t.getEntrada().format(FORMATO), saida, valor});
        }
    }
}
