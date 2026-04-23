package atividadeJavaLacoCondicional;

import java.util.Scanner;

public class CalculadoraSimples {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		float numero1, numero2, resultado;
		int operacao;
		
		System.out.println("Digite o 1° número: ");
		numero1 = leia.nextFloat();
		System.out.println("Digite o 2° número: ");
		numero2 = leia.nextFloat();
		System.out.println("Operação: ");
		operacao = leia.nextInt();
		
		switch(operacao) {
		case 1 : 
			resultado = numero1 + numero2;
			System.out.printf(numero1 + " + " + numero2 + " = %.1f ", resultado);
			break;
			
		case 2 : 
			resultado = numero1 - numero2;
			System.out.printf(numero1 + " - " + numero2 + " = %.1f ", resultado);
			break;

		case 3 : 
			resultado = numero1 * numero2;
			System.out.printf(numero1 + " * " + numero2 + " = %.1f ", resultado);
			break;
			
		case 4 : 
			resultado = numero1 / numero2;
			System.out.printf(numero1 + " / " + numero2 + " = %.1f ", resultado);
			break;
		
		default: 
			System.out.println("Operação inválida!");
		}
		
	}

}
