// Apache NetBeans 25
// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

// Janela inicial. Os menus abrem as demais janelas do sistema.
public class FormPrincipal extends JFrame {

    private static FormPrincipal instancia;

    private FormPrincipal() {
        setTitle("Estacionamento");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 460);
        setLocationRelativeTo(null);
        montarMenu();
        montarTela();
    }

    //MÉTODO SINGLETON
    public static FormPrincipal getInstancia() {
        if (instancia == null) {
            instancia = new FormPrincipal();
        }
        instancia.setVisible(true);
        instancia.toFront();
        return instancia;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                getInstancia();
            }
        });
    }

    private void montarMenu() {
        JMenuBar barra = new JMenuBar();

        JMenu menuCadastro = new JMenu("Cadastro");
        JMenuItem itemCliente = new JMenuItem("Cliente");
        itemCliente.addActionListener(e -> abrirCadastroCliente());
        JMenuItem itemCarro = new JMenuItem("Carro");
        itemCarro.addActionListener(e -> abrirCadastroCarro());
        JMenuItem itemMoto = new JMenuItem("Moto");
        itemMoto.addActionListener(e -> abrirCadastroMoto());
        JMenuItem itemCaminhonete = new JMenuItem("Caminhonete");
        itemCaminhonete.addActionListener(e -> abrirCadastroCaminhonete());
        JMenuItem itemVaga = new JMenuItem("Vaga");
        itemVaga.addActionListener(e -> abrirCadastroVaga());
        menuCadastro.add(itemCliente);
        menuCadastro.add(itemCarro);
        menuCadastro.add(itemMoto);
        menuCadastro.add(itemCaminhonete);
        menuCadastro.add(itemVaga);

        JMenu menuMovimento = new JMenu("Movimento");
        JMenuItem itemEntrada = new JMenuItem("Registrar entrada");
        itemEntrada.addActionListener(e -> abrirEntrada());
        JMenuItem itemSaida = new JMenuItem("Registrar saida");
        itemSaida.addActionListener(e -> abrirSaida());
        menuMovimento.add(itemEntrada);
        menuMovimento.add(itemSaida);

        JMenu menuRelatorio = new JMenu("Relatorio");
        JMenuItem itemConsultaCliente = new JMenuItem("Consultar cliente");
        itemConsultaCliente.addActionListener(e -> abrirConsultaCliente());
        JMenuItem itemConsultaVeiculo = new JMenuItem("Consultar veiculo");
        itemConsultaVeiculo.addActionListener(e -> abrirConsultaVeiculo());
        JMenuItem itemRelCliente = new JMenuItem("Clientes");
        itemRelCliente.addActionListener(e -> abrirRelatorioCliente());
        JMenuItem itemRelVeiculo = new JMenuItem("Veiculos");
        itemRelVeiculo.addActionListener(e -> abrirRelatorioVeiculo());
        JMenuItem itemRelVaga = new JMenuItem("Vagas");
        itemRelVaga.addActionListener(e -> abrirRelatorioVaga());
        JMenuItem itemRelTicket = new JMenuItem("Tickets");
        itemRelTicket.addActionListener(e -> abrirRelatorioTicket());
        JMenuItem itemRelGeral = new JMenuItem("Geral");
        itemRelGeral.addActionListener(e -> abrirRelatorioGeral());
        menuRelatorio.add(itemConsultaCliente);
        menuRelatorio.add(itemConsultaVeiculo);
        menuRelatorio.addSeparator();
        menuRelatorio.add(itemRelCliente);
        menuRelatorio.add(itemRelVeiculo);
        menuRelatorio.add(itemRelVaga);
        menuRelatorio.add(itemRelTicket);
        menuRelatorio.add(itemRelGeral);

        JMenu menuSair = new JMenu("Sair");
        JMenuItem itemSair = new JMenuItem("Encerrar");
        itemSair.addActionListener(e -> sair());
        menuSair.add(itemSair);

        barra.add(menuCadastro);
        barra.add(menuMovimento);
        barra.add(menuRelatorio);
        barra.add(menuSair);
        setJMenuBar(barra);
    }

    private void montarTela() {
        JPanel painel = new JPanel(new BorderLayout());
        JLabel titulo = new JLabel("Estacionamento", SwingConstants.CENTER);
        titulo.setFont(new Font("Dialog", Font.BOLD, 28));
        JLabel texto = new JLabel("<html><center>Cadastre cliente, vaga e veiculo.<br>Depois registre a entrada e a saida.<br>Os relatorios ficam no menu Relatorio.</center></html>", SwingConstants.CENTER);
        texto.setFont(new Font("Dialog", Font.PLAIN, 16));
        painel.add(titulo, BorderLayout.NORTH);
        painel.add(texto, BorderLayout.CENTER);
        add(painel);
    }

    private void abrirCadastroCliente() {
        FormCadastroCliente.getInstancia();
    }

    private void abrirCadastroCarro() {
        FormCadastroCarro.getInstancia();
    }

    private void abrirCadastroMoto() {
        FormCadastroMoto.getInstancia();
    }

    private void abrirCadastroCaminhonete() {
        FormCadastroCaminhonete.getInstancia();
    }

    private void abrirCadastroVaga() {
        FormCadastroVaga.getInstancia();
    }

    private void abrirEntrada() {
        FormEntrada.getInstancia();
    }

    private void abrirSaida() {
        FormSaida.getInstancia();
    }

    private void abrirConsultaCliente() {
        FormConsultaCliente.getInstancia();
    }

    private void abrirConsultaVeiculo() {
        FormConsultaVeiculo.getInstancia();
    }

    private void abrirRelatorioCliente() {
        FormRelatorioCliente.getInstancia();
    }

    private void abrirRelatorioVeiculo() {
        FormRelatorioVeiculo.getInstancia();
    }

    private void abrirRelatorioVaga() {
        FormRelatorioVaga.getInstancia();
    }

    private void abrirRelatorioTicket() {
        FormRelatorioTicket.getInstancia();
    }

    private void abrirRelatorioGeral() {
        FormRelatorioGeral.getInstancia();
    }

    private void sair() {
        System.exit(0);
    }
}
