package livraria;

public class Livro {

    private String titulo;
    private Autor autor;
    private String categoria;
    private Preco preco;
    private Usuario usuario;

    public Livro(String titulo, Autor autor, String categoria,
                 Preco preco, Usuario usuario) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.preco = preco;
        this.usuario = usuario;
    }

    public void mostrarLivro() {
        System.out.println("Título: " + titulo);
        autor.mostrarAutor();
        System.out.println("Categoria: " + categoria);
        System.out.println("Preço: R$ " + preco.getValor());
        usuario.mostrarUsuario();
        System.out.println("----------------------");
    }
}
