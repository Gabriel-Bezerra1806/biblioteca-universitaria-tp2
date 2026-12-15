# TP2 — Relatório de rastreabilidade modelo-código

**Projeto:** Sistema de Gestão de Biblioteca Universitária  
**Tecnologia:** Java 21  
**Organização:** classes no pacote `biblioteca`; interface no `Main.java`.

## 1. Correspondência entre diagrama e código

| Classe do diagrama | Arquivo | Responsabilidade |
|---|---|---|
| `Membro` | `src/biblioteca/Membro.java` | Guarda nome e matrícula; define o método abstrato `getTipo()`. |
| `Aluno` | `src/biblioteca/Aluno.java` | Tipo específico de membro. |
| `Professor` | `src/biblioteca/Professor.java` | Tipo específico de membro. |
| `Funcionario` | `src/biblioteca/Funcionario.java` | Tipo específico de membro. |
| `Livro` | `src/biblioteca/Livro.java` | Guarda título, autor, ISBN e a lista de exemplares. |
| `Exemplar` | `src/biblioteca/Exemplar.java` | Representa uma cópia física e controla se está disponível. |
| `Emprestimo` | `src/biblioteca/Emprestimo.java` | Registra retirada, prazo e devolução. |
| `Reserva` | `src/biblioteca/Reserva.java` | Registra o livro, o membro e a data da reserva. |
| `Multa` | `src/biblioteca/Multa.java` | Guarda os dias de atraso e calcula o valor com a tarifa informada. |
| `Biblioteca` | `src/biblioteca/Biblioteca.java` | Guarda as listas e executa as regras do sistema. |
| `EstadoConservacao` | `src/biblioteca/EstadoConservacao.java` | Lista os estados possíveis do exemplar. |
| `RegraNegocioException` | `src/biblioteca/RegraNegocioException.java` | Informa erros de regras de negócio. |
| Interface | `src/Main.java` | Mostra o menu, lê os dados e chama os métodos de Biblioteca. |

## 2. Relação com os casos de uso do TP1

- **UC01 — Consultar acervo:** `Main.consultarAcervo()` chama `Biblioteca.consultarAcervo()`, que percorre a lista de livros e pesquisa título, autor ou ISBN.
- **UC02 — Solicitar/registrar empréstimo:** `Main.fazerEmprestimo()` chama `Biblioteca.registrarEmprestimo()`. O método verifica membro, exemplar, disponibilidade e limite de três empréstimos ativos. `Emprestimo` calcula o prazo de 14 dias.
- **UC03 — Registrar devolução e calcular multa:** `Main.fazerDevolucao()` chama `Biblioteca.registrarDevolucao()`. O empréstimo é encerrado, o exemplar volta a ficar disponível e os dias corridos de atraso são calculados. Se houver atraso, uma `Multa` é criada.
- **UC04 — Reservar livro:** `Main.fazerReserva()` chama `Biblioteca.reservarLivro()`. A reserva só é aceita se o livro existir, possuir exemplares e todos estiverem emprestados.

## 3. Herança, polimorfismo e coleções

`Aluno`, `Professor` e `Funcionario` herdam de `Membro`. Cada classe sobrescreve `getTipo()`. A lista de membros da biblioteca é do tipo `ArrayList<Membro>`, portanto pode guardar objetos das três subclasses. Esse é o uso de herança e polimorfismo no projeto.

As coleções são `ArrayList`, uma lista dinâmica que permite guardar vários livros, membros, empréstimos, reservas e multas. Cada `Livro` também possui uma lista de exemplares.

## 4. Exceções

A classe `RegraNegocioException` é usada quando uma operação não pode ser realizada, como tentar emprestar um exemplar já emprestado ou reservar um livro que possui exemplar disponível. `Main` captura essa exceção e mostra a mensagem ao usuário. Entradas numéricas inválidas são tratadas com `NumberFormatException`; outras entradas inválidas são tratadas com `IllegalArgumentException`.

## 5. Divergências e decisões

1. O TP1 não define o valor diário da multa. Por isso, o sistema pede que o operador configure a tarifa. Se não houver tarifa configurada, o atraso é registrado, mas o valor não é inventado nem calculado.
2. O atributo tipo de membro foi representado por herança para demonstrar herança e polimorfismo, conforme solicitado no TP2.
3. A disponibilidade do exemplar foi simplificada para um atributo `boolean`. O estado de conservação continua separado, pois um exemplar pode estar em bom estado e emprestado ao mesmo tempo.
4. O sistema usa `double` para a tarifa e o cálculo da multa, em vez de `BigDecimal`, para manter a implementação introdutória mais simples. Em um sistema financeiro real, seria preferível usar `BigDecimal`.
5. Os dados ficam em memória e são perdidos quando o programa é encerrado, mantendo o funcionamento standalone do TP1.
6. A classe `Main` concentra apenas menu, entrada e saída. As regras ficam na classe `Biblioteca` e os dados ficam nas classes do domínio.

## 6. Como compilar

Na pasta principal do projeto, execute:

```bash
javac -encoding UTF-8 -d out src/Main.java src/biblioteca/*.java
java -cp out Main
```
