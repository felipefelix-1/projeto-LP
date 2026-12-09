import java.util.List;

/** Req. 2: interface com as operacoes principais do sistema. */
public interface RepositorioPersonagens {
    void cadastrar(Personagem p) throws PersonagemException;
    Personagem pesquisar(String nome) throws PersonagemException;
    void remover(String nome) throws PersonagemException;
    List<Personagem> listar();
    void salvar(String caminhoArquivo) throws PersonagemException;
    void carregar(String caminhoArquivo) throws PersonagemException;
}
