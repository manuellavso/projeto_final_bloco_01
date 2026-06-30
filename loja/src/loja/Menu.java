package loja;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;

import loja.controller.ProdutoController;
import loja.model.Calcado;
import loja.model.Produto;
import loja.model.Roupa;
import loja.util.Cores;
import loja.exception.TamanhoInvalidoException;

public class Menu {
	//IMPORTAÇÕES
	private static final Scanner leia = new Scanner(System.in);
	private static final ProdutoController  produtoController = new ProdutoController();


	public static void main(String[] args) {

		char continua = 'S';
		int opcao;
		produtoTeste();

		while(continua == 'S') {
			System.out.printf(Cores.ANSI_PURPLE_BACKGROUND_BRIGHT, Cores.TEXT_BLACK);
			System.out.println("┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓   ");
			System.out.println("│	➤ Boutique Vittoria   	 	");
			System.out.println("┝━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┨   ");
			System.out.println("│1 - Cadastrar produto			");
			System.out.println("│2 - Listar todos os produtos		");
			System.out.println("│3 - Consultar produto pelo ID		");
			System.out.println("│4 - Atualizar produto			");
			System.out.println("│5 - Deletar produto			");
			System.out.println("│0 - Sair				");	
			System.out.println("┖━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛   ");
			System.out.println(Cores.TEXT_RESET);
			System.out.print(" ➤ Digite a opção desejada: ");
			try {
				opcao = leia.nextInt();
				leia.nextLine();
			}catch(InputMismatchException e) {
				opcao = -1;
				System.out.println("Digite um número inteiro entre 0 e 5.");
				leia.nextLine();
			}
		
			switch(opcao) {
			case 0: //FECHAR PROGRAMA
				encerrar();
				break;
			
			case 1:
				System.out.println("➤ Cadastrar produto");
				cadastrarProduto();
				break;
				
			case 2:
				System.out.println("➤ Listar todos os produtos");
				listarProdutos();
				break;
				
			case 3:
				System.out.println("➤ Consultar produto pelo ID");
				procurarProdutoPorID();
				break;
				
			case 4:
				System.out.println("➤ Atualizar produto");
				atualizarProduto();
				break;
				
			case 5:
				System.out.println("➤ Deletar produto");
				deletarProduto();
				break;
				
			default:
				System.out.println("Opção inválida!");
				break;
			}
			do { System.out.println("\n➤ Pressione (S) para continuar ou (0) para sair: "); 
			continua = leia.next().toUpperCase().charAt(0); }
			while(!(continua == 'S') && !(continua == '0')); 
			if ((continua == '0')) { 
				encerrar(); 
				}
		}		
	}
	
