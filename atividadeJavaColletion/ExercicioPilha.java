package atividadeJavaColletion;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ExercicioPilha {

	public static void main(String[] args) {
		int opcao;
		String nomeLivro;
		Deque<String> pilhaLivro = new ArrayDeque<String>();
		Scanner leia = new Scanner(System.in);

		System.out.println("****************************************************** \n");
		System.out.println("1 - Adicionar Livro na pilha ");
		System.out.println("2 - Listar todos os Livros ");
		System.out.println("3 - Retirar Livro da pilha ");
		System.out.println("4 - Ver o tamanho da pilha de Livros ");
		System.out.println("0 - Sair  \n");
		System.out.println("****************************************************** ");
		System.out.println("Entre com a opção desejada ");
		System.out.println("Digite uma opção: ");
		opcao = leia.nextInt();

		while (opcao != 0) {
			switch (opcao) {
			case 1:
				System.out.println("Digite o nome: ");
				leia.skip("\\R?"); // ignora a quebra de linha antes do nextLine.|| numero depois String
				nomeLivro = leia.nextLine();
				pilhaLivro.push(nomeLivro);
				System.out.println("Digite uma opção: ");
				opcao = leia.nextInt();
				break;
				
			case 2:
				System.out.println("Pilha: ");
				System.out.println(pilhaLivro);
				System.out.println("Digite uma opção: ");
				opcao = leia.nextInt();
				break;

			case 3:
				if(pilhaLivro.size() == 0 ) {
					System.out.println("A pilha está vazia!"); //verifica se está vazia
					System.out.println("Digite uma opção: ");
					opcao = leia.nextInt();          
				}
					pilhaLivro.pop();
					System.out.println("O livro foi reitrado da pilha");
					System.out.println("Digite uma opção: ");
					opcao = leia.nextInt();
					break;
			case 4:
				System.out.println("O tamanho da sua pilha é de : "+ pilhaLivro.size());
					if(pilhaLivro.size() >= 5) 
					{
						System.out.println("Que pilha grande! :0");
						System.out.println("Digite uma opção: ");
						opcao = leia.nextInt();	
					}
				break;
				
			default:
				System.out.println("Opção não disponível! tente novamente");
				System.out.println("Digite uma opção: ");
				opcao = leia.nextInt();
				break;
			}

		}
		System.out.println("Programa Finalizado! ");
	}

}
