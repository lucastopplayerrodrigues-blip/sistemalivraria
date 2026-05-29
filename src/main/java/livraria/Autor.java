package livraria;

public class Autor {

    private String nome;

    public Autor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void mostrarAutor() {
        System.out.println("Autor: " + nome);
    }
}
