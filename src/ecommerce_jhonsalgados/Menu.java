package ecommerce_jhonsalgados;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

	private static Scanner e = new Scanner(System.in);

	public static void main(String[] args) {

		int opcao;

		while (true) {
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                  JHON SALGADOS 😋                    ");
			System.out.println("                                                      ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar Produto                    ");
			System.out.println("            2 - Listar todos os produtos             ");
			System.out.println("            3 - Atualizar produto                    ");
			System.out.println("            4 - Apagar produto                       ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");

			try {

				opcao = e.nextInt();
				e.nextLine();

				if (opcao == 0) {
					System.out.println("Saindo...\nPrograma encerrado.");
					sobre();
					System.exit(0);
				}

				switch (opcao) {
				case 1:
					System.out.print("\nCadastrar:\n");
					keyPress();
					break;
				case 2:
					System.out.println("\nListar:\n");
					keyPress();
					break;
				case 3:
					System.out.println("\nAtualizar\n");
					keyPress();
					break;
				case 4:
					System.out.println("\nApagar\n");
					keyPress();
					break;
				default:
					System.out.println("Opção inválida");
					keyPress();
				}

			} catch (InputMismatchException er) {
				System.err.println("\nERRO: Opção inválida.\nDigite apenas valores númericos entre 0-4.\n");
				e.nextLine();
			}

		}

	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Jhonatan Oliveira");
		System.out.println("Generation Brasil - jhonatanj@genstudents.org");
		System.out.println("https://github.com/JhonatanOliveira18/projeto_final_bloco_01");
		System.out.println("*********************************************************");
	}

	public static void keyPress() {
		System.out.println("\n\nPressione Enter para Continuar...");
		e.nextLine();
	}

}
