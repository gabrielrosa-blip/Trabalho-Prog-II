package excecoes;

public class CpfDuplicadoException extends IllegalArgumentException {
    public CpfDuplicadoException(String mensagem) {
        super(mensagem);
    }
}