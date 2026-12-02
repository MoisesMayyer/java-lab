# Exercício 05: Interseção de Circunferências

**Dificuldade:** Difícil

## Enunciado

Em um plano cartesiano, duas circunferências possuem posições e tamanhos independentes. Dependendo da distância entre seus centros e de seus raios, elas podem se tocar, se cruzar ou permanecer completamente separadas.

Desenvolva um programa que identifique a relação geométrica entre essas duas circunferências.

O programa deverá receber:

- Coordenadas X e Y do centro da primeira circunferência.
- Raio da primeira circunferência.
- Coordenadas X e Y do centro da segunda circunferência.
- Raio da segunda circunferência.

O programa deverá classificar a relação entre elas em uma das seguintes situações:

- **Separadas:** não possuem pontos em comum e nenhuma está dentro da outra.
- **Tangentes externas:** tocam-se externamente em um único ponto.
- **Secantes:** cruzam-se em dois pontos distintos.
- **Tangentes internas:** uma está dentro da outra e ambas se tocam em um único ponto.
- **Internas:** uma está completamente dentro da outra, sem pontos em comum.
- **Coincidentes:** possuem o mesmo centro e o mesmo raio.

Considere coordenadas inteiras entre -1000 e 1000 e raios inteiros entre 1 e 1000.

## Exemplos

### Exemplo 1

**Entrada:**

- Centro A: (0, 0)
- Raio A: 5
- Centro B: (8, 0)
- Raio B: 3

**Saída:** Tangentes externas.

### Exemplo 2

**Entrada:**

- Centro A: (0, 0)
- Raio A: 5
- Centro B: (4, 0)
- Raio B: 3

**Saída:** Secantes.

### Exemplo 3

**Entrada:**

- Centro A: (0, 0)
- Raio A: 10
- Centro B: (2, 0)
- Raio B: 3

**Saída:** Internas.

## Requisitos

- Utilize estruturas condicionais.
- Utilize operadores relacionais e lógicos.
- Não utilize loops ou arrays.
- Apresente apenas a classificação final.

## Conceitos

- Geometria analítica.
- Plano cartesiano.
- Distância entre pontos.
- Relações geométricas.
- Operadores lógicos e relacionais.
- Estruturas condicionais.
- Ordem de avaliação das condições.
