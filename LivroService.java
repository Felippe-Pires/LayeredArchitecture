import java.util.List;

public class LivroService {
    private LivroRepository livroRepository;

    public LivroService() {
        this.livroRepository = new LivroRepository();
    }

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro cadastrar(Livro livro) {
        //(Henrique): Validação antes de tudo
        if (!Validador.validarLivro(livro)) {
            return null;
        }

        //(Henrique): Salva no repositório e loga a mensagem
        Livro livroSalvo = livroRepository.salvar(livro);
        System.out.println(">>> [Henrique] Cadastro realizado com sucesso no sistema!");
        
        return livroSalvo;
    }

    public Livro buscarPorId(int id) {
        return null;
    }

    public List<Livro> buscarPorNome(String nome) {
        return null;
    }

    public List<Livro> listarTodos() {
        return null;
    }

    public void alterar(Livro livro) {
    }

    public void remover(int id) {
    }
}
