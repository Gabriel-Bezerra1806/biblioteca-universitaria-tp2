package biblioteca;

public class Funcionario extends Membro {
    public Funcionario(String nome, String matricula) {
        super(nome, matricula);
    }

    @Override
    public String getTipo() { return "Funcionário"; }
}
