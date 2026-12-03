# Exercício 06: Área de Figuras Geométricas

**Dificuldade:** Fácil

## Enunciado

Desenvolva um programa capaz de calcular a área de uma figura geométrica escolhida pelo usuário.

O programa deverá receber um código inteiro correspondente à figura desejada:

| Código | Figura | Fórmula da área |
| --- | --- | --- |
| 1 | Quadrado | Lado × lado |
| 2 | Retângulo | Base × altura |
| 3 | Triângulo | (Base × altura) / 2 |

Após receber o código, o programa deverá solicitar apenas as medidas necessárias para calcular a área da figura selecionada.

Caso o código não corresponda a nenhuma das figuras, apresente a mensagem "Opção inválida".

Considere medidas reais positivas, expressas em centímetros.

## Exemplos

### Exemplo 1

**Entrada:**

- Código: 1
- Lado: 4

**Saída:** Área: 16.00 cm²

### Exemplo 2

**Entrada:**

- Código: 3
- Base: 5
- Altura: 3

**Saída:** Área: 7.50 cm²

### Exemplo 3

**Entrada:** Código: 4

**Saída:** Opção inválida

## Requisitos

- Utilize `switch/case` para selecionar a figura geométrica.
- Utilize `default` para tratar códigos inválidos.
- Apresente a área com duas casas decimais.
- Não utilize `if/else`, loops ou arrays.

## Conceitos

- Estrutura condicional `switch/case`.
- Operações aritméticas.
- Geometria plana.
- Entrada e saída formatada de dados.
