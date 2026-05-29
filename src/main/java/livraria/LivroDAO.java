package livraria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LivroDAO {

    public void cadastrarLivro(String usuario, String email, String autor, String categoria, String livros, double preco) {
        String sql = "INSERT INTO livraria (usuario, email, autor, categoria, preco, livros) VALUES (?, ?, ?, ?, ?, ?)";

        Connection conn = Conexao.conectar();
        if (conn == null) {
            System.out.println("Não foi possível conectar ao banco de dados.");
            return;
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario);
            stmt.setString(2, email);
            stmt.setString(3, autor);
            stmt.setString(4, categoria);
            stmt.setDouble(5, preco);
            stmt.setString(6, livros);
            stmt.executeUpdate();

            System.out.println("Livro cadastrado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar livro: " + e.getMessage());
        }
    }
}
