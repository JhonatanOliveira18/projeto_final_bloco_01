package ecommerce_jhonsalgados.model;

public class Bebida extends Produto {
	
	private String sabor;
	private int tipoRecipiente;
	private int tipoBebida;

	public Bebida(int id, String nome, int tipo, double preco, String sabor, int tipoRecipiente, int tipoBebida) {
		super(id, nome, tipo, preco);
		this.sabor = sabor;
		this.tipoRecipiente = tipoRecipiente;
		this.tipoBebida = tipoBebida;
	}

	public String getSabor() {
		return sabor;
	}

	public void setSabor(String sabor) {
		this.sabor = sabor;
	}

	public int getTipoRecipiente() {
		return tipoRecipiente;
	}

	public void setTipoRecipiente(int tipoRecipiente) {
		this.tipoRecipiente = tipoRecipiente;
	}

	public int getTipoBebida() {
		return tipoBebida;
	}

	public void setTipoBebida(int tipoBebida) {
		this.tipoBebida = tipoBebida;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		
		String recipiente = "";
		
	    switch(this.tipoRecipiente) {
	        case 1: 
	        	recipiente = "Garrafa";
	        	break;
	        case 2:
	        	recipiente = "Latinha";
	        	break;
	        default: 
	        	recipiente = "Opção inexistente.";
	    }
	    
	    String categoriaBebida = "";
	    switch(this.tipoBebida) {
	        case 1:
	        	categoriaBebida = "Suco";
	        	break;
	        case 2: 
	        	categoriaBebida = "Refrigerante";
	        default: 
	        	categoriaBebida = "Opção inexistente.";
	    }
		
		System.out.println("Sabor da bebida: " + this.sabor);
		System.out.println("Recipiente: " + recipiente);
		System.out.println("Tipo da bebida: " + categoriaBebida);
	}
	
	
	
	
	
	
}
