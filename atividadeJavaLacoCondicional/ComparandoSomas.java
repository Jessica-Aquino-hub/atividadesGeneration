package atividadeJavaLacoCondicional;

import java.util.Scanner;

public class ComparandoSomas {
	public static void main(String[] args) {

	Scanner leia = new Scanner(System.in);
	int numA, numB, numC, soma;
	
	System.out.println("Digite o número A: ");
	numA = leia.nextInt();
	
	System.out.println("Digite o número B: ");
	numB = leia.nextInt();
	
	System.out.println("Digite o número C: ");
	numC= leia.nextInt();
	
	soma = numA + numB;
	
	if(soma > numC) {
		System.out.println("A soma de A + B é Maior do que C.");
		
	} else if(soma == numC) {
		System.out.println("A Soma de A + B é igual a C.");
	} else{
		System.out.println("A Soma de A + B é Menor do que C.");
	}
	
	
	
}
	}