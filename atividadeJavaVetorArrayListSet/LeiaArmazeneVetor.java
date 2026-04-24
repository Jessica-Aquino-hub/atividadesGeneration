package atividadeJavaVetorArrayListSet;

import java.util.Scanner;

public class LeiaArmazeneVetor {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int vetorNumero[] = new int[10], numPar, numImpar, soma;
		double media;
		
		for(int contador = 0; contador < vetorNumero.length; contador++) {
			vetorNumero[contador] = leia.nextInt();
			
		}
		for(int contador = 0; contador < 10; contador++) {
			System.out.println(vetorNumero[contador]);	
		}
		
	}

}
