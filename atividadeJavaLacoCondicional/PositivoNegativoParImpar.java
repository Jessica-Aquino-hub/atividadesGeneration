package atividadeJavaLacoCondicional;

import java.util.Scanner;

public class PositivoNegativoParImpar {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num, res;
		
		System.out.println("Digite um número: ");
		num = leia.nextInt();
		
		res = num%2;
		
		if(num > 0 && res == 0) {
			System.out.println("O número " + num + " é par e positivo!");
		} else if(num > 0 && res != 0) {
			System.out.println("O número " + num + " é ímpar e positivo!");
			
		} else if(num < 0 && res == 0) {
			System.out.println("O número " + num + " é par e negativo!");
			
		} else {
			System.out.println("O número " + num + " é ímpar e negativo!");
		}
		
	}

}
