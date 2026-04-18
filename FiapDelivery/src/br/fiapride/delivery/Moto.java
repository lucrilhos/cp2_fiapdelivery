package br.fiapride.delivery;

public class Moto extends Veiculo {
	private boolean bau;
	
	public Moto(String placa, double capacidade, boolean bau) {
		super(placa, capacidade);
		this.bau = bau;
	}
	
	public boolean temBau() {
		return bau;
	}
	
	public static void mostrarInfo(Moto m) {
        System.out.println("Moto: " + m.getPlaca() + " | Bau: " + (m.temBau() ? "Sim" : "Não"));
    } // dado booleano que exibe no console sim ou não

}
