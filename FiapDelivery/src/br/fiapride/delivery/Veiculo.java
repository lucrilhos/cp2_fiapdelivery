package br.fiapride.delivery;

// a única classe abstrata é o veículo porque ela serve como modelo para as outras classes (que são veículos)
public abstract class Veiculo {
    private String placa;
    private double capacidade;

    public Veiculo(String placa, double capacidade) {
        this.placa = placa;
        this.capacidade = capacidade;
    }

    public String getPlaca() { 
    	return placa; 
    	}
    public double getCapacidade() { 
    	return capacidade; 
    	}

    // pelo uso do abstract preferi mandar o static void pro final por ser um system.out
    public static void mostrarInfo(Veiculo v) {
        System.out.println("Veículo: " + v.getPlaca() + " | Capacidade: " + v.getCapacidade());
    } // exibição no console da placa e do veiculo
}
