# Lógica de Programação com Java: exemplos das aulas

[![Build](https://github.com/rodrigolyragti/logica-java-exemplos/actions/workflows/build.yml/badge.svg)](https://github.com/rodrigolyragti/logica-java-exemplos/actions/workflows/build.yml)

Código das aulas do curso **Lógica de Programação com Java** (Treina Recife), do Prof. Rodrigo Lyra, organizado em um projeto Java que você pode abrir, rodar e testar.

🌐 Página de apoio às aulas, com slides e exercícios: https://rodrigolyragti.github.io/logica-java/

## Conteúdo

| Aula | Assunto | Programas |
|---|---|---|
| [01](src/main/java/aula01) | Fundamentos: variáveis, entrada e saída | `OlaMundo`, `Media`, `Operadores` |
| [02](src/main/java/aula02) | Estruturas de decisão | `Aprovacao`, `Conceito`, `MesPorExtenso` |
| [03](src/main/java/aula03) | Estruturas de repetição | `Contagem`, `ValidacaoNota`, `CadastroAlunos` |
| [04](src/main/java/aula04) | Manipulação de Strings | `MetodosString`, `SomaData`, `ContaVogais` |
| [05](src/main/java/aula05) | Arrays (vetores) | `Notas`, `MediaArray`, `MaiorValor` |
| [06](src/main/java/aula06) | ArrayList | `Listas`, `ListaCompras` |
| [07](src/main/java/aula07) | Métodos (funções) | `Moldura`, `Notas`, `Calculadora` |

Em vários exemplos, a regra principal fica num método separado (por exemplo, `Conceito.conceito(nota)`), e o `main` só cuida da entrada e da saída. Assim dá para testar a lógica com testes automáticos, que ficam em [`src/test/java`](src/test/java).

## Como rodar

**No VS Code** (o mesmo ambiente do curso: JDK 25 e Extension Pack for Java):

1. Clone ou baixe este repositório e abra a pasta no VS Code.
2. Abra um arquivo, por exemplo `src/main/java/aula01/OlaMundo.java`.
3. Clique em **Run** acima do método `main`.

**No terminal**, com o Maven instalado:

```bash
mvn test        # compila e roda os testes
```

Requisito: JDK 21 ou mais novo.

## Licença

- Código: [MIT](LICENSE)
- Material do curso (slides, exercícios e textos, no repositório [logica-java](https://github.com/rodrigolyragti/logica-java)): CC BY-NC-SA 4.0
