package atividadeJavaLacoRepeticao;
//N pronto
import java.util.Scanner;

public class BancoTalentos {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int idade, idGenero, pesoDev, numBack = 0, numMFront= 0, numHMobile = 0, numBFullStack = 0, totalPessoa = 0;
		double mediaIdade = 0;
		String pergunta;
		
		System.out.println("Idade: ");
		idade = leia.nextInt();
		
		System.out.println("Identidade de Gênero: ");
		idGenero = leia.nextInt();
		
		System.out.println("Pessoa Desenvolvedora: ");
		pesoDev = leia.nextInt();
		
		System.out.println("Deseja continuar (S/N): ");
		pergunta = leia.next();
		
		while(!pergunta.equalsIgnoreCase("n")) {
			if(idGenero == 1 || idGenero == 4) {
				if(pesoDev == 2) {
					numMFront++;
					totalPessoa++;
				} else if(pesoDev == 1) {
					numBack++;
					totalPessoa++;
				}
			if(idGenero == 2 || idGenero == 5) {
				if(pesoDev == 1) {
					numBack++;	
					totalPessoa++;
				} else if(pesoDev == 3) {
					if(idade > 40) {
						numHMobile++;
						totalPessoa++;
					}
					
				}
			} if(idGenero == 4) {
				if(pesoDev == 4) {
					if(idade < 30) {
						numBFullStack++;
						totalPessoa++;
					}
				}
			}
				totalPessoa++;
			}
			
			System.out.println("Deseja continuar (S/N): ");
			pergunta = leia.next();
			
			System.out.println("Total de pessoas desenolvedoras Backend: "+ numBack);
			System.out.println("Total de Mulheres Cis e Trans desenvolvedoras Fronted: "+ numMFront);
			System.out.println("Total de Homesn cis e Trans desenvolvedores Mobile maiores de 40 anos: " + numHMobile);
			System.out.println("Total de pessoas Não Binárias desenvolvedoras FullStack menores de 30 anos: " + numBFullStack);
			System.out.println("O número total de pessoas que respoderam à pesquisa: " + totalPessoa);
			System.out.println("A média de idade das pessoas que responderam à pesquisa: " + mediaIdade);
			
			
			
			
		}
		

	}

}
