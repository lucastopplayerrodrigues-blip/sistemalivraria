package livraria;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByNome(String nome);
    List<Usuario> findByNomeContainingIgnoreCase(String nome);
    Optional<Usuario> findByEmailEndereco(String email);
}
