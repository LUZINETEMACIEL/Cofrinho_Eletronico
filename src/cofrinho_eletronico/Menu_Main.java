package cofrinho_eletronico;

import java.util.Scanner;

public class Menu_Main {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Cofrinho cofrinho = new Cofrinho();
		int opcao = 0;
		int tipo_moeda;
		double valor_moeda;
		
		// Menu de Opções que irá invocar os respectivos métodos adicionar, listar, converter, remover
		while(opcao != 5) {
			System.out.println("-=-=-=-=-=-=-=-=-=-= MENU -=-=-=-=-=-=-=-=-=-=");
			System.out.println("[1] - Adicionar Moeda.");
			System.out.println("[2] - Remover Moeda.");
			System.out.println("[3] - Listar Todas Moedas.");
			System.out.println("[4] - Converte e Soma tudo para Real.");
			System.out.println("[5] - Sair.");
			System.out.print("Informe a opção desejada: ");
			opcao = entrada.nextInt();
			System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-= -=-=-=-=-=-=-=-=-=-=");
			if(opcao == 5) {
				System.out.println("--> Encerrando Programa! <--");
			}else if(opcao == 1) {
				System.out.println("[1] - Adicionar Moeda Real.");
				System.out.println("[2] - Adicionar Moeda Dolar.");
				System.out.println("[3] - Adicionar Moeda Euro.");
				System.out.print("Informe o tipo de moeda que deseja adicionar: ");
				tipo_moeda = entrada.nextInt();
				System.out.print("Informe o valor da Moeda: ");
				valor_moeda = entrada.nextDouble();
				if(tipo_moeda == 1) {
					MoedaReal moeda = new MoedaReal(valor_moeda);
					cofrinho.adicionar(moeda);
					System.out.println("Moeda [ Real ] Adicionada ao cofrinho com Sucesso! ");
				}else if(tipo_moeda ==2) {
					MoedaDolar moeda = new MoedaDolar(valor_moeda);
					cofrinho.adicionar(moeda);
					System.out.println("Moeda [ Dolar ] Adicionada ao cofrinho com Sucesso! ");
				}else if(tipo_moeda == 3) {
					MoedaEuro moeda = new MoedaEuro(valor_moeda);
					cofrinho.adicionar(moeda);
					System.out.println("Moeda [ Euro ] Adicionada ao cofrinho com Sucesso! ");
				}else {
					System.out.println("Entrada do Tipo de Moeda Inválida. Tente Novamente!");
				}
			}else if(opcao == 3) {
				System.out.println("Lista de Moedas adicionada(s) ao Cofrinho Eletronico ");
				cofrinho.listagemMoedas();
			}else if(opcao == 4) {
				System.out.printf("Total convertido para Real: R$ %.2f\n", cofrinho.totalConvertido());
			}else if(opcao == 2) {
				System.out.println("[1] - Remover Moeda Real.");
				System.out.println("[2] - Remover Moeda Dolar.");
				System.out.println("[3] - Remover Moeda Euro.");
				System.out.print("Informe o tipo de moeda que deseja Remover: ");
				tipo_moeda = entrada.nextInt();
				System.out.print("Informe o valor da Moeda: ");
				valor_moeda = entrada.nextDouble();
				if(tipo_moeda == 1) {
					MoedaReal moeda = new MoedaReal(valor_moeda);
					cofrinho.remover(moeda);
					System.out.println("Moeda [ Real ] Removida do cofrinho com Sucesso! ");
				}else if(tipo_moeda == 2) {
					MoedaDolar moeda = new MoedaDolar(valor_moeda);
					cofrinho.remover(moeda);
					System.out.println("Moeda [ Dolar ] Removida do cofrinho com Sucesso! ");
				}else if(tipo_moeda == 3) {
					MoedaEuro moeda = new MoedaEuro(valor_moeda);
					cofrinho.remover(moeda);
					System.out.println("Moeda [ Euro ] Removida do cofrinho com Sucesso! ");
				}else{
					System.out.println("Entrada do Tipo de Moeda Inválida. Tente Novamente!");
				}
			}else {
				System.out.println("Entrada Invalida Tente Novamente!");
			}
		}
	}
}
