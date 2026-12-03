# Exercício 03: Simulação de Economia

**Dificuldade:** Fácil

## Enunciado

Desenvolva um programa que simule a economia mensal de uma pessoa até que ela alcance uma meta financeira.

O programa deverá receber:

- O valor inicial guardado, em reais.
- A meta financeira desejada, em reais.
- O valor depositado a cada mês, em reais.

A cada mês, acrescente o depósito ao valor guardado e conte o mês. Repita o processo até que o valor acumulado alcance ou ultrapasse a meta.

Ao final, apresente quantos meses foram necessários e o valor acumulado.

Considere valores positivos, depósito mensal maior que zero e meta superior ao valor inicial.

## Exemplo

**Entrada:**

- Valor inicial: R$ 100,00
- Meta: R$ 500,00
- Depósito mensal: R$ 120,00

**Saída:**

- Meses necessários: 4
- Valor acumulado: R$ 580,00

## Requisitos

- Utilize `while` para repetir os depósitos até alcançar ou ultrapassar a meta.
- Utilize uma variável para contar os meses.
- Apresente o valor acumulado com duas casas decimais.
- Não utilize `for`, arrays ou coleções.

## Conceitos

- Estrutura de repetição `while`.
- Contador e acumulador.
- Comparação de valores.
- Simulação de crescimento ao longo do tempo.
