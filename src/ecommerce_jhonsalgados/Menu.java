package ecommerce_jhonsalgados;

import java.util.InputMismatchException;
import java.util.Scanner;

import ecommerce_jhonsalgados.controller.ProdutoController;
import ecommerce_jhonsalgados.model.Bebida;
import ecommerce_jhonsalgados.model.Produto;
import ecommerce_jhonsalgados.model.Salgado;

public class Menu {

	private static Scanner e = new Scanner(System.in);
	private static ProdutoController produtos = new ProdutoController();

	public static void main(String[] args) {

		e.useLocale(java.util.Locale.US);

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
					cadastrarProdutos();
					break;
				case 2:
					listarProdutos();
					break;
				case 3:
					atualizarProdutos();
					break;
				case 4:
					deletarProdutos();
					break;
				default:
					System.err.println("Opção inválida");
				}
				keyPress();

			} catch (InputMismatchException er) {
				System.err.println(
						"\nERRO: Opção inválida.\nDigite apenas valores númericos entre 0-4 para opção desejada\ne ponto para os valores decimais.");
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

	private static void cadastrarProdutos() {
		System.out.println("\n==== Cadastrar Produto ====\n\nNome:");
		String nome = e.nextLine();
		System.out.print("\nPreço (R$): ");
		double preco = e.nextDouble();
		e.nextLine();

		int tipo;
		do {
			System.out.print("\nTipo (1-Salgado / 2-Bebida): ");
			tipo = e.nextInt();
		} while (tipo < 1 || tipo > 2);

		if (tipo == 1) {
			System.out.print("\nRecheio: ");
			e.nextLine();
			String recheio = e.nextLine();
			produtos.cadastrarProduto(new Salgado(produtos.gerarNumero(), nome, tipo, preco, recheio));

		} else {
			System.out.print("\nSabor: ");
			e.nextLine();
			String sabor = e.nextLine();
			System.out.print("\nRecipiente (1-Garrafa / 2-Lata): ");
			int recipiente = e.nextInt();
			System.out.print("\nCategoria (1-Suco / 2-Refri): ");
			int categoria = e.nextInt();
			produtos.cadastrarProduto(
					new Bebida(produtos.gerarNumero(), nome, tipo, preco, sabor, recipiente, categoria));
		}
	}

	private static void listarProdutos() {
		System.out.println("\n=== Listar todos os produtos ===\n\n");
		produtos.listarTodosProdutos();
	}

	private static void atualizarProdutos() {
		System.out.println("\n=== Atualizando produto ===\n\nDigite o número do produto:");
		int id = e.nextInt();

		Produto produtoBuscado = produtos.buscarNaCollection(id);

		if (produtoBuscado != null) {

			int tipo = produtoBuscado.getTipo();

			System.out.print("Digite o Novo Nome: ");
			e.nextLine();
			String nome = e.nextLine();

			System.out.print("Digite o Novo Preço (R$): ");
			double preco = e.nextDouble();

			switch (tipo) {
			case 1:
				System.out.print("Digite o Novo Recheio: ");
				e.nextLine();
				String recheio = e.nextLine();

				produtos.atualizarProduto(new Salgado(id, nome, tipo, preco, recheio));
				break;
			case 2:
				System.out.print("Digite o Novo Sabor: ");
				e.nextLine();
				String sabor = e.nextLine();

				System.out.print("Novo Recipiente (1-Garrafa / 2-Lata): ");
				int recipiente = e.nextInt();

				System.out.print("Nova Categoria (1-Suco / 2-Refri): ");
				int categoria = e.nextInt();

				produtos.atualizarProduto(new Bebida(id, nome, tipo, preco, sabor, recipiente, categoria));
				break;
			default:
				System.err.println("Operação inválida.");
			}
		} else {
			System.out.println("\nProduto com ID: " + id + " não encontrado!");
		}
	}

	private static void deletarProdutos() {
		System.out.print("\n=== Deletar Produto ===\n\nDigite o número do produto: ");
		int numero = e.nextInt();
		e.nextLine();

		System.out.print("\nTem certeza que deseja excluir este produto? (S/N): ");
		String confirmacao = e.nextLine();

		if (confirmacao.equalsIgnoreCase("S")) {
			produtos.deletarProduto(numero);
		} else {
			System.out.println("\nOperação cancelada.");
		}
	}

}
