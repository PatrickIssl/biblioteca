package fag.objetos;

public class Livro {

	private String autor;
	private int paginas;
	private String titulo;

	public Livro() {
	}

	public Livro(String autor, int paginas, String titulo) {
		setAutor(autor);
		setPaginas(paginas);
		setTitulo(titulo);
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		if (autor != null && !autor.isBlank()) {
			this.autor = autor;
		}
	}

	public int getPaginas() {
		return paginas;
	}

	public void setPaginas(int paginas) {
		if (paginas > 0) {
			this.paginas = paginas;
		}
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if (titulo != null && !titulo.isBlank()) {
			this.titulo = titulo;
		}
	}
	
	public void mostrarResumo() {
		System.out.printf("Titulo: %s. Páginas: %d. Autor: %s ", titulo, paginas, autor);
	}

}
