# Exercício 01: Simulação de Movimento Uniforme

**Dificuldade:** Fácil

## Enunciado

Um objeto se move em linha reta com velocidade constante. Desenvolva um programa que simule o movimento em intervalos regulares de tempo até alcançar o tempo total definido.

O programa deverá receber:

- A posição inicial do objeto, em metros.
- A velocidade constante, em metros por segundo.
- O intervalo entre cada atualização, em segundos.
- O tempo total da simulação, em segundos.

A cada intervalo, atualize o tempo decorrido e calcule a posição do objeto. Ao final, apresente o tempo decorrido e a posição final.

Considere a velocidade, o intervalo e o tempo total como valores positivos. A posição inicial pode ser positiva, negativa ou igual a zero. O tempo total será divisível pelo intervalo informado.

Utilize a fórmula do movimento uniforme: `posição = posição inicial + velocidade × tempo decorrido`.

## Exemplo

**Entrada:**

- Posição inicial: 2 m
- Velocidade: 3 m/s
- Intervalo: 2 s
- Tempo total: 6 s

**Saída:**

- Tempo decorrido: 6 s
- Posição final: 20 m

## Requisitos

- Utilize `while` para repetir a simulação até atingir o tempo total.
- Atualize o tempo decorrido a cada intervalo.
- Apresente a posição final com duas casas decimais.
- Não utilize `for`, arrays ou coleções.

## Conceitos

- Estrutura de repetição `while`.
- Movimento uniforme.
- Posição, velocidade e tempo.
- Atualização de valores em uma simulação.
