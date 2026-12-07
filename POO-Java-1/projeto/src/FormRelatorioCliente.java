// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Relatorio em grupo dos clientes.
public class FormRelatorioCliente extends JFrame {

    private static FormRelatorioCliente instancia;
    private DefaultTableModel modelo;

    private FormRelatorioCliente() {
        setTitle("Relatorio de clientes");
        setSize(520, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                instancia = null;
            }
        });
        modelo = new DefaultTableModel(new String[]{"Nome", "Telefone"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        atualizar();
    }

    //MÉTODO SINGLETON
    public static FormRelatorioCliente getInstancia() {
        if (instancia == null) {
            instancia = new FormRelatorioCliente();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private void atualizar() {
        modelo.setRowCount(0);
        for (Cliente c : BDCliente.getInstancia().listar()) {
            modelo.addRow(new Object[]{c.getNome(), c.getTelefone()});
        }
    }
}
