package livraria;

public class Email {

    private String endereco;

    public Email(String endereco) {
        this.endereco = endereco;
    }

    public String getEndereco() {
        return endereco;
    }

    public void mostrarEmail() {
        System.out.println("Email: " + endereco);
    }
}
