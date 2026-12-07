// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Relatorio em grupo das vagas. O filtro usa a listagem sobrecarregada.
public class FormRelatorioVaga extends JFrame {

    private static FormRelatorioVaga instancia;
    private DefaultTableModel modelo;
    private JCheckBox chkLivres;

    private FormRelatorioVaga() {
        setTitle("Relatorio de vagas");
        setSize(520, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                instancia = null;
            }
        });
        modelo = new DefaultTableModel(new String[]{"Numero", "Tipo", "Situacao"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        chkLivres = new JCheckBox("Somente vagas livres");
        chkLivres.addActionListener(e -> atualizar());
        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.add(chkLivres);
        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        atualizar();
    }

    //MÉTODO SINGLETON
    public static FormRelatorioVaga getInstancia() {
        if (instancia == null) {
            instancia = new FormRelatorioVaga();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private void atualizar() {
        modelo.setRowCount(0);
        ArrayList<Vaga> vagas;
        if (chkLivres.isSelected()) {
            vagas = BDVaga.getInstancia().listar(true);
        } else {
            vagas = BDVaga.getInstancia().listar();
        }
        for (Vaga v : vagas) {
            modelo.addRow(new Object[]{v.getNumero(), v.getTipoVaga(), v.isOcupada() ? "OCUPADA" : "LIVRE"});
        }
    }
}
