package biblioteca;

public class Exemplar {
    private String codigoPatrimonio;
    private EstadoConservacao estadoConservacao;
    private Livro livro;
    private boolean disponivel;

    public Exemplar(String codigoPatrimonio, EstadoConservacao estadoConservacao, Livro livro) {
        if (codigoPatrimonio == null || codigoPatrimonio.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o código de patrimônio.");
        }
        this.codigoPatrimonio = codigoPatrimonio;
        this.estadoConservacao = estadoConservacao;
        this.livro = livro;
        this.disponivel = true;
    }

    public String getCodigoPatrimonio() { return codigoPatrimonio; }
    public EstadoConservacao getEstadoConservacao() { return estadoConservacao; }
    public Livro getLivro() { return livro; }
    public boolean isDisponivel() { return disponivel; }
    public void emprestar() { disponivel = false; }
    public void devolver() { disponivel = true; }

    @Override
    public String toString() {
        String situacao = disponivel ? "Disponível" : "Emprestado";
        return codigoPatrimonio + " | " + estadoConservacao + " | " + situacao;
    }
}
