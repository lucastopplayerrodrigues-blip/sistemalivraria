package livraria;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ListarLivros {

    public void listar() {
        String sql = "SELECT * FROM livraria";

        Connection conn = Conexao.conectar();
        if (conn == null) {
            System.out.println("Não foi possível conectar ao banco de dados.");
            return;
        }

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("idLivraria"));
                System.out.println("Usuario: " + rs.getString("usuario"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Autor: " + rs.getString("autor"));
                System.out.println("Categoria: " + rs.getString("categoria"));
                System.out.println("Preco: " + rs.getDouble("preco"));
                System.out.println("Livro: " + rs.getString("livros"));
                System.out.println("----------------------");
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
