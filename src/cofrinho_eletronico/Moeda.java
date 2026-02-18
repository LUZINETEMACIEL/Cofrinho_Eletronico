package cofrinho_eletronico;

public abstract class Moeda {
	
	protected double valor;
	
	// Método de informação da moeda
	public abstract void info();
	
	// Método de Conversão da moeda
	public abstract double converter();
	
}
