package biblioteca;

// Classe geral dos tipos de pessoas que usam a biblioteca.
public abstract class Membro {
    private String nome;
    private String matricula;

    public Membro(String nome, String matricula) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome.");
        }
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a matrícula.");
        }
        this.nome = nome;
        this.matricula = matricula;
    }

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public abstract String getTipo();

    @Override
    public String toString() {
        return getTipo() + " - " + nome + " (" + matricula + ")";
    }
}
