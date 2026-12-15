package biblioteca;

// Exceção usada quando uma operação não respeita uma regra da biblioteca.
public class RegraNegocioException extends Exception {
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
