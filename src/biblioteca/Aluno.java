package biblioteca;

public class Aluno extends Membro {
    public Aluno(String nome, String matricula) {
        super(nome, matricula);
    }

    @Override
    public String getTipo() { return "Aluno"; }
}
