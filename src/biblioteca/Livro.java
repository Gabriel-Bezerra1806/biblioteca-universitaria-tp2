package biblioteca;

import java.util.ArrayList;

public class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private ArrayList<Exemplar> exemplares;

    public Livro(String titulo, String autor, String isbn) {
        if (titulo == null || titulo.trim().isEmpty() || autor == null || autor.trim().isEmpty()
                || isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("Título, autor e ISBN são obrigatórios.");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.exemplares = new ArrayList<>();
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public ArrayList<Exemplar> getExemplares() { return exemplares; }

    public void adicionarExemplar(Exemplar exemplar) {
        exemplares.add(exemplar);
    }

    public boolean temExemplarDisponivel() {
        for (Exemplar exemplar : exemplares) {
            if (exemplar.isDisponivel()) return true;
        }
        return false;
    }

    @Override
    public String toString() {
        int disponiveis = 0;
        for (Exemplar exemplar : exemplares) {
            if (exemplar.isDisponivel()) disponiveis++;
        }
        return titulo + " | " + autor + " | ISBN: " + isbn
                + " | disponíveis: " + disponiveis + "/" + exemplares.size();
    }
}
