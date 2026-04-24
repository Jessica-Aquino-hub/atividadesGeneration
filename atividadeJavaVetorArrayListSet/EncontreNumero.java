package atividadeJavaVetorArrayListSet;

import java.util.Arrays;
import java.util.Scanner;

public class EncontreNumero {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int vetorNumero[] = {2, 5, 1, 3, 4, 9, 7, 8, 10, 6}, numero, posicao;
		
		System.out.print("Digite o número que você deseja encontrar: ");
		numero = leia.nextInt();
		
		Arrays.sort(vetorNumero); //ordena os elementos, binarySearch funciona apenas com esse comando anteriormente.
		posicao = Arrays.binarySearch(vetorNumero, numero);//procura a posicao do numero na array
		
		if (posicao >= 0 ) 
			System.out.println("O número "+ numero + " foi encontrado e está na Posição: " + posicao);
		 else
			System.out.println("Número "+ numero + " não foi encontrado! ");
		
				
	}
}

