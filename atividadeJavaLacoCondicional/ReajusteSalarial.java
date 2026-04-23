package atividadeJavaLacoCondicional;

import java.util.Scanner;

public class ReajusteSalarial {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		String nomeC;
		int codigoColaborador;
		float salario;
		double salarioNovo;

		System.out.print("Nome do Colaborador: ");
		nomeC = leia.nextLine();
		System.out.println("Cargo: ");
		codigoColaborador = leia.nextInt();
		System.out.print("Salário: R$ ");
		salario = leia.nextFloat();

		switch (codigoColaborador) {
		case 1:
			salarioNovo = (0.1 * salario) + salario;
			System.out.println("Nome do Colaborador: " + nomeC);
			System.out.println("Cargo: Gerente");
			System.out.printf("Salário: R$ %.2f ", salarioNovo);
			break;
		case 2:
			salarioNovo = (0.07 * salario) + salario;
			System.out.println("Nome do Colaborador: " + nomeC);
			System.out.println("Cargo: Vendedor");
			System.out.printf("Salário: R$ %.2f ", salarioNovo);
			break;
		case 3:
			salarioNovo = (0.09 * salario) + salario;
			System.out.println("Nome do Colaborador: " + nomeC);
			System.out.println("Cargo: Supervisor");
			System.out.printf("Salário: R$ %.2f ", salarioNovo);
			break;
		case 4:
			salarioNovo = (0.06 * salario) + salario;
			System.out.println("Nome do Colaborador: " + nomeC);
			System.out.println("Cargo: Motorista");
			System.out.printf("Salário: R$ %.2f ", salarioNovo);
			break;
		case 5:
			salarioNovo = (0.05 * salario) + salario;
			System.out.println("Nome do Colaborador: " + nomeC);
			System.out.println("Cargo: Estoquista");
			System.out.printf("Salário: R$ %.2f ", salarioNovo);
			break;
		case 6:
			salarioNovo = (0.08 * salario) + salario;
			System.out.println("Nome do Colaborador: " + nomeC);
			System.out.println("Cargo: Técnico de TI");
			System.out.printf("Salário: R$ %.2f ", salarioNovo);
			break;
		
		default:
			System.out.println("Opçõa inválida!");
			break;
		}
	}

}
