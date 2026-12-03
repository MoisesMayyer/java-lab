# Exercício 02: Análise de Notas

**Dificuldade:** Fácil

## Enunciado

Desenvolva um programa que leia notas de uma avaliação até que seja informado o valor `-1`, utilizado para encerrar a entrada.

Ao final, apresente:

- A quantidade de notas válidas informadas.
- A maior nota válida.
- A menor nota válida.
- A média das notas válidas.

Considere válidas as notas entre `0` e `10`, inclusive. Valores fora desse intervalo, exceto `-1`, devem ser ignorados e não podem participar dos cálculos.

Se nenhuma nota válida for informada, apresente uma mensagem dizendo que não há dados suficientes para calcular os resultados.

## Exemplos

### Exemplo 1

**Entrada:** `7.5`, `11`, `6`, `9`, `-1`

**Saída:**

- Notas válidas: 3
- Maior nota: 9.00
- Menor nota: 6.00
- Média: 7.50

### Exemplo 2

**Entrada:** `11`, `-1`

**Saída:** Nenhuma nota válida foi informada.

## Requisitos

- Utilize `while` para continuar lendo notas até receber `-1`.
- Ignore notas fora do intervalo de `0` a `10`.
- Utilize variáveis para contar as notas válidas e acumular sua soma.
- Não utilize `for`, arrays ou coleções.

## Conceitos

- Estrutura de repetição `while`.
- Contadores e acumuladores.
- Comparação e validação de valores.
- Média aritmética.
