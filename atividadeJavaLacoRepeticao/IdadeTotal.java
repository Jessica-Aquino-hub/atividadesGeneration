package atividadeJavaLacoRepeticao;

import java.util.Scanner;

public class IdadeTotal {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int idade = 0, pessoaMaior = 0, pessoaMenor = 0;
		
		while(idade != -1) {
			
			System.out.println("Digite uma idade: ");
			idade = leia.nextInt();
			if(idade < 0) {
				break;
			} else if(idade > 50) {
				pessoaMaior++;
			} else if(idade < 21) {
				pessoaMenor++;
			}
			
		}
		
		System.out.println("Total de pessoas menores de 21: " + pessoaMenor);
		System.out.println("Total de pessoas maiores de 50: " + pessoaMaior);
		
	}

}
