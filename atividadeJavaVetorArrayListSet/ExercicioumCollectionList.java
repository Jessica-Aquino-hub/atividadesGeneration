package atividadeJavaVetorArrayListSet;

import java.util.ArrayList;
import java.util.Scanner;

public class ExercicioumCollectionList {

	public static void main(String[] args) {
		
	ArrayList<String> cores = new ArrayList<String>();
	String cor;
	Scanner leia = new Scanner(System.in);
	
	for(int contador = 1; contador <= 5; contador++) {
		cor = leia.next();
		cores.add(cor); // add cor em cores
	}
		System.out.println("Listar todas as cores: "); 
		System.out.println(cores);
		
	
		System.out.println("Ordenar as cores: "); 
		cores.sort(null);
		System.out.println(cores);
	
	
	}

}
