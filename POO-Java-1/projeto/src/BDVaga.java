// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.util.ArrayList;

// Banco em memoria das vagas. Separado dos formularios.
public class BDVaga {

    private static BDVaga instancia;
    private ArrayList<Vaga> vagas;

    private BDVaga() {
        vagas = new ArrayList<Vaga>();
    }

    //MÉTODO SINGLETON
    public static BDVaga getInstancia() {
        if (instancia == null) {
            instancia = new BDVaga();
        }
        return instancia;
    }

    public boolean inserir(Vaga vaga) {
        if (consultar(vaga.getNumero()) != null) {
            return false;
        }
        vagas.add(vaga);
        return true;
    }

    public Vaga consultar(int numero) {
        for (Vaga v : vagas) {
            if (v.getNumero() == numero) {
                return v;
            }
        }
        return null;
    }

    public boolean alterar(Vaga vaga, int numero, String tipoVaga) {
        Vaga outra = consultar(numero);
        if (outra != null && outra != vaga) {
            return false;
        }
        if (vaga.isOcupada() && !vaga.getTipoVaga().equals(tipoVaga)) {
            return false;
        }
        vaga.setNumero(numero);
        vaga.setTipoVaga(tipoVaga);
        return true;
    }

    public boolean excluir(Vaga vaga) {
        if (vaga.isOcupada()) {
            return false;
        }
        return vagas.remove(vaga);
    }

    public ArrayList<Vaga> listar() {
        ArrayList<Vaga> todas = new ArrayList<Vaga>();
        for (Vaga v : vagas) {
            todas.add(v);
        }
        return todas;
    }

    //Sobrecarga
    public ArrayList<Vaga> listar(boolean livres) {
        ArrayList<Vaga> filtradas = new ArrayList<Vaga>();
        for (Vaga v : vagas) {
            if (v.isOcupada() != livres) {
                filtradas.add(v);
            }
        }
        return filtradas;
    }

    public Vaga buscarVagaLivre(String tipoVaga) throws VagaIndisponivelException {
        for (Vaga v : vagas) {
            if (!v.isOcupada() && v.getTipoVaga().equals(tipoVaga)) {
                return v;
            }
        }
        throw new VagaIndisponivelException();
    }
}
