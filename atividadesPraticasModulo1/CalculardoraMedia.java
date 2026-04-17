package atividadesPraticasModulo1;

import java.util.Scanner;

public class CalculardoraMedia {

	public static void main(String[] args) {
		//declarando variaveis 
		Scanner leia = new Scanner(System.in);
		float not1, not2, not3, not4, media;
		
		//entrada de dados
		System.out.println("Digite a nota 1: ");
		not1 = leia.nextFloat();
		System.out.println("Digite a nota 2: ");
		not2 = leia.nextFloat();
		System.out.println("Digite a nota 3: ");
		not3 = leia.nextFloat();
		System.out.println("Digite a nota 4: ");
		not4 = leia.nextFloat();
		
		//processamento
		media = (not1+not2+not3+not4)/4;
		 
		
		//saida de dados
		System.out.printf("A média é de: %.1f ", media);
	
	}

}
