package br.fiapride.delivery;

public class SistemaPrincipal {
    public static void main(String[] args) {
        Caminhao c = new Caminhao("UFA420", 500.0, 3);
        Pacote pac = new Pacote("1", 10.5, "Pendente");

        Rota r = new Rota(pac, c);
        r.vai(); // simulação de rota de caminhão

        Moto m = new Moto("XJ6976", 50.0, true);
        Rota r2 = new Rota(pac, m);
        r2.vai(); // simulação de rota de moto

        // método "mostrarInfo" em ação para levantar os dados de cada classe
        Caminhao.mostrarInfo(c);
        Moto.mostrarInfo(m);
        Pacote.mostrarInfo(pac);
        Rota.mostrarInfo(r);
    }
}
