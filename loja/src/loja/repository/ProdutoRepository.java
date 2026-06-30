package loja.repository;

import loja.model.Produto;

public interface ProdutoRepository {
	
	//MÉTODOS CRUD - CREATE, READ, UPDATE AND DELETE
		public void cadastrarProduto(Produto produto);
		public void listarTodos();
		public void consultarID(int id);
		public void atualizarProduto(Produto produto);
		public void deletarProduto(int iD);

}
