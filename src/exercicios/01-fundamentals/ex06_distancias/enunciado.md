# Exercício 06: Distância entre Coordenadas

## Enunciado

Desenvolva uma calculadora de distâncias entre dois pontos cartesianos.

O programa deve receber:
- Coordenada X do primeiro ponto.
- Coordenada Y do primeiro ponto.
- Coordenada X do segundo ponto.
- Coordenada Y do segundo ponto.

O programa deve calcular e apresentar:
1. A diferença horizontal (Δx).
2. A diferença vertical (Δy).
3. A distância euclidiana entre os pontos.
4. A distância percorrida exclusivamente na horizontal e vertical (distância de Manhattan).

Fórmulas:
- Δx = |x2 - x1|
- Δy = |y2 - y1|
- Distância euclidiana = √(Δx² + Δy²)
- Distância de Manhattan = Δx + Δy

## Exemplo

**Entrada:**
- Ponto 1: (3, 4)
- Ponto 2: (7, 1)

**Saída:**
- Diferença horizontal (Δx): 4.0
- Diferença vertical (Δy): 3.0
- Distância euclidiana: 5.0
- Distância de Manhattan: 7.0

## Conceitos

- Tipos primitivos
- Math.sqrt()
- Math.pow()
- Math.abs()
- Operações matemáticas
- Entrada/saída de dados
- Saída formatada