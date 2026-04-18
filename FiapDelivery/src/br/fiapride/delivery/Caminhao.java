package br.fiapride.delivery;

// todo veículo "estende" as suas classes para as outras
public class Caminhao extends Veiculo {
	private int rodas; // achei mais claro do que chamar de "eixo", mas é, basicamente, o quanto o caminhão pode suportar
	
	public Caminhao(String placa, double capacidade, int rodas) {
		super(placa, capacidade); // chama o construtor (classe veiculo)
		this.rodas = rodas;
	}
	
	public int getRodas() {
		return rodas;
	}
	
	public static void mostrarInfo(Caminhao c) {
    System.out.println("Caminhão: " + c.getPlaca() + " | Rodas: " + c.getRodas());
	} // mesma aplicação pra exibir no console, porém com outro veículo
}
