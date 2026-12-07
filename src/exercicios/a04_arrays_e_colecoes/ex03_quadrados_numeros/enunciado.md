# Exercício 03: Quadrados dos Números

## Enunciado

Desenvolva um programa que armazene os números inteiros de `1` a `5` e seus respectivos quadrados em um mapa. Cada número será uma chave, e seu quadrado será o valor associado.

Depois de preencher o mapa, percorra suas chaves e apresente cada número acompanhado de seu quadrado.

Não é necessário solicitar entradas ao usuário. A ordem de apresentação dos pares não importa, pois `HashMap` não garante a ordem de iteração.

## Exemplo

**Dados:** números inteiros de `1` a `5`, inclusive.

**Uma saída possível:**

| Número | Quadrado |
| --- | --- |
| 1 | 1 |
| 2 | 4 |
| 3 | 9 |
| 4 | 16 |
| 5 | 25 |

## Requisitos

- Utilize `HashMap<Integer, Integer>` para armazenar os pares de chave e valor.
- Utilize `for` para calcular e inserir os pares.
- Utilize outro laço para percorrer as chaves e consultar seus valores associados.
- Calcule cada quadrado multiplicando o número por ele mesmo.
- Não escreva os cinco resultados manualmente.

## Conceitos

- Declaração de mapas com `HashMap`.
- Chaves e valores.
- Inserção e consulta de elementos.
- Percurso de mapas com repetição.
- Quadrado de um número inteiro.
