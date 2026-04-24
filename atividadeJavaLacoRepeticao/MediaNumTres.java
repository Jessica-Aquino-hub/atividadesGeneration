package atividadeJavaLacoRepeticao;

import java.util.Scanner;

public class MediaNumTres {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num; 
		float media = 0, soma = 0; 
		int quantidade = 0; 

		do {
			System.out.println("Digite um número: ");
			num = leia.nextInt();
			if( num % 3 == 0) {
				soma += num;
				if(num != 0) {
					quantidade++;
				}
			}
			
		}while (num != 0);
		
		media = (soma/quantidade);	
		System.out.printf("A média de todos os números múltiplos de 3 é: %.1f ", media);
		
	}

}
