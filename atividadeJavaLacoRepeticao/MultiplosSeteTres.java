package atividadeJavaLacoRepeticao;

import java.util.Scanner;
//N pronto
public class MultiplosSeteTres {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num1, num2, contador;
		
		System.out.print("Digite o primeiro número do intervalo: ");
		num1 = leia.nextInt();
		System.out.print("Digite o último número do intervalo: ");
		num2 = leia.nextInt();
		
		if(num1 > num2) {
			System.out.println("Intervalo Inválido!");
		}
		for(contador = num1 ;contador <= num2; num1++) { //N print valor negativo
			
			if(contador % 3 == 0 && contador % 5 == 0) {
				System.out.println("\n" + contador + " é um múltiplo de 3 e 5");
				
			}
		}
	}

}
