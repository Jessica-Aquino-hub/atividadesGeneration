package atividadeJavaVetorArrayListSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ExercicioDoisSet {

	public static void main(String[] args) {
		Set<Integer> setNumeros = new HashSet<Integer>();
		Scanner leia = new Scanner(System.in);
		int num;
		
		for (int contador = 0; contador < 10; contador++) {
			num = leia.nextInt();
			setNumeros.add(num);
		}
		
		System.out.println("Digite o número que você deseja encontrar: ");
		num = leia.nextInt();
		
		if(setNumeros.contains(num) == true ) {
			System.out.println("O número " + num + " foi encontrado!");
		} else {
			System.out.println("O número " + num + " não foi encontrado!");
		}

	}

}
