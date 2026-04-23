package atividadeJavaLacoCondicional;

import java.util.Scanner;

public class LanchoneteVendas {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int opcao, quantidade;
		float valorTotal;
		
		System.out.println("Código do produto: ");
		opcao = leia.nextInt();
		System.out.println("Quantidade: ");
		quantidade = leia.nextInt();
		
		switch (opcao) {
		case 1:
			valorTotal = quantidade * 10;
			System.out.println("Produto: Cachorro Quente");
			System.out.printf("Valor Total: R$ %.2f ", valorTotal);
			break;
		case 2:
			valorTotal = quantidade * 15;
			System.out.println("Produto: X-Salada ");
			System.out.printf("Valor Total: R$ %.2f ", valorTotal);
			break;
		case 3:
			valorTotal = quantidade * 18;
			System.out.println("Produto: X-Bacon");
			System.out.printf("Valor Total: R$ %.2f ", valorTotal);
			break;
		case 4:
			valorTotal = quantidade * 12;
			System.out.println("Produto: Bauru");
			System.out.printf("Valor Total: R$ %.2f ", valorTotal);
			break;
		case 5:
			valorTotal = quantidade * 8;
			System.out.println("Produto: Refrigerante");
			System.out.printf("Valor Total: R$ %.2f ", valorTotal);
			break;
		case 6:
			valorTotal = quantidade * 13;
			System.out.println("Produto: Suco de Laranja");
			System.out.printf("Valor Total: R$ %.2f ", valorTotal);
			break;
		default:
			System.out.println("Opção inválida!");
			
		
		}
		
		

	}

}
