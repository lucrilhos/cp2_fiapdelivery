package br.fiapride.delivery;

public class Pacote { // atributos que individualizam cada pacote, similar aos Correios
	private String codigo;
	private double peso;
	private String status;
	
	public Pacote(String codigo, double peso, String status) {
		this.codigo = codigo;
		this.peso = peso;
		this.status = status;
	}
	
	public String getCodigo() {
		return codigo; 
	}
	public double getPeso() {
		return peso;
	}
	public String getStatus() {
		return status;
	}
	 public static void mostrarInfo(Pacote p) {
	        System.out.println("Pacote: " + p.getCodigo() + " | Peso: " + p.getPeso() + " | Status: " + p.getStatus());
	    } // cada pedido tem um código único e uma situação

}
