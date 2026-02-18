package cofrinho_eletronico;

public class MoedaEuro extends Moeda{

	public MoedaEuro(double v_real) {
		this.valor = v_real;
	}
	
	// Método de informação da moeda
	@Override
	public void info() {
			System.out.println("Euro = "+ valor);
	}
	
	// Método de Conversão da moeda
	@Override
	public double converter() {
			return this.valor * 5.46;
	}
	
	// Método adicional de comparativo de valores
	@Override
	public boolean equals(Object moeda) {
		if(this.getClass() != moeda.getClass()) {
			return false;
		}
		MoedaEuro moedaEuro = (MoedaEuro) moeda;
		if(this.valor != moedaEuro.valor) {
			return false;
		}
		return true;
	}
}
