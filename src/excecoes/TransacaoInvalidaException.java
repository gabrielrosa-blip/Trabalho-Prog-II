package excecoes;

public class TransacaoInvalidaException extends IllegalArgumentException {
    public TransacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}