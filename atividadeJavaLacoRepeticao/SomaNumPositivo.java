package atividadeJavaLacoRepeticao;

import java.util.Scanner;

public class SomaNumPositivo {

	public static void main(String[] args) {
	Scanner leia = new Scanner(System.in);
	int soma = 0, num, num2;
	
	do {
		System.out.println("Digite um número: ");
		num = leia.nextInt();
		if(num > 0) {
			soma += num;	
		}
		
	} while(num != 0); 
	
 System.out.println("A soma dos números positivos é: " + soma);
	}

}
