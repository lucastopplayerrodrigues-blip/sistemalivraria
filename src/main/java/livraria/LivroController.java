package livraria;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/livros")
@CrossOrigin(origins = "*", maxAge = 3600)
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public ResponseEntity<List<Livro>> listarTodos() {
        try {
            List<Livro> livros = livroRepository.findAll();
            return ResponseEntity.ok(livros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livro> obterPorId(@PathVariable Long id) {
        try {
            Optional<Livro> livro = livroRepository.findById(id);
            return livro.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Livro> criar(@RequestBody Livro livro) {
        try {
            if (livro.getAutor() != null && livro.getAutor().getId() != null) {
                Optional<Autor> autorOpt = autorRepository.findById(livro.getAutor().getId());
                if (autorOpt.isEmpty()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
                }
                livro.setAutor(autorOpt.get());
            }

            if (livro.getUsuario() != null && livro.getUsuario().getId() != null) {
                Optional<Usuario> usuarioOpt = usuarioRepository.findById(livro.getUsuario().getId());
                if (usuarioOpt.isEmpty()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
                }
                livro.setUsuario(usuarioOpt.get());
            }

            Livro novoLivro = livroRepository.save(livro);
            return ResponseEntity.status(HttpStatus.CREATED).body(novoLivro);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable Long id, @RequestBody Livro livroAtualizado) {
        try {
            Optional<Livro> livroExistente = livroRepository.findById(id);
            if (livroExistente.isPresent()) {
                Livro livro = livroExistente.get();
                livro.setTitulo(livroAtualizado.getTitulo());
                livro.setCategoria(livroAtualizado.getCategoria());
                livro.setPreco(livroAtualizado.getPreco());

                if (livroAtualizado.getAutor() != null && livroAtualizado.getAutor().getId() != null) {
                    Optional<Autor> autorOpt = autorRepository.findById(livroAtualizado.getAutor().getId());
                    autorOpt.ifPresent(livro::setAutor);
                }

                if (livroAtualizado.getUsuario() != null && livroAtualizado.getUsuario().getId() != null) {
                    Optional<Usuario> usuarioOpt = usuarioRepository.findById(livroAtualizado.getUsuario().getId());
                    usuarioOpt.ifPresent(livro::setUsuario);
                }

                return ResponseEntity.ok(livroRepository.save(livro));
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            if (livroRepository.existsById(id)) {
                livroRepository.deleteById(id);
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/buscar/titulo")
    public ResponseEntity<List<Livro>> buscarPorTitulo(@RequestParam String titulo) {
        try {
            List<Livro> livros = livroRepository.findByTituloContainingIgnoreCase(titulo);
            return ResponseEntity.ok(livros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/buscar/categoria")
    public ResponseEntity<List<Livro>> buscarPorCategoria(@RequestParam String categoria) {
        try {
            List<Livro> livros = livroRepository.findByCategoriaContainingIgnoreCase(categoria);
            return ResponseEntity.ok(livros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/autor/{autorId}")
    public ResponseEntity<List<Livro>> buscarPorAutor(@PathVariable Long autorId) {
        try {
            Optional<Autor> autorOpt = autorRepository.findById(autorId);
            if (autorOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            List<Livro> livros = livroRepository.findByAutor(autorOpt.get());
            return ResponseEntity.ok(livros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Livro>> buscarPorUsuario(@PathVariable Long usuarioId) {
        try {
            Optional<Usuario> usuarioOpt = usuarioRepository.findById(usuarioId);
            if (usuarioOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            List<Livro> livros = livroRepository.findByUsuario(usuarioOpt.get());
            return ResponseEntity.ok(livros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
