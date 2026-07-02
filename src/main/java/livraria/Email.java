package livraria;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Email {

    private String endereco;

    public void mostrarEmail() {
        System.out.println("Email: " + endereco);
    }
}
