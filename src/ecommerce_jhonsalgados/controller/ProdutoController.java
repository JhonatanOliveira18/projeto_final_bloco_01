package ecommerce_jhonsalgados.controller;

import java.util.ArrayList;
import java.util.List;

import ecommerce_jhonsalgados.model.Produto;
import ecommerce_jhonsalgados.repository.IProdutoRepository;

public class ProdutoController implements IProdutoRepository {

	private List<Produto> listaProdutos = new ArrayList<Produto>();
	int numeroId = 0;

	@Override
	public void cadastrarProduto(Produto produto) {
		listaProdutos.add(produto);
		System.out.println("\nO produto " + produto.getNome() + " foi cadastrado com sucesso! ");

	}

	@Override
	public void listarTodosProdutos() {
		for (var produto : listaProdutos) {
			produto.visualizar();
		}

	}

	@Override
	public void atualizarProduto(Produto produto) {
		var buscaProduto = buscarNaCollection(produto.getId());
		
		if(buscaProduto != null) {
			listaProdutos.set(listaProdutos.indexOf(buscaProduto), produto);
			System.out.printf("O produto número %d foi atualizada com sucesso!%n", produto.getId());
		}else{
			System.out.printf("O produto número: %d não foi encontrada!%n", numeroId);
		}
		
		
	}

	@Override
	public void deletarProduto(int id) {
		var produto = buscarNaCollection(id);

		if (produto != null) {
			if (listaProdutos.remove(produto) == true) {
				System.out.printf("O produto número: %d foi deletada com sucesso!%n", id);
			}
		} else {
			System.out.printf("O produto número: %d não foi encontrada!%n", id);
		}

	}

	@Override
	public void procurarPorId(int numeroId) {
		var produto = buscarNaCollection(numeroId);

		if (produto != null) {
			produto.visualizar();
		} else {
			System.out.println("\nO produto ID: " + numeroId + " não foi encontrado!");
		}
	}

	public int gerarNumero() {
		return ++numeroId;
	}

	public Produto buscarNaCollection(int id) {
		for (var produto : listaProdutos) {
			if (produto.getId() == id) {
				return produto;
			}
		}
		return null;
	}

}

