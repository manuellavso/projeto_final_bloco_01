package loja.model;

public class Roupa extends Produto {

	//ATRIBUTOS DE ROUPA
	char tamanho;
	String cor;
	
	//MÉTODOS CONSTRUTORES
	public Roupa(String nome, int id, int tipo, String marca, float preco, int estoque, char tamanho, String cor) {
		super(nome, id, tipo, marca, preco, estoque);
		this.tamanho = tamanho;
		this.cor = cor;
	}

	//GETTERS AND SETTERS
	public char getTamanho() {
		return tamanho;
	}
	public void setTamanho(char tamanho) {
		this.tamanho = tamanho;
	}

	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	
	//SOBRESCREVER VISUALIZAR
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("\nTamanho da roupa: " +this.tamanho);
		System.out.println("Cor da roupa: " +this.cor);
		System.out.println();
	}

	
}
