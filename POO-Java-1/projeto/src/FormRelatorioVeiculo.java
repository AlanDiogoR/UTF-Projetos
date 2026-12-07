// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Relatorio em grupo dos veiculos.
public class FormRelatorioVeiculo extends JFrame {

    private static FormRelatorioVeiculo instancia;
    private DefaultTableModel modelo;

    private FormRelatorioVeiculo() {
        setTitle("Relatorio de veiculos");
        setSize(760, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                instancia = null;
            }
        });
        modelo = new DefaultTableModel(new String[]{"Tipo", "Placa", "Modelo", "Cor", "Proprietario", "Telefone"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        atualizar();
    }

    //MÉTODO SINGLETON
    public static FormRelatorioVeiculo getInstancia() {
        if (instancia == null) {
            instancia = new FormRelatorioVeiculo();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private void atualizar() {
        modelo.setRowCount(0);
        for (Veiculo v : BDVeiculo.getInstancia().listar()) {
            String tipo = v.getClass().getSimpleName();
            String dono = v.getProprietario().getNome(); //Reflexividade
            String telefone = v.getProprietario().getTelefone(); //Reflexividade
            modelo.addRow(new Object[]{tipo, v.getPlaca(), v.getModelo(), v.getCor(), dono, telefone});
        }
    }
}
