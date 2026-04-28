package atividadeJavaVetorArrayListSet;

import java.util.ArrayList;
import java.util.Scanner;

public class ExercicioDoisArrayList {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num;
		ArrayList<Integer> numeros = new ArrayList<Integer>();
		
		for (int contador = 0; contador < 10; contador++) {
			num = leia.nextInt();
			numeros.add(num);
		}
		
		System.out.println("Digite o número que você deseja encontrar: ");
		num = leia.nextInt();
		
		if(numeros.contains(num) == true) {
			System.out.println("O número " + num + " está localizado na posição: " + numeros.indexOf(num));
			
		} else {
			System.out.println("O número "+ num + " não foi encontrado!");
		}
		
	}

}
