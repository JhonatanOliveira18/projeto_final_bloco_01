package ecommerce_jhonsalgados.model;

public class Salgado extends Produto {
	
	private String recheio;

	public Salgado(int id, String nome, int tipo, double preco, String recheio) {
		super(id, nome, tipo, preco);
		this.recheio = recheio;
	}

	public String getRecheio() {
		return recheio;
	}

	public void setRecheio(String recheio) {
		this.recheio = recheio;
	}
	
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Recheio: " + this.recheio);
	}

}
