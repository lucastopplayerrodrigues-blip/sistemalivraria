package livraria;

public class Main {

    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();
        dao.cadastrarLivro("Denilson", "denilson@example.com", "Denilson", "Programação", "Java Básico", 59.90);
        dao.cadastrarLivro("Fernando", "fernando@example.com", "Fernando", "Programação", "POO na Prática", 79.90);
        dao.cadastrarLivro("Osvaldo", "osvaldo@example.com", "Osvaldo", "Programação", "Python", 79.90);

        ListarLivros lista = new ListarLivros();
        lista.listar();
    }
}
