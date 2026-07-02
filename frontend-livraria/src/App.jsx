import { useEffect, useState } from "react";

const API_BASE_URL = "http://localhost:8080";

function App() {
  const [livros, setLivros] = useState([]);
  const [erro, setErro] = useState(null);
  const [titulo, setTitulo] = useState("");
  const [autor, setAutor] = useState("");
  const [preco, setPreco] = useState("");
  const [editarId, setEditarId] = useState(null);

  useEffect(() => {
    carregarLivros();
  }, []);

  function carregarLivros() {
    fetch(`${API_BASE_URL}/livros`)
      .then((res) => {
        if (!res.ok) {
          throw new Error(`Erro HTTP ${res.status}`);
        }
        return res.json();
      })
      .then((dados) => {
        setLivros(dados);
        setErro(null);
      })
      .catch((erro) => {
        console.error("Erro ao carregar livros:", erro);
        setErro(erro.message);
      });
  }

  function limparFormulario() {
    setTitulo("");
    setAutor("");
    setPreco("");
    setEditarId(null);
  }

  function enviarFormulario(event) {
    event.preventDefault();

    const livro = {
      titulo,
      autor,
      preco: parseFloat(preco),
    };

    const metodo = editarId ? "PUT" : "POST";
    const url = editarId ? `${API_BASE_URL}/livros/${editarId}` : `${API_BASE_URL}/livros`;

    fetch(url, {
      method: metodo,
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(livro),
    })
      .then((res) => {
        if (!res.ok) {
          throw new Error(`Erro HTTP ${res.status}`);
        }
        return res.json();
      })
      .then(() => {
        limparFormulario();
        carregarLivros();
      })
      .catch((erro) => {
        console.error("Erro ao salvar livro:", erro);
        setErro(erro.message);
      });
  }

  function editarLivro(livro) {
    setEditarId(livro.id);
    setTitulo(livro.titulo || "");
    setAutor(livro.autor || "");
    setPreco(livro.preco != null ? livro.preco.toString() : "");
  }

  function excluirLivro(id) {
    fetch(`${API_BASE_URL}/livros/${id}`, {
      method: "DELETE",
    })
      .then((res) => {
        if (!res.ok) {
          throw new Error(`Erro HTTP ${res.status}`);
        }
        carregarLivros();
      })
      .catch((erro) => {
        console.error("Erro ao excluir livro:", erro);
        setErro(erro.message);
      });
  }

  return (
    <div>
      <h1>Sistema Livraria</h1>

      <section>
        <h2>Cadastro de livro</h2>
        <form onSubmit={enviarFormulario}>
          <div>
            <label>Título:</label>
            <input
              type="text"
              value={titulo}
              onChange={(event) => setTitulo(event.target.value)}
              required
            />
          </div>
          <div>
            <label>Autor:</label>
            <input
              type="text"
              value={autor}
              onChange={(event) => setAutor(event.target.value)}
              required
            />
          </div>
          <div>
            <label>Preço:</label>
            <input
              type="number"
              step="0.01"
              value={preco}
              onChange={(event) => setPreco(event.target.value)}
              required
            />
          </div>
          <button type="submit">{editarId ? "Atualizar" : "Adicionar"}</button>
          {editarId && <button type="button" onClick={limparFormulario}>Cancelar</button>}
        </form>
      </section>

      <section>
        <h2>Livros</h2>

        {erro && <p style={{ color: "red" }}>Erro: {erro}</p>}

        {livros.length === 0 ? (
          <p>Nenhum livro cadastrado</p>
        ) : (
          <ul>
            {livros.map((livro) => (
              <li key={livro.id}>
                {livro.titulo} - {livro.autor} - R$ {livro.preco}
                <button type="button" onClick={() => editarLivro(livro)}>Editar</button>
                <button type="button" onClick={() => excluirLivro(livro.id)}>Excluir</button>
              </li>
            ))}
          </ul>
        )}
      </section>
    </div>
  );
}

export default App;
