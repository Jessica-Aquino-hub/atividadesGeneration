package atividadeJavaColletion;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ExercicioFila {

	public static void main(String[] args) {
		int opcao;
		String nome;
		Queue<String> filaNome = new LinkedList<String>();
		Scanner leia = new Scanner(System.in);

		System.out.println("****************************************************** \n");
		System.out.println("1 - Adicionar Cliente na Fila ");
		System.out.println("2 - Listar todos os Clientes ");
		System.out.println("3 - Retirar Cliente da Fila ");
		System.out.println("0 - Sair  \n");
		System.out.println("****************************************************** ");
		System.out.println("Entre com a opção desejada ");
		System.out.println("Digite uma opção: ");
		opcao = leia.nextInt();

	while (opcao != 0) // faz rodar até pessoa querer sair
		switch (opcao) {
		case 1:
			System.out.println("Digite o nome: ");
			nome = leia.next(); 
			filaNome.add(nome);
			System.out.println("Fila: " + filaNome);
			System.out.println("Cliente Adicionado!");
			System.out.println("Digite uma opção: ");
			opcao = leia.nextInt();
			continue;
		case 2:
			System.out.println("Lista de Clientes na Fila: ");
			System.out.println(filaNome);
			System.out.println("Digite uma opção: ");
			opcao = leia.nextInt();
		case 3:
			if (filaNome.size() == 0) {
				System.out.println("A Fila está vazia! ");
			} else {
				filaNome.remove();
				System.out.println("Fila: " + filaNome);
				System.out.println("O Cliente foi Chamado! ");
				System.out.println("Digite uma opção: ");
				opcao = leia.nextInt();
			
			}
			
		}
	System.out.println("Programa Finalizado!");
	}

}
