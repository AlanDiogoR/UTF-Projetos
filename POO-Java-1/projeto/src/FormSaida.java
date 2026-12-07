// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

// Saida do veiculo, com calculo da tarifa por hora ou por diaria.
public class FormSaida extends JFrame {

    private static FormSaida instancia;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private JComboBox<String> comboPlaca;
    private JTextField txtData;
    private JCheckBox chkDiaria;

    private FormSaida() {
        setTitle("Registrar saida");
        setSize(560, 260);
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
    public static FormSaida getInstancia() {
        if (instancia == null) {
            instancia = new FormSaida();
        }
        instancia.setVisible(true);
        instancia.toFront();
        instancia.atualizar();
        return instancia;
    }

    private void montarTela() {
        JPanel campos = new JPanel(new GridLayout(3, 2, 8, 8));
        campos.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        campos.add(new JLabel("Veiculo no patio:"));
        comboPlaca = new JComboBox<String>();
        campos.add(comboPlaca);
        campos.add(new JLabel("Data/hora de saida (dd/mm/aaaa hh:mm):"));
        txtData = new JTextField();
        campos.add(txtData);
        campos.add(new JLabel("Cobranca:"));
        chkDiaria = new JCheckBox("Cobrar por diaria");
        campos.add(chkDiaria);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRegistrar = new JButton("Registrar saida");
        btnRegistrar.addActionListener(e -> registrar());
        JButton btnCancelar = new JButton("Cancelar entrada");
        btnCancelar.addActionListener(e -> cancelar());
        botoes.add(btnRegistrar);
        botoes.add(btnCancelar);

        add(campos, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);
    }

    private void registrar() {
        Ticket ticket = ticketAberto();
        if (ticket == null) {
            return;
        }
        LocalDateTime saida;
        try {
            saida = LocalDateTime.parse(txtData.getText().trim(), FORMATO);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Data invalida. Use dd/mm/aaaa hh:mm.");
            return;
        }
        if (saida.isBefore(ticket.getEntrada())) {
            JOptionPane.showMessageDialog(this, "A saida nao pode ser antes da entrada.");
            return;
        }
        int minutos = BDTicket.getInstancia().alterar(ticket, saida, chkDiaria.isSelected());
        String modelo = ticket.getVeiculo().getModelo(); //Reflexividade
        String dono = ticket.getVeiculo().getProprietario().getNome(); //Reflexividade
        JOptionPane.showMessageDialog(this, "Veiculo: " + modelo + " | Dono: " + dono
                + "\nPermanencia: " + minutos + " min (tolerancia de " + Tarifavel.TOLERANCIA_MINUTOS + " min)"
                + "\nValor: R$ " + String.format("%.2f", ticket.getValor()));
        atualizar();
    }

    private void cancelar() {
        Ticket ticket = ticketAberto();
        if (ticket == null) {
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this, "Cancelar esta entrada sem cobranca?", "Cancelar", JOptionPane.YES_NO_OPTION);
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }
        BDTicket.getInstancia().excluir(ticket);
        JOptionPane.showMessageDialog(this, "Entrada cancelada e vaga liberada.");
        atualizar();
    }

    private Ticket ticketAberto() {
        String placa = (String) comboPlaca.getSelectedItem();
        if (placa == null) {
            JOptionPane.showMessageDialog(this, "Nenhum veiculo esta no patio.");
            return null;
        }
        try {
            Veiculo veiculo = BDVeiculo.getInstancia().consultar(placa);
            Ticket ticket = BDTicket.getInstancia().consultarAberto(veiculo);
            if (ticket == null) {
                JOptionPane.showMessageDialog(this, "Este veiculo nao esta no patio.");
            }
            return ticket;
        } catch (PlacaInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return null;
        }
    }

    private void atualizar() {
        comboPlaca.removeAllItems();
        for (Ticket t : BDTicket.getInstancia().listar()) {
            if (t.getSaida() == null) {
                comboPlaca.addItem(t.getVeiculo().getPlaca()); //Reflexividade
            }
        }
        txtData.setText(LocalDateTime.now().format(FORMATO));
        chkDiaria.setSelected(false);
    }
}
