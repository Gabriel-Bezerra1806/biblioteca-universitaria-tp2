import biblioteca.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner entrada = new Scanner(System.in);
    private static Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        int opcao = -1;
        System.out.println("=== SISTEMA DE BIBLIOTECA ===");

        while (opcao != 0) {
            mostrarMenu();
            try {
                opcao = Integer.parseInt(entrada.nextLine());
                switch (opcao) {
                    case 1: cadastrarLivro(); break;
                    case 2: cadastrarExemplar(); break;
                    case 3: cadastrarMembro(); break;
                    case 4: consultarAcervo(); break;
                    case 5: fazerEmprestimo(); break;
                    case 6: fazerDevolucao(); break;
                    case 7: fazerReserva(); break;
                    case 8: listarEmprestimos(); break;
                    case 9: listarReservas(); break;
                    case 10: configurarMulta(); break;
                    case 0: System.out.println("Sistema encerrado."); break;
                    default: System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite o número de uma opção.");
            } catch (RegraNegocioException | IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Não foi possível realizar a operação. Confira os dados.");
            }
        }
        entrada.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n1-Cadastrar livro  2-Cadastrar exemplar  3-Cadastrar membro");
        System.out.println("4-Consultar acervo  5-Empréstimo  6-Devolução  7-Reserva");
        System.out.println("8-Empréstimos ativos  9-Reservas  10-Configurar multa  0-Sair");
        System.out.print("Escolha: ");
    }

    private static String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return entrada.nextLine();
    }

    private static LocalDate lerData(String pergunta) {
        String data = lerTexto(pergunta + " (AAAA-MM-DD ou Enter para hoje): ");
        if (data.trim().isEmpty()) return LocalDate.now();
        return LocalDate.parse(data);
    }

    private static void cadastrarLivro() throws RegraNegocioException {
        String titulo = lerTexto("Título: ");
        String autor = lerTexto("Autor: ");
        String isbn = lerTexto("ISBN: ");
        biblioteca.cadastrarLivro(new Livro(titulo, autor, isbn));
        System.out.println("Livro cadastrado.");
    }

    private static void cadastrarExemplar() throws RegraNegocioException {
        String isbn = lerTexto("ISBN do livro: ");
        String patrimonio = lerTexto("Código de patrimônio: ");
        System.out.println("Estado: 1-Novo  2-Bom  3-Regular  4-Danificado");
        int estado = Integer.parseInt(lerTexto("Escolha: "));
        EstadoConservacao conservacao;
        if (estado == 1) conservacao = EstadoConservacao.NOVO;
        else if (estado == 2) conservacao = EstadoConservacao.BOM;
        else if (estado == 3) conservacao = EstadoConservacao.REGULAR;
        else if (estado == 4) conservacao = EstadoConservacao.DANIFICADO;
        else throw new IllegalArgumentException("Estado inválido.");
        biblioteca.cadastrarExemplar(isbn, patrimonio, conservacao);
        System.out.println("Exemplar cadastrado.");
    }

    private static void cadastrarMembro() throws RegraNegocioException {
        String nome = lerTexto("Nome: ");
        String matricula = lerTexto("Matrícula: ");
        System.out.println("Tipo: 1-Aluno  2-Professor  3-Funcionário");
        int tipo = Integer.parseInt(lerTexto("Escolha: "));
        Membro membro;
        if (tipo == 1) membro = new Aluno(nome, matricula);
        else if (tipo == 2) membro = new Professor(nome, matricula);
        else if (tipo == 3) membro = new Funcionario(nome, matricula);
        else throw new IllegalArgumentException("Tipo inválido.");
        biblioteca.cadastrarMembro(membro);
        System.out.println("Membro cadastrado: " + membro);
    }

    private static void consultarAcervo() {
        String termo = lerTexto("Pesquisar título, autor ou ISBN: ");
        ArrayList<Livro> encontrados = biblioteca.consultarAcervo(termo);
        if (encontrados.size() == 0) System.out.println("Nenhum livro encontrado.");
        for (Livro livro : encontrados) {
            System.out.println(livro);
            for (Exemplar exemplar : livro.getExemplares()) System.out.println("  " + exemplar);
        }
    }

    private static void fazerEmprestimo() throws RegraNegocioException {
        String matricula = lerTexto("Matrícula: ");
        String patrimonio = lerTexto("Patrimônio do exemplar: ");
        Emprestimo emprestimo = biblioteca.registrarEmprestimo(matricula, patrimonio, lerData("Data da retirada"));
        System.out.println("Empréstimo realizado. Devolver até: " + emprestimo.getPrazoDevolucao());
    }

    private static void fazerDevolucao() throws RegraNegocioException {
        String patrimonio = lerTexto("Patrimônio do exemplar: ");
        Multa multa = biblioteca.registrarDevolucao(patrimonio, lerData("Data da devolução"));
        if (multa == null) {
            System.out.println("Devolução registrada sem atraso.");
        } else {
            System.out.println("Dias de atraso: " + multa.getDiasAtraso());
            if (biblioteca.isMultaConfigurada()) {
                double valor = multa.calcularValor(biblioteca.getValorMultaPorDia());
                System.out.printf("Valor da multa: R$ %.2f%n", valor);
            } else {
                System.out.println("A tarifa diária ainda não foi configurada. O valor não foi calculado.");
            }
        }
    }

    private static void fazerReserva() throws RegraNegocioException {
        String matricula = lerTexto("Matrícula: ");
        String isbn = lerTexto("ISBN do livro: ");
        Reserva reserva = biblioteca.reservarLivro(matricula, isbn, LocalDate.now());
        System.out.println("Reserva realizada: " + reserva);
    }

    private static void listarEmprestimos() {
        boolean encontrou = false;
        for (Emprestimo emprestimo : biblioteca.getEmprestimos()) {
            if (emprestimo.isAtivo()) {
                System.out.println(emprestimo.getMembro().getNome() + " - "
                        + emprestimo.getExemplar().getLivro().getTitulo()
                        + " - prazo: " + emprestimo.getPrazoDevolucao());
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Não há empréstimos ativos.");
    }

    private static void listarReservas() {
        if (biblioteca.getReservas().size() == 0) System.out.println("Não há reservas.");
        for (Reserva reserva : biblioteca.getReservas()) System.out.println(reserva);
    }

    private static void configurarMulta() throws RegraNegocioException {
        double valor = Double.parseDouble(lerTexto("Valor da multa por dia: ").replace(',', '.'));
        biblioteca.configurarMulta(valor);
        System.out.println("Tarifa configurada.");
    }
}
