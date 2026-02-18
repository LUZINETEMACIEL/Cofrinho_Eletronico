package cofrinho_eletronico;

public class MoedaReal extends Moeda{
	
	public MoedaReal(double v_real) {
		this.valor = v_real;
	}
	
	// Método de informação da moeda
	@Override
	public void info() {
			System.out.println("Real = "+ valor);
	}
	
	// Método de Conversão da moeda
	@Override
	public double converter() {
			return this.valor * 1;
	}	
	
	// Método adicional de comparativo de valores
	@Override
	public boolean equals(Object moeda) {
		if(this.getClass() != moeda.getClass()) {
			return false;
		}
		MoedaReal moedaReal = (MoedaReal) moeda;
		if(this.valor != moedaReal.valor) {
			return false;
		}
		return true;
	}
}
