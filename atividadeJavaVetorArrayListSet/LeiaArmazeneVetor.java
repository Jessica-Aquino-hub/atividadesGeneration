package atividadeJavaVetorArrayListSet;
//nao Pronto
import java.util.Arrays;
import java.util.Scanner;

public class LeiaArmazeneVetor {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int vetorNumero[] = new int[10], numPar[] = new int[10], numImpar[] = new int[10], soma;
		double media;
		
		for(int contador = 0; contador < vetorNumero.length; contador++) {
			vetorNumero[contador] = leia.nextInt();
			
			Arrays.sort(vetorNumero);
			if(vetorNumero[contador] % 2 == 0) {
				Arrays.fill(numPar, contador);
				
				
			}
			//System.println(numPar[contador]);
		}
		
		
		
	}

}
