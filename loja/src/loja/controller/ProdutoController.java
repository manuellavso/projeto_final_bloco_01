package loja.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import loja.model.Produto;
import loja.repository.ProdutoRepository;

public class ProdutoController implements ProdutoRepository{
	
	//CRIAR UMA LIST PRODUTO
	private List<Produto> listaProdutos = new ArrayList<Produto>();
	int id = 0;
	
	//1.CADASTRAR
	@Override
	public void cadastrarProduto(Produto produto) {
		listaProdutos.add(produto);
		System.out.println("Oba, o produto que possui ID " +produto.getId()+ " foi cadastrado com sucesso!");
	}

	//2.LISTAR TODOS OS PRODUTOS
	@Override
	public void listarTodos() {
		listaProdutos.forEach(produto -> produto.visualizar());		
	}

	//3. CONSULTAR POR ID
	@Override
	public void consultarID(int id) {
		Optional<Produto> produto = buscarNaCollection(id);
		if(produto.isPresent())
			produto.get().visualizar();
		else
			System.out.println("O produto com o ID " +id+ " não foi encontrado.");		
	}

	//4. ATUALIZAR
	@Override
	public void atualizarProduto(Produto produto) {
		Optional<Produto> buscaProduto = buscarNaCollection(produto.getId());
		if(buscaProduto.isPresent()) {
			listaProdutos.set(listaProdutos.indexOf(buscaProduto.get()), produto);
			System.out.println("O produto com ID " +produto.getId()+ " foi atualizado com sucesso!");
		} 
		else
			System.out.println("O produto com ID " +produto.getId()+ " não foi encontrado.");		
	}

	//5. DELETAR
	@Override
	public void deletarProduto(int id) {
		Optional<Produto> produto = buscarNaCollection(id);
		if(produto.isPresent()) {
			if(listaProdutos.remove(produto.get()));
			System.out.println("O produto com ID " +id+ " foi excluído com sucesso!");
		}
		else
			System.out.println("O produto com ID " +id+ " não foi encontrado.");		
	}
	
	
	//MÉTODO AUXILIAR AUTO NUMERAÇÃO ID
	public int gerariD(int valor) {
		return ++id;
	}
	
	//MÉTODO ENCONTRAR PRODUTO POR ID
	public Optional<Produto> buscarNaCollection(int id){
		for(var produto : listaProdutos) {
			if(produto.getId() == id)
				return Optional.of(produto);
		}
		return Optional.empty();
	}

}
