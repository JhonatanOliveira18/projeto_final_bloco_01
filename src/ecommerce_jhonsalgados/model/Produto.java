package ecommerce_jhonsalgados.model;

public abstract class Produto {

	private int id;
	private String nome;
	private int tipo;
	private double preco;

	public Produto(int id, String nome, int tipo, double preco) {
		this.id = id;
		this.nome = nome;
		this.tipo = tipo;
		this.preco = preco;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getTipo() {
		return tipo;
	}

	public void setTipo(int tipo) {
		this.tipo = tipo;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public void visualizar() {

		String tipoProduto = "";

		switch (this.tipo) {
		case 1:
			tipoProduto = "Salgado";
			break;
		case 2:
			tipoProduto = "Bebida";
			break;
		}

		System.out.println("\n\n***********************************************************");
		System.out.println("Dados do Produto:");
		System.out.println("***********************************************************");
		System.out.println("ID: " + this.id);
		System.out.println("Nome: " + this.nome);
		System.out.println("Tipo do produto: " + tipoProduto);
		System.out.printf("Valor: R$ %.2f%n", this.preco);
	}

}
