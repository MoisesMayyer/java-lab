# Exercício 01: Simulação de Movimento Uniforme

**Dificuldade:** Fácil

## Enunciado

Um objeto se move em linha reta com velocidade constante. Desenvolva um programa que mostre a posição do objeto em intervalos regulares, desde o início da simulação até o tempo total definido.

O programa deverá receber:

- A posição inicial do objeto, em metros.
- A velocidade constante, em metros por segundo.
- O intervalo entre cada atualização, em segundos.
- O tempo total da simulação, em segundos.

Comece no instante `0` e apresente a posição inicial do objeto. Depois, avance o tempo pelo intervalo informado, calcule a posição correspondente e apresente o instante e a posição. Repita esse processo até incluir o tempo total da simulação.

Considere a velocidade, o intervalo e o tempo total como valores positivos. A posição inicial pode ser positiva, negativa ou igual a zero. O tempo total será divisível pelo intervalo informado.

Utilize a fórmula do movimento uniforme: `posição = posição inicial + velocidade × tempo decorrido`.

## Exemplo

**Entrada:**

- Posição inicial: 2 m
- Velocidade: 3 m/s
- Intervalo: 2 s
- Tempo total: 6 s

**Saída:**

| Tempo | Posição |
| --- | --- |
| 0 s | 2 m |
| 2 s | 8 m |
| 4 s | 14 m |
| 6 s | 20 m |

## Requisitos

- Utilize `while` para repetir a simulação até apresentar o instante correspondente ao tempo total.
- Exiba o instante e a posição em cada etapa, começando em `0`.
- Calcule a posição usando a fórmula `posição = posição inicial + velocidade × tempo`.
- Apresente as posições com duas casas decimais.
- Não utilize `for`, arrays ou coleções.

## Conceitos

- Estrutura de repetição `while`.
- Movimento uniforme.
- Posição, velocidade e tempo.
- Atualização de valores em uma simulação.
