package livraria;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/livraria_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "123456789";

    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            criarTabelaSeNecessario(conn);
            return conn;
        } catch (Exception e) {
            System.out.println("Erro na conexão: " + e.getMessage());
            return null;
        }
    }

    private static void criarTabelaSeNecessario(Connection conn) {
        String sql = "CREATE TABLE IF NOT EXISTS livraria ("
                + "idLivraria BIGINT AUTO_INCREMENT PRIMARY KEY, "
                + "usuario VARCHAR(255), "
                + "email VARCHAR(255), "
                + "autor VARCHAR(255), "
                + "categoria VARCHAR(255), "
                + "preco DOUBLE, "
                + "livros VARCHAR(255))";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
