package br.fiapride.delivery;

public class Rota {

	private Pacote pacote;
	private Veiculo veiculo;
	
	
	public Rota(Pacote pacote, Veiculo veiculo) {
		this.pacote = pacote;
		this.veiculo = veiculo;
	}
	// metodo "VAI"
	public void vai() { // nome da ação quando for entrar em rota
        System.out.println("Levando pacote " + pacote.getCodigo() +
                           " no veículo " + veiculo.getPlaca());
    } // coleta o codigo do pedido e a placa do veiculo
	
	 public static void mostrarInfo(Rota r) {
	        System.out.println("Rota: Pacote " + r.pacote.getCodigo() +
	                           " será levado por " + r.veiculo.getPlaca());
	    }

}
