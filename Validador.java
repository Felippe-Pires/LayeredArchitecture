public class Validador {
    
    public static boolean validarLivro(Livro livro) {
        if (livro == null) {
            System.out.println("[Henrique - Validação] Erro: Livro nulo!");
            return false;
        }
        
        if (livro.getNome() == null || livro.getNome().trim().isEmpty()) {
            System.out.println("[Henrique - Validação] Erro: Nome do livro é obrigatório!");
            return false;
        }

        if (livro.getQuantidade() < 0) {
            System.out.println("[Henrique - Validação] Erro: Estoque não pode ser negativo!");
            return false;
        }

        return true;
    }
}