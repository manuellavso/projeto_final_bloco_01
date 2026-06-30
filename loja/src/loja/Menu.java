package loja;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
	//IMPORTAÇÕES
	private static final Scanner leia = new Scanner(System.in);


	public static void main(String[] args) {

		char continua = 'S';
		int opcao;

		while(continua == 'S') {
			System.out.println("┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓ ");
			System.out.println("│	➤ Boutique Vittoria   	 ");
			System.out.println("┝━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┨ ");
			System.out.println("│1 - Cadastrar produto");
			System.out.println("│2 - Listar todos os produtos");
			System.out.println("│3 - Consultar produto pelo ID");
			System.out.println("│4 - Atualizar produto");
			System.out.println("│5 - Deletar produto");
			System.out.println("│0 - Sair");	
			System.out.println("┖━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛ ");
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
				break;
				
			case 2:
				System.out.println("➤ Listar todos os produtos");
				break;
				
			case 3:
				System.out.println("➤ Consultar produto pelo ID");
				break;
				
			case 4:
				System.out.println("➤ Atualizar produto");
				break;
				
			case 5:
				System.out.println("➤ Deletar produto");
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
	
	//MÉTODO ENCERRAR
	public static void encerrar() {
		System.out.println("➤ Obrigado pela preferência!");
		System.out.println("- Até mais!");
		sobre();
		System.exit(0);
	}
	
	
	
}
