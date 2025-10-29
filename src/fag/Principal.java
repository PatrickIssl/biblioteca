package fag;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import fag.objetos.Livro;

public class Principal {

	static List<Livro> biblioteca = new ArrayList<>();
	static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		popularLista();
		mostrarMenu();
	}

	public static void popularLista() {
		Livro livro = new Livro("Markus Zusak", 267, "A menina que roubava livros");
		Livro livroDois = new Livro("Jeff Kiney", 224, "diario de um banana: Dias de cão");
		Livro livroTres = new Livro("Stephen King", 250, "A incendiaria");
		biblioteca.add(livro);
		biblioteca.add(livroDois);
		biblioteca.add(livroTres);
	}

	public static void mostrarMenu() {
		int escolhaUsuario = 0;
		do {
			System.out.println("\n-------------------Menu Da Biblioteca-------------------");
			System.out.println("1 - Mostrar Livros");
			System.out.println("2 - Cadastrar Livro");
			System.out.println("3 - Alterar Livro");
			System.out.println("4 - Remover Livro");
			System.out.println("0 - Sair do sistema");
			System.out.println("\nSelecione a Opção desejada:");
			escolhaUsuario = scan.nextInt();
			scan.nextLine();
			validarEscolha(escolhaUsuario);
		} while (escolhaUsuario != 0);
	}

	public static void validarEscolha(int escolhaUsuario) {
		switch (escolhaUsuario) {
		case 4:
			removerLivro();
			break;
		case 3:
			editarLivro();
			break;
		case 2:
			cadastrarLivro();
			break;
		case 1:
			mostrarLivros();
			break;
		case 0:
			System.out.println("Sistema encerrado!\nObrigado Por utilizar o sistema!");
			break;

		default:
			System.out.println("Informe uma opção válida!");
			break;
		}
	}

	private static void removerLivro() {
		mostrarLivros();
		System.out.println("0 - Cancelar");
		int escolhaUsuario = scan.nextInt() - 1;
		scan.nextLine();
		if(escolhaUsuario == -1) {
			return;
		}
		if (escolhaUsuario >= 0 && escolhaUsuario < biblioteca.size()) {
			biblioteca.remove(escolhaUsuario);
			System.out.println("Livro removido com sucesso!");
		} else {
			System.out.println("Informe um livro válido");
			removerLivro();
		}
	}
	
	private static Livro criarLivro() {
		Livro livro = new Livro();
		System.out.println("Informe o titulo: ");
		livro.setTitulo(scan.nextLine());
		System.out.println("Informe a quantidade de páginas: ");
		livro.setPaginas(scan.nextInt());
		scan.nextLine();
		System.out.println("Informe o Autor do livro:");
		livro.setAutor(scan.nextLine());
		return livro;
	}

	private static void editarLivro() {
		mostrarLivros();
		System.out.println("Escolha a posição do livro que deseja editar: ");
		int escolhaUsuario = scan.nextInt() - 1;
		scan.nextLine();
		if (escolhaUsuario >= 0 && escolhaUsuario < biblioteca.size()) {
			Livro livro = biblioteca.get(escolhaUsuario);
			
			System.out.println("Selecione a propriedade a ser editada");
			System.out.println("1 - Titulo");
			System.out.println("2 - Páginas");
			System.out.println("3 - Autor");
			int escolha = scan.nextInt();
			scan.nextLine();
			switch (escolha) {
			case 1:
				System.out.println("Informe o novo titulo:");
				livro.setTitulo(scan.nextLine());
				break;
			case 2:
				System.out.println("Informe a quantidade de páginas:");
				livro.setPaginas(scan.nextInt());
				scan.nextLine();
				break;
			case 3:
				System.out.println("Informe o novo Autor:");
				livro.setAutor(scan.nextLine());
				break;
			default:
				System.out.println("Opção inválida!");
				break;
			}
			
			biblioteca.set(escolhaUsuario, livro);
			
			System.out.println("Livro alterado com sucesso!");
		} else {
			System.out.println("Informe um livro válido");
			editarLivro();
		}
	}

	public static void mostrarLivros() {
		for (int i = 0; i < biblioteca.size(); i++) {
			System.out.printf("\n%d - ", i + 1);
			biblioteca.get(i).mostrarResumo();
		}
		System.out.println("\n");
	}

	public static void cadastrarLivro() {
		biblioteca.add(criarLivro());
		System.out.println("Livro cadastrado com sucesso!");
	}

}
