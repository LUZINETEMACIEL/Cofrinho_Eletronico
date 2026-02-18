package cofrinho_eletronico;

public class MoedaDolar extends Moeda{

	public MoedaDolar(double v_real) {
		this.valor = v_real;
	}
	
	// Método de informação da moeda
	@Override
	public void info() {
			System.out.println("Dolar = "+ valor);
	}
	
	// Método de Conversão da moeda
	@Override
	public double converter() {
			return this.valor * 5.07;
	}
	
	// Método adicional de comparativo de valores
	@Override
	public boolean equals(Object moeda) {
		if(this.getClass() != moeda.getClass()) {
			return false;
		}
		MoedaDolar moedaDolar = (MoedaDolar) moeda;
		if(this.valor != moedaDolar.valor) {
			return false;
		}
		return true;
	}
}
