import java.util.ArrayList;
import java.util.List;

public class LivroRepository {
    // Lista em memória para simular o banco de dados
    private static List<Livro> bancoDeLivros = new ArrayList<>();

    public Livro salvar(Livro livro) {
        bancoDeLivros.add(livro);
        System.out.println("[Henrique - Repo] Livro '" + livro.getNome() + "' guardado na lista.");
        return livro;
    }

    public Livro buscarPorId(int id) {
        for (Livro l : bancoDeLivros) {
            if (l.getId() == id) return l;
        }
        return null;
    }

    public List<Livro> buscarPorNome(String nome) {
        List<Livro> resultados = new ArrayList<>();
        for (Livro l : bancoDeLivros) {
            if (l.getNome().equalsIgnoreCase(nome)) {
                resultados.add(l);
            }
        }
        return resultados;
    }

    public List<Livro> listarTodos() {
        return bancoDeLivros;
    }

    public void atualizar(Livro livro) {
        Livro existente = buscarPorId(livro.getId());
        if (existente != null) {
            int index = bancoDeLivros.indexOf(existente);
            bancoDeLivros.set(index, livro);
        }
    }

    public void deletar(int id) {
        bancoDeLivros.removeIf(l -> l.getId() == id);
    }
}