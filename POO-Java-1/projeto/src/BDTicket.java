// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;

// Banco em memoria dos tickets. Separado dos formularios.
public class BDTicket {

    private static BDTicket instancia;
    private ArrayList<Ticket> tickets;
    private int proximoCodigo;

    private BDTicket() {
        tickets = new ArrayList<Ticket>();
        proximoCodigo = 1;
    }

    //MÉTODO SINGLETON
    public static BDTicket getInstancia() {
        if (instancia == null) {
            instancia = new BDTicket();
        }
        return instancia;
    }

    public Ticket inserir(Veiculo veiculo, LocalDateTime entrada) throws VagaIndisponivelException {
        Vaga vaga = BDVaga.getInstancia().buscarVagaLivre(veiculo.getTipoVaga());
        Ticket ticket = new Ticket(proximoCodigo, veiculo, vaga, entrada);
        proximoCodigo = proximoCodigo + 1;
        ticket.getVeiculo().setHoraEntrada(entrada); //Reflexividade
        ticket.setEntrada(ticket.getVeiculo().getHoraEntrada()); //Reflexividade
        ticket.getVaga().setOcupada(true); //Reflexividade
        tickets.add(ticket);
        return ticket;
    }

    public Ticket consultar(int codigo) {
        for (Ticket t : tickets) {
            if (t.getCodigo() == codigo) {
                return t;
            }
        }
        return null;
    }

    public Ticket consultarAberto(Veiculo veiculo) {
        for (Ticket t : tickets) {
            if (t.getVeiculo() == veiculo && t.getSaida() == null) {
                return t;
            }
        }
        return null;
    }

    public int alterar(Ticket ticket, LocalDateTime saida, boolean diaria) {
        int minutos = (int) Duration.between(ticket.getEntrada(), saida).toMinutes();
        Tarifavel tarifavel = (Tarifavel) ticket.getVeiculo();
        double valor;
        if (diaria) {
            valor = tarifavel.calcularTarifa(minutos, true);
        } else {
            valor = tarifavel.calcularTarifa(minutos);
        }
        ticket.setSaida(saida);
        ticket.setValor(valor);
        ticket.getVaga().setOcupada(false); //Reflexividade
        ticket.getVeiculo().setHoraEntrada(null); //Reflexividade
        return minutos;
    }

    public void excluir(Ticket ticket) {
        if (ticket.getSaida() == null) {
            ticket.getVaga().setOcupada(false); //Reflexividade
            ticket.getVeiculo().setHoraEntrada(null); //Reflexividade
        }
        tickets.remove(ticket);
    }

    public ArrayList<Ticket> listar() {
        return tickets;
    }
}
