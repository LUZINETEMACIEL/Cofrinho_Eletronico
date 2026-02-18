package cofrinho_eletronico;

import java.util.ArrayList;

public class Cofrinho {
	
	// Array que arquiva a coleção de moedas
	private ArrayList<Moeda> colecaoMoedas;
	private double somaValores;
	
	public Cofrinho() {
		this.colecaoMoedas = new ArrayList<>();
	}
	
	// Método adicionar moedas a coleção de moedas
	public void adicionar(Moeda valor) {
		this.colecaoMoedas.add(valor);
	}
	
	// Método listar todas as moedas da coleção de moedas
	public void listagemMoedas() {
		if (this.colecaoMoedas.isEmpty()) {
			System.out.println("Cofrinho Vazio!");
		}else {
			for(Moeda valor: this.colecaoMoedas) {
				valor.info();
				}
		}
	}

	// Método converter as moedas específicas da coleção de moedas
	public double totalConvertido() {
		somaValores = 0;
		if(this.colecaoMoedas.isEmpty()) {
			return 0;
		}
		
		for(Moeda valor: this.colecaoMoedas) {
			somaValores += valor.converter();
			}
		return somaValores;
	}
	
	// Método remover as moedas específicas da coleção de moedas
	public void remover(Moeda valor) {
		this.colecaoMoedas.remove(valor);
	}
}
