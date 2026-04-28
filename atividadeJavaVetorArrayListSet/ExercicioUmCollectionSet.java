package atividadeJavaVetorArrayListSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ExercicioUmCollectionSet {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		Set<Integer> setNumeros = new HashSet<Integer>();
		int num;
		
		for (int contador = 0; contador < 10; contador++) {
			num = leia.nextInt();
			setNumeros.add(num);
		}
		System.out.println("Listar dados do Set: " + setNumeros);
	
	}

}
