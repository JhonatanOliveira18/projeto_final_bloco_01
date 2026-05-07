package ecommerce_jhonsalgados.repository;

import ecommerce_jhonsalgados.model.Produto;

public interface IProdutoRepository {
	
	public void cadastrarProduto(Produto produto);
	
	public void listarTodosProdutos();

	public void atualizarProduto(Produto produto);

	public void deletarProduto(int id);
	
	public void procurarPorId(int id);

}
