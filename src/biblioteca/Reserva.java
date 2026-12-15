package biblioteca;

import java.time.LocalDate;

public class Reserva {
    private Livro livro;
    private Membro membro;
    private LocalDate dataReserva;

    public Reserva(Livro livro, Membro membro, LocalDate dataReserva) {
        this.livro = livro;
        this.membro = membro;
        this.dataReserva = dataReserva;
    }

    @Override
    public String toString() {
        return livro.getTitulo() + " | " + membro.getNome() + " | " + dataReserva;
    }
}
