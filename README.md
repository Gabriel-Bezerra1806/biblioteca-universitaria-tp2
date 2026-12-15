# Sistema de Gestão de Biblioteca Universitária — TP2

Projeto desenvolvido em Java 21 para representar as operações de uma biblioteca universitária.

## Requisitos

- JDK 21
- IntelliJ IDEA (opcional) ou terminal com `javac` e `java`

## Compilar e executar

Na pasta principal do projeto:

```bash
javac -encoding UTF-8 -d out src/Main.java src/biblioteca/*.java
java -cp out Main
```

No IntelliJ IDEA, abra a pasta do projeto, configure o JDK 21 e execute `src/Main.java`.

## Estrutura

- `src/`: implementação Java.
- `docs/uml/`: diagramas UML em PlantUML e suas imagens.
- `docs/relatorio/rastreabilidade_modelo_codigo.md`: correspondência entre os elementos do modelo e a implementação.
- `TP2_Biblioteca_Gabriel_Bezerra.pdf`: diagramas e relatório de rastreabilidade.

## Funcionalidades

Cadastro de livros, exemplares e membros; consulta do acervo; empréstimos com prazo de 14 dias; limite de três empréstimos ativos por membro; devolução; cálculo de atraso por dia corrido; reserva quando todos os exemplares do livro estão emprestados; configuração da tarifa diária de multa.

O valor da tarifa diária deve ser configurado no menu do sistema, pois não foi especificado no enunciado do TP1.
