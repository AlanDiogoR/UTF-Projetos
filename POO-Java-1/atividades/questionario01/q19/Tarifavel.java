// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

// Interface: contrato que qualquer classe pode assinar, independente da hierarquia
public interface Tarifavel {

    double TAXA_FIXA = 5.0; // atributos de interface sao public static final

    double calcTarifa(int horas);
}
