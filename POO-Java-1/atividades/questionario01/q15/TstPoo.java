// RA: 2809311
// Nome: Alan Diogo Ribeiro de Carvalho

public class TstPoo {

    public static void main(String[] args) {

        // ---------- 14.a ENCAPSULAMENTO ----------
        System.out.println("===== ENCAPSULAMENTO =====");
        Carro c = new Carro("ABC1D23", 180, 4);
        // c.placa = "X";  -> nao compila: placa e private
        c.setVelocMax(400);  // o set rejeita o valor e aplica a regra
        System.out.println("Velocidade apos set invalido: " + c.getVelocMax() + " Km/h");
        System.out.println("Limite publico: " + Veiculo.VELOC_LIMITE + " Km/h");

        // ---------- 14.b HERANCA ----------
        System.out.println();
        System.out.println("===== HERANCA =====");
        Moto m = new Moto("MOT0A12", 120, 300);
        System.out.println("Placa (herdada de Veiculo): " + m.getPlaca());
        System.out.println("Rodas (atributo protected herdado): " + m.getQtdRodas());
        System.out.println("Cilindradas (especifico de Moto): " + m.getCilindradas());

        // ---------- 14.c POLIMORFISMO ----------
        System.out.println();
        System.out.println("===== SOBRESCRITA =====");
        Veiculo[] frota = { new Veiculo("GEN0001", 90, 6), c, m };
        for (Veiculo v : frota) {
            // a mesma chamada executa a versao de cada classe
            System.out.println(v.descrever());
        }

        System.out.println();
        System.out.println("===== SOBRECARGA =====");
        Carro c2 = new Carro("XYZ9K87", 100, 2);
        System.out.println("calcTempo(int 250)         = " + c2.calcTempo(250) + " h");
        System.out.println("calcTempo(double 125.5)    = " + c2.calcTempo(125.5) + " h");
        System.out.println("calcTempo(int 250, int 30) = " + c2.calcTempo(250, 30) + " h");

        System.out.println();
        System.out.println("===== COERCAO =====");
        int distancia = 150;
        double distanciaReal = distancia;        // implicita: int -> double (alargamento)
        int truncado = (int) 99.9;              // explicita (cast): double -> int perde a parte decimal
        long distLonga = 300L;
        System.out.println("int " + distancia + " promovido a double: " + distanciaReal);
        System.out.println("(int) 99.9 = " + truncado);
        // nao existe calcTempo(long): o long e convertido automaticamente para double
        System.out.println("calcTempo(long 300) usa a versao double = " + c2.calcTempo(distLonga) + " h");
        // coercao entre objetos: upcasting implicito e downcasting com cast
        Veiculo generico = c2;
        Carro deVolta = (Carro) generico;
        System.out.println("Downcasting de Veiculo para Carro: " + deVolta.getQtdPortas() + " portas");
    }
}
