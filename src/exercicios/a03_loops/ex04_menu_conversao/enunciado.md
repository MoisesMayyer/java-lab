# Exercício 04: Menu de Conversão de Distâncias

## Enunciado

Desenvolva um programa que apresente repetidamente um menu para converter distâncias:

1. Converter quilômetros para metros.
2. Converter metros para centímetros.
0. Encerrar o programa.

Quando o usuário escolher uma conversão, peça a distância, calcule e apresente o resultado. Depois, mostre o menu novamente. O programa deve continuar até que a opção `0` seja escolhida.

Considere que o usuário informará uma opção válida e uma distância não negativa.

## Exemplo

**Entrada:** opção `1`, distância `2.5`; opção `2`, distância `3`; opção `0`.

**Saída:**

- `2.5 km = 2500.0 m`
- `3.0 m = 300.0 cm`
- Programa encerrado.

## Requisitos

- Utilize `do-while` para apresentar e executar o menu pelo menos uma vez.
- Converta quilômetros para metros multiplicando por `1000`.
- Converta metros para centímetros multiplicando por `100`.
- Encerre o programa quando o usuário escolher `0`.
- Não utilize `for`, arrays ou coleções.

## Conceitos

- Estrutura de repetição `do-while`.
- Menu de opções.
- Seleção com `switch` ou condicionais.
- Conversão de unidades.
