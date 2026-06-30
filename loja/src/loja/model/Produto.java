package loja.model;

public abstract class Produto {
	
	//ATRIBUTOS DE PRODUTO
	private String nome;
	private int id;
	private int tipo;
	private String marca;
	private float preco;
	private int estoque;
	
	//MÉTODOS CONSTRUTORES
	public Produto(String nome, int id, int tipo, String marca, float preco, int estoque) {
		super();
		this.nome = nome;
		this.id = id;
		this.tipo = tipo;
		this.marca = marca;
		this.preco = preco;
		this.estoque = estoque;
	}

	//MÉTODOS GETTERS AND SETTERS
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	public int getTipo() {
		return tipo;
	}
	public void setTipo(int tipo) {
		this.tipo = tipo;
	}

	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}

	public float getPreco() {
		return preco;
	}
	public void setPreco(float preco) {
		this.preco = preco;
	}

	public int getEstoque() {
		return estoque;
	}
	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}
	
	//MÉTODO VISUALIZAR
	public void visualizar() {
		String tipo = "";
		
		switch(this.tipo) {
		case 1 -> tipo = "Roupa";
		case 2 -> tipo = "Calçado";
		}
		System.out.println("┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
		System.out.println("│ ➤ Dados do produto     ");
		System.out.println("┖━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛");		
		System.out.println("Nome do produto:   " +this.nome);
		System.out.printf("ID do produto: %d", this.id);
		System.out.printf("%nTipo: %s", tipo);
		System.out.printf("%nMarca: %s", this.marca);
		System.out.printf("%nPreço: R$%.2f", this.preco);
		System.out.printf("%nDisponível no estoque: %d", this.estoque);
		
	}
	
	
	
}
