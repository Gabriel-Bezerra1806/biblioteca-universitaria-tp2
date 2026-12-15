package biblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Exemplar exemplar;
    private Membro membro;
    private LocalDate dataRetirada;
    private LocalDate prazoDevolucao;
    private LocalDate dataDevolucao;

    public Emprestimo(Exemplar exemplar, Membro membro, LocalDate dataRetirada) {
        this.exemplar = exemplar;
        this.membro = membro;
        this.dataRetirada = dataRetirada;
        this.prazoDevolucao = dataRetirada.plusDays(14);
        this.dataDevolucao = null;
    }

    public Exemplar getExemplar() { return exemplar; }
    public Membro getMembro() { return membro; }
    public LocalDate getPrazoDevolucao() { return prazoDevolucao; }
    public boolean isAtivo() { return dataDevolucao == null; }

    public long registrarDevolucao(LocalDate data) {
        if (!isAtivo()) throw new IllegalArgumentException("Este empréstimo já foi devolvido.");
        if (data.isBefore(dataRetirada)) throw new IllegalArgumentException("A devolução não pode ser anterior à retirada.");
        dataDevolucao = data;
        exemplar.devolver();
        long atraso = ChronoUnit.DAYS.between(prazoDevolucao, data);
        if (atraso < 0) atraso = 0;
        return atraso;
    }
}
