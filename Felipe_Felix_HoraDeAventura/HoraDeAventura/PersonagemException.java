/** Req. 3: excecao propria do sistema (herda de Exception). */
public class PersonagemException extends Exception {
    public PersonagemException(String mensagem) {
        super(mensagem);
    }

    public PersonagemException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
