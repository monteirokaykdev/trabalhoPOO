package exception;

/** Violação de uma regra do domínio ou dado inválido informado pelo usuário. */
public class RegraNegocioException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
