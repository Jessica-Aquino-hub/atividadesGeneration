package atividadeJavaLacoRepeticao;

import java.util.Scanner;

public class TotalParImpar {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num, contador, totalPar = 0, totalImpar = 0;
		
		for(contador = 1; contador <= 10; contador++ ) {
			System.out.println("Digite o "+ contador + "° número:");
			num = leia.nextInt();
			
			if(num%2 == 0) {
				totalPar++;
			} else {
				totalImpar++;
			}
		}
		System.out.println("Total de números pares: " + totalPar);
		System.out.println("Total de números ímpares: " + totalImpar);
		
	}

}
