# Exercício 03: Correção de Trajetória

## Enunciado

Um robô se movimenta sobre uma reta numérica, na qual cada número inteiro representa uma posição. Deslocamentos positivos movimentam o robô para a direita, enquanto deslocamentos negativos o movimentam para a esquerda.

O robô recebe um comando de deslocamento, mas esse movimento pode não ser suficiente para alcançar seu destino ou pode fazê-lo ultrapassar a posição desejada.

Desenvolva um programa que receba:

- A posição inicial do robô na reta numérica.
- O deslocamento realizado pelo robô.
- A posição de destino desejada.

O objetivo é determinar a posição final do robô após o deslocamento e verificar se ele alcançou o destino.

Caso não tenha alcançado, o programa deverá informar quantas unidades o robô precisa percorrer e em qual direção (esquerda ou direita) para corrigir sua trajetória.

Caso o robô já esteja no destino, informe que nenhuma correção é necessária.

Considere que todas as posições e deslocamentos são números inteiros, podendo ser positivos, negativos ou iguais a zero.

## Exemplos

### Exemplo 1 — Destino ultrapassado

**Entrada:**

- Posição inicial: 10
- Deslocamento: 7
- Destino: 14

**Saída:**

- Posição final: 17
- Correção: 3 unidades para a esquerda.

### Exemplo 2 — Deslocamento insuficiente

**Entrada:**

- Posição inicial: 2
- Deslocamento: 3
- Destino: 8

**Saída:**

- Posição final: 5
- Correção: 3 unidades para a direita.

## Conceitos

- Condicionais simples e compostas.
- Operadores relacionais.
- Operações aritméticas.
- Interpretação de números com sinal.
- Raciocínio espacial.
