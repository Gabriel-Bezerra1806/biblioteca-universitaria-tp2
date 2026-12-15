package biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Membro> membros = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private ArrayList<Multa> multas = new ArrayList<>();
    private double valorMultaPorDia;
    private boolean multaConfigurada = false;

    public void cadastrarLivro(Livro livro) throws RegraNegocioException {
        if (buscarLivro(livro.getIsbn()) != null) throw new RegraNegocioException("ISBN já cadastrado.");
        livros.add(livro);
    }

    public void cadastrarExemplar(String isbn, String patrimonio, EstadoConservacao estado) throws RegraNegocioException {
        Livro livro = buscarLivro(isbn);
        if (livro == null) throw new RegraNegocioException("Livro não encontrado.");
        if (buscarExemplar(patrimonio) != null) throw new RegraNegocioException("Patrimônio já cadastrado.");
        Exemplar exemplar = new Exemplar(patrimonio, estado, livro);
        livro.adicionarExemplar(exemplar);
    }

    public void cadastrarMembro(Membro membro) throws RegraNegocioException {
        if (buscarMembro(membro.getMatricula()) != null) throw new RegraNegocioException("Matrícula já cadastrada.");
        membros.add(membro);
    }

    public Livro buscarLivro(String isbn) {
        for (Livro livro : livros) {
            if (livro.getIsbn().equalsIgnoreCase(isbn)) return livro;
        }
        return null;
    }

    public Membro buscarMembro(String matricula) {
        for (Membro membro : membros) {
            if (membro.getMatricula().equalsIgnoreCase(matricula)) return membro;
        }
        return null;
    }

    public Exemplar buscarExemplar(String patrimonio) {
        for (Livro livro : livros) {
            for (Exemplar exemplar : livro.getExemplares()) {
                if (exemplar.getCodigoPatrimonio().equalsIgnoreCase(patrimonio)) return exemplar;
            }
        }
        return null;
    }

    public ArrayList<Livro> consultarAcervo(String termo) {
        ArrayList<Livro> encontrados = new ArrayList<>();
        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(termo.toLowerCase())
                    || livro.getAutor().toLowerCase().contains(termo.toLowerCase())
                    || livro.getIsbn().toLowerCase().contains(termo.toLowerCase())) {
                encontrados.add(livro);
            }
        }
        return encontrados;
    }

    public Emprestimo registrarEmprestimo(String matricula, String patrimonio, LocalDate data) throws RegraNegocioException {
        Membro membro = buscarMembro(matricula);
        Exemplar exemplar = buscarExemplar(patrimonio);
        if (membro == null) throw new RegraNegocioException("Membro não cadastrado.");
        if (exemplar == null) throw new RegraNegocioException("Exemplar não cadastrado.");
        if (!exemplar.isDisponivel()) throw new RegraNegocioException("Exemplar já está emprestado.");

        int ativos = 0;
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.isAtivo() && emprestimo.getMembro().getMatricula().equalsIgnoreCase(matricula)) ativos++;
        }
        if (ativos >= 3) throw new RegraNegocioException("O membro já possui 3 empréstimos ativos.");

        Emprestimo novo = new Emprestimo(exemplar, membro, data);
        exemplar.emprestar();
        emprestimos.add(novo);
        return novo;
    }

    public Multa registrarDevolucao(String patrimonio, LocalDate data) throws RegraNegocioException {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.isAtivo() && emprestimo.getExemplar().getCodigoPatrimonio().equalsIgnoreCase(patrimonio)) {
                long atraso = emprestimo.registrarDevolucao(data);
                if (atraso > 0) {
                    Multa multa = new Multa(atraso);
                    multas.add(multa);
                    return multa;
                }
                return null;
            }
        }
        throw new RegraNegocioException("Não existe empréstimo ativo para esse exemplar.");
    }

    public Reserva reservarLivro(String matricula, String isbn, LocalDate data) throws RegraNegocioException {
        Membro membro = buscarMembro(matricula);
        Livro livro = buscarLivro(isbn);
        if (membro == null) throw new RegraNegocioException("Membro não cadastrado.");
        if (livro == null) throw new RegraNegocioException("Livro não cadastrado.");
        if (livro.getExemplares().isEmpty()) throw new RegraNegocioException("Livro ainda não possui exemplares.");
        if (livro.temExemplarDisponivel()) throw new RegraNegocioException("Só é possível reservar quando todos os exemplares estão emprestados.");
        Reserva reserva = new Reserva(livro, membro, data);
        reservas.add(reserva);
        return reserva;
    }

    public void configurarMulta(double valorPorDia) throws RegraNegocioException {
        if (valorPorDia < 0) throw new RegraNegocioException("O valor da multa não pode ser negativo.");
        this.valorMultaPorDia = valorPorDia;
        this.multaConfigurada = true;
    }

    public boolean isMultaConfigurada() { return multaConfigurada; }
    public double getValorMultaPorDia() { return valorMultaPorDia; }
    public ArrayList<Livro> getLivros() { return livros; }
    public ArrayList<Emprestimo> getEmprestimos() { return emprestimos; }
    public ArrayList<Reserva> getReservas() { return reservas; }
}