	//MÉTODOS
	//MÉTODO SOBRE
	public static void sobre() {
		System.out.println("┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
		System.out.println(" Produzido por: Manuella V. Oliveira");
		System.out.println(" Informações de contato:");
		System.out.println(" manuellavi0@gmail.com");
		System.out.println(" https://github.com/manuellavso");
		System.out.println("┖━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛");
	}
	
	//MÉTODO TESTE
	public static void produtoTeste() {
		produtoController.cadastrarProduto(new Roupa("Calça cargo", produtoController.gerariD(0), 1, "Adidas", 180.00f, 100, 'P', "Preta"));
		produtoController.cadastrarProduto(new Calcado("Sandália de salto", produtoController.gerariD(0), 2, "SantaLolla", 90.00f, 150, 36));

	}
	
	//0. MÉTODO ENCERRAR
	public static void encerrar() {
		System.out.println("➤ Obrigado pela preferência!");
		System.out.println("- Até mais!");
		sobre();
		System.exit(0);
	}
	
	//1. MÉTODO CADASTRAR
	public static void cadastrarProduto() {
		System.out.print("Digite o nome do produto: ");
		String nome = leia.nextLine();

		System.out.println("Digite o tipo do produto: ");
		System.out.print("1 - Roupa | 2 - Calçado: ");
		int tipo = leia.nextInt();
		
		System.out.print("Digite a marca do produto: ");
		String marca = leia.next();

		System.out.print("Digite o preço do produto: R$");
		float preco = leia.nextFloat();
		
		System.out.print("Digite a quantidade em estoque: ");
		int estoque = leia.nextInt();
		
		switch(tipo) {
		case 1 -> { //ROUPA
		char tamanho = ' ';

		while (true) {
			try {
				System.out.print("Digite o tamanho da roupa: ");
				tamanho = Character.toUpperCase(leia.next().charAt(0));
				leia.nextLine();
				//PARA ACEITAR APENAS P, M OU G
			    if (tamanho != 'P' && tamanho != 'M' && tamanho != 'G') {
			      throw new TamanhoInvalidoException();
			    }
			    break;

			} catch (TamanhoInvalidoException e) {
			        System.out.println(e.getMessage());
			    }
			}

			System.out.print("Digite a cor da roupa: ");
			String cor = leia.next();

			produtoController.cadastrarProduto(new Roupa(nome, produtoController.gerariD(0), tipo, marca, preco, estoque, tamanho, cor));
		}
		case 2 -> { //CALÇADO
		int numeracao = 0;
		
		while (true) {
			try {
				System.out.print("Digite a numeração do calçado: ");
				numeracao = leia.nextInt();
				leia.nextLine();
				//PARA NÃO ACEITAR NUMEROS MENORES QUE 30 E MAIORES QUE 44
				if (numeracao < 30 || numeracao > 44) {
				  throw new TamanhoInvalidoException();
			}
				break;
			}catch (TamanhoInvalidoException e) {
		        System.out.println(e.getMessage());
			}
		}
			produtoController.cadastrarProduto(new Calcado(nome, produtoController.gerariD(0), tipo, marca, preco, estoque, numeracao));
		}	
		default -> System.out.println("Tipo de produto inválido.");
		}
	}
	
	
	//2. MÉTODO LISTAR TODOS
	public static void listarProdutos() {
		produtoController.listarTodos();
	}
	
	
	//3. MÉTODO CONSULTAR POR ID
	public static void procurarProdutoPorID() {
		System.out.print("Digite o ID do produto: ");
		int id = leia.nextInt();
		leia.nextLine();
		
		produtoController.consultarID(id);
	}
	
	
	//4. MÉTODO ATUALIZAR
	public static void atualizarProduto() {
		
		System.out.print("Digite o ID do produto: ");
		int id = leia.nextInt();
		leia.nextLine();

		Optional<Produto> produto = produtoController.buscarNaCollection(id);
		if(produto.isPresent()) {
			//DADOS DO PRODUTO
			String nome = produto.get().getNome();
			String marca = produto.get().getMarca();
			float preco = produto.get().getPreco();
			int estoque = produto.get().getEstoque();
			int tipo = produto.get().getTipo();

			//ATUALIZAR NOME
			System.out.printf("Nome do produto atual: %s"
					+ "%nDigite o novo nome do produto (Pressione ENTER para manter o nome atual)", nome);
			String entrada = leia.nextLine();
			
			nome = entrada.isEmpty() ? nome : entrada;
			
			//ATUALIZAR MARCA
			System.out.printf("Marca do produto atual: %s"
					+ "%nDigite a nova marca do produto (Pressione ENTER para manter a marca atual)", marca);
			entrada = leia.nextLine();
			
			marca = entrada.isEmpty() ? marca : entrada;
			
			//ATUALIZAR PRECO
			System.out.printf("Preço atual: %.2f"
					+ "%nDigite o novo preço do produto (Pressione ENTER para manter o preço atual)", preco);
			entrada = leia.nextLine();
			
			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",","."));
		
			//ATUALIZAR ESTOQUE
			System.out.printf("Quantida atual no estoque: %d"
					+ "%nDigite a nova quantidade (Pressione ENTER para manter a quantidade atual)", estoque);
			entrada = leia.nextLine();
			
			estoque = entrada.isEmpty() ? estoque : Integer.parseInt(entrada);
		
			
			//ATUALIZAR TIPO
			switch(tipo) {
			case 1 -> {//ATUALIZAR ROUPA
				Roupa roupa = (Roupa) produto.get();
				char tamanho = roupa.getTamanho();
				String cor = roupa.getCor();
				
				//MUDAR TAMANHO
				System.out.printf("Tamanho atual: %c"
						+ "%nDigite o novo tamanho da roupa (Pressione ENTER para manter o tamanho atual)", tamanho);
				String entradaTamanho = leia.nextLine();
				
				//VALIDAR TAMANHO
				if(!entradaTamanho.isEmpty()) {
					char novoTamanho = Character.toUpperCase(entradaTamanho.charAt(0));
					try{
						if(novoTamanho != 'P' && novoTamanho != 'M' && novoTamanho != 'G') {
							throw new TamanhoInvalidoException();
					}
					tamanho = novoTamanho;
				}catch (TamanhoInvalidoException e) {
					System.out.println(e.getMessage());
		            return;
				}
			}	
				tamanho = entrada.isEmpty() ? tamanho : entrada.charAt(0);

				//MUDAR COR
				System.out.printf("Cor atual: %s"
						+ "%nDigite a nova cor da roupa (Pressione ENTER para manter a cor atual)", cor);
				entrada = leia.nextLine();
				
				cor = entrada.isEmpty() ? cor : entrada;

				produtoController.atualizarProduto(new Roupa(nome, id, tipo, marca, preco, estoque, tamanho, cor));
			}
			
			case 2 -> {//ATUALIZAR CALÇADO
				Calcado calcado = (Calcado) produto.get();
				int numeracao = calcado.getNumeracao();
				
				System.out.printf("Numeração atual do calçado: %d"
						+ "%nDigite a nova numeração (Pressione ENTER para manter a numeração atual)", numeracao);
				String entradaNumeracao = leia.nextLine();
				
				if(!entradaNumeracao.isEmpty()) {
					try{
					int novaNumeracao = Integer.parseInt(entradaNumeracao);
						if(novaNumeracao < 30 || novaNumeracao > 44) {
							throw new TamanhoInvalidoException();
					}
					numeracao = novaNumeracao;
				}catch (TamanhoInvalidoException e) {
					System.out.println(e.getMessage());
		            return;
				}
			}	
				
				numeracao = entrada.isEmpty() ? numeracao : Integer.parseInt(entrada);
				
				produtoController.atualizarProduto(new Calcado(nome, id, tipo, marca, preco, estoque, numeracao));
			}
			
			default -> System.out.println("Tipo de produto inválido.");
			}
		} else {
			System.out.printf("\nO produto não foi encontrado! ");
		}
	}
	
	
	//5. MÉTODO DELETAR
	public static void deletarProduto() {
		
		System.out.print("Digite o ID do produto: ");
		int id = leia.nextInt();
		leia.nextLine();
		
		Optional<Produto> produto = produtoController.buscarNaCollection(id);
		if(produto.isPresent()) {
			System.out.printf("\nTem certeza que você deseja excluir o produto com ID %d (S/N)?", id);
			String confirmacao = leia.nextLine();

			if (confirmacao.equalsIgnoreCase("S"))
				produtoController.deletarProduto(id);
			else
				System.out.println("\nOperação cancelada!");
		}
		else {
			System.out.println("O produto com ID " +id+ " não foi encontrado.");
		}
	}
	
	
}
