package livraria;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByTituloContainingIgnoreCase(String titulo);
    List<Livro> findByAutor(Autor autor);
    List<Livro> findByUsuario(Usuario usuario);
    List<Livro> findByCategoriaContainingIgnoreCase(String categoria);
}
