package livraria;

public class Usuario {

    private String nome;
    private Email email;

    public Usuario(String nome, Email email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public Email getEmail() {
        return email;
    }

    public void mostrarUsuario() {
        System.out.println("Usuário: " + nome);
        email.mostrarEmail();
    }
}
