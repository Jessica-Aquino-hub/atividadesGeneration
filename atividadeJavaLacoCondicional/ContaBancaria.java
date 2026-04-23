package atividadeJavaLacoCondicional;

import java.util.Scanner;

public class ContaBancaria {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int operacao;
		float saldo, valor;
		
		saldo = 1000;
		System.out.println("Operação: ");
		operacao = leia.nextInt();
		
		switch (operacao) {
			case 1:
				System.out.println("Operação - Saldo ");
				System.out.printf("Saldo: R$ %.2f ", saldo);
				break;
				
			case 2:
				System.out.println("Valor: R$ ");
				valor = leia.nextFloat();
				System.out.println("Operação - Saque ");
				if(saldo > valor) {
					saldo -= valor;
					System.out.printf("Novo saldo: R$ %.2f ", saldo);
					
				} else {
					System.out.println("Saldo Insuficiente!");
				}
				break;
				
			case 3:
				System.out.println("Valor: R$ ");
				valor = leia.nextFloat();
				System.out.println("Operação - Depósito ");
				saldo += valor;
				System.out.printf("Novo saldo: R$ %.2f ", saldo);
				break;
				
			default:
				System.out.println("Valor: R$ ");
				valor = leia.nextFloat();
				System.out.println("Operação Inválida!");
				
		}
	}

}
