// Alan Diogo Ribeiro de Carvalho
// RA: 2809311

import java.util.ArrayList;

// Banco em memoria dos veiculos. Separado dos formularios.
public class BDVeiculo {

    private static BDVeiculo instancia;
    private ArrayList<Veiculo> veiculos;

    private BDVeiculo() {
        veiculos = new ArrayList<Veiculo>();
    }

    //MÉTODO SINGLETON
    public static BDVeiculo getInstancia() {
        if (instancia == null) {
            instancia = new BDVeiculo();
        }
        return instancia;
    }

    public void inserir(Veiculo veiculo) throws PlacaInvalidaException {
        validarPlaca(veiculo.getPlaca(), null);
        veiculos.add(veiculo);
    }

    public Veiculo consultar(String placa) throws PlacaInvalidaException {
        if (placa == null || placa.trim().isEmpty()) {
            throw new PlacaInvalidaException("Placa invalida: vazia.");
        }
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa.trim())) {
                return v;
            }
        }
        throw new PlacaInvalidaException();
    }

    public void alterar(Carro carro, String placa, String modelo, String cor, Cliente dono,
            int numPortas, String tipoCarroceria) throws PlacaInvalidaException {
        validarPlaca(placa, carro);
        carro.setPlaca(placa);
        carro.setModelo(modelo);
        carro.setCor(cor);
        carro.setProprietario(dono);
        carro.setNumPortas(numPortas);
        carro.setTipoCarroceria(tipoCarroceria);
    }

    //Sobrecarga
    public void alterar(Moto moto, String placa, String modelo, String cor, Cliente dono,
            int cilindradas, boolean temBau) throws PlacaInvalidaException {
        validarPlaca(placa, moto);
        moto.setPlaca(placa);
        moto.setModelo(modelo);
        moto.setCor(cor);
        moto.setProprietario(dono);
        moto.setCilindradas(cilindradas);
        moto.setTemBau(temBau);
    }

    //Sobrecarga
    public void alterar(Caminhonete caminhonete, String placa, String modelo, String cor, Cliente dono,
            double capacidadeCargaKg, boolean cabineDupla) throws PlacaInvalidaException {
        validarPlaca(placa, caminhonete);
        caminhonete.setPlaca(placa);
        caminhonete.setModelo(modelo);
        caminhonete.setCor(cor);
        caminhonete.setProprietario(dono);
        caminhonete.setCapacidadeCargaKg(capacidadeCargaKg);
        caminhonete.setCabineDupla(cabineDupla);
    }

    public boolean excluir(Veiculo veiculo) {
        if (veiculo.getHoraEntrada() != null) {
            return false;
        }
        return veiculos.remove(veiculo);
    }

    public ArrayList<Veiculo> listar() {
        return veiculos;
    }

    public void validarPlaca(String placa, Veiculo ignorar) throws PlacaInvalidaException {
        if (placa == null || placa.trim().isEmpty()) {
            throw new PlacaInvalidaException("Placa invalida: vazia.");
        }
        for (Veiculo v : veiculos) {
            if (v != ignorar && v.getPlaca().equalsIgnoreCase(placa.trim())) {
                throw new PlacaInvalidaException("Placa invalida: repetida.");
            }
        }
    }
}
