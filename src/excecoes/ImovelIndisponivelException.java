package excecoes;

public class ImovelIndisponivelException extends IllegalArgumentException {
    public ImovelIndisponivelException(String mensagem) {
        super(mensagem);
    }
}