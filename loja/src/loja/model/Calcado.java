package loja.model;

public class Calcado extends Produto{
	
	//ATRIBUTOS DE CALÇADOS
		private int numeracao;
	
	public Calcado(String nome, int id, int tipo, String marca, float preco, int estoque, int numeracao) {
		super(nome, id, tipo, marca, preco, estoque);
		this.numeracao = numeracao;
	}

	//GET AND SET
	public int getNumeracao() {
		return numeracao;
	}
	public void setNumeracao(int numeracao) {
		this.numeracao = numeracao;
	}

	//SOBRESCREVER VISUALIZAR
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("\nNumeração do calçado: " +this.numeracao);
		System.out.println();
	}
	
	

}
