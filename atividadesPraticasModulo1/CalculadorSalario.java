package atividadesPraticasModulo1;

import java.util.Scanner;

public class CalculadorSalario {

	public static void main(String[] args) {
		//declarando variáveis 
		float salario, abono, novoSalario;
		Scanner leia = new Scanner(System.in);
		
		//entrada de dados
		System.out.println("Digite o Salário: ");
		salario = leia.nextFloat();
		
		System.out.println("Digite seu Abono: ");
		abono = leia.nextFloat();
		
		//processamento
		novoSalario = salario + abono;
		
		//saida de dados 
		System.out.printf("Novo salário é de: %.2f ", novoSalario); 
		
		
		

	}

}
